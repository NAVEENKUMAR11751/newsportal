package com.naveen.newsportal.core.servlets;


import java.io.IOException;
import java.util.*;
import javax.jcr.RepositoryException;
import javax.jcr.Session;
import javax.json.Json;
import javax.json.JsonArrayBuilder;
import javax.json.JsonObjectBuilder;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import com.day.cq.search.PredicateGroup;
import com.day.cq.search.Query;
import com.day.cq.search.QueryBuilder;
import com.day.cq.search.result.Hit;
import com.day.cq.search.result.SearchResult;
import com.day.cq.wcm.api.Page;

@Component(service=Servlet.class,immediate=true)
@SlingServletPaths(value= {"/bin/newsportal/NaveenSQL2"})
public class NaveenSQL extends SlingAllMethodsServlet {

	
	@Reference
		QueryBuilder queryBuilder;
	
	protected void doGet(SlingHttpServletRequest req,SlingHttpServletResponse res)
			throws ServletException, IOException {
	ResourceResolver resolver =req.getResourceResolver();
	Session session=resolver.adaptTo(Session.class);
	
	Map<String,String> keyValuePair=new HashMap<>();
	
	keyValuePair.put("type","cq:Page");
	keyValuePair.put("path","/content/newsportal");
	keyValuePair.put("p.limit","-1");
	
	Query sqlQuery=queryBuilder.createQuery(PredicateGroup.create(keyValuePair),session);
	SearchResult result=sqlQuery.getResult();
	
	List<Hit>resultList=result.getHits();
	
	JsonArrayBuilder pageJsonList=Json.createArrayBuilder();
	
	for (Hit hit : resultList) {
	    try {
	        Resource resource = hit.getResource();
	        if (resource != null) {
	            Page page = resource.adaptTo(Page.class);
	            if (page != null) {
	                JsonObjectBuilder pageJson = Json.createObjectBuilder();
	                pageJson.add("title", page.getTitle());
	                pageJson.add("path", page.getPath());
	                pageJsonList.add(pageJson);
	            }
	        }
	    } catch (RepositoryException e) {
	        e.printStackTrace();
	    }
	}
	
	res.getWriter().write(pageJsonList.build().toString());
	}

}
