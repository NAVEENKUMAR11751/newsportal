
package com.naveen.newsportal.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import javax.servlet.Servlet;
import java.io.IOException;


@Component(service = { Servlet.class })
@SlingServletPaths("/bin/newsportal/servlet/naveen")
public class NaveenServlet extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest req, SlingHttpServletResponse res) throws IOException {
        res.getWriter().write("This is the doGet method by Naveen");
    }

    @Override
    protected void doPost(SlingHttpServletRequest req, SlingHttpServletResponse res) throws IOException {
        res.getWriter().write("This is the doPost method by Naveen");
    }

    @Override
    protected void doPut(SlingHttpServletRequest req, SlingHttpServletResponse res) throws IOException {
        res.getWriter().write("This is the doPut method by Naveen");
    }

    @Override
    protected void doDelete(SlingHttpServletRequest req, SlingHttpServletResponse res) throws IOException {
        res.getWriter().write("This is the doDelete method by Naveen");
    }
}