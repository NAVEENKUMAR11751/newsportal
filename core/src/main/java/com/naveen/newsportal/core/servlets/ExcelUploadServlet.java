package com.naveen.newsportal.core.servlets;

import java.io.IOException;
import java.io.InputStream;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.request.RequestParameter;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;

@Component(
    service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/pagecreation/upload",
        "sling.servlet.methods=POST"
    }
)
public class ExcelUploadServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(ExcelUploadServlet.class);

    @Override
    protected void doPost(
            SlingHttpServletRequest request,
            SlingHttpServletResponse response)
            throws ServletException, IOException {

        RequestParameter excelParam = request.getRequestParameter("excelFile");

        if (excelParam == null) {
            response.sendError(400, "Excel file not found");
            return;
        }

        ResourceResolver resolver = request.getResourceResolver();
        PageManager pageManager = resolver.adaptTo(PageManager.class);

        if (pageManager == null) {
            response.sendError(500, "PageManager not available");
            return;
        }

        try (InputStream is = excelParam.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {

                // Skip header row
                if (row.getRowNum() == 0 || row.getCell(0) == null) {
                    continue;
                }

                String fullPath = row.getCell(0).getStringCellValue().trim();
                String title = row.getCell(1) != null
                        ? row.getCell(1).getStringCellValue()
                        : "New Page";

                String templateName = row.getCell(2) != null
                        ? row.getCell(2).getStringCellValue()
                        : "basic-page";

                // ✅ PURE JAVA path split (Cloud-safe)
                int lastSlashIndex = fullPath.lastIndexOf('/');

                if (lastSlashIndex <= 0) {
                    LOG.warn("Invalid page path in Excel: {}", fullPath);
                    continue;
                }

                String parentPath = fullPath.substring(0, lastSlashIndex);
                String pageName = fullPath.substring(lastSlashIndex + 1);

                // Skip if page already exists
                if (pageManager.getPage(fullPath) != null) {
                    LOG.info("Page already exists: {}", fullPath);
                    continue;
                }

                // ✅ CORRECT template path
                String templatePath =
                        "/conf/newsportal/settings/wcm/templates/" + templateName;

                LOG.info("Creating page at {}", fullPath);

                Page newPage = pageManager.create(
                        parentPath,
                        pageName,
                        templatePath,
                        title
                );

                if (newPage != null) {
                    LOG.info("Page created successfully: {}", newPage.getPath());
                }
            }

            resolver.commit();

        } catch (Exception e) {
            LOG.error("Page creation failed", e);
            response.sendError(500, "Page creation failed");
            return;
        }

        response.setContentType("application/json");
        response.getWriter().write("{\"status\":\"Pages created successfully\"}");
    }
}
