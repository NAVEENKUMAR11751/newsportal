package com.naveen.newsportal.core.servlets;

import java.io.IOException;
import java.util.Iterator;
import java.util.*;

import javax.json.JsonArrayBuilder;
import javax.json.JsonObjectBuilder;
import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;

import jakarta.json.Json;

@Component(service = Servlet.class, immediate = true)
@SlingServletPaths(value = {"/bin/newsportal/servlet/naveennode"})
public class NaveenNode extends SlingAllMethodsServlet{

	
	@Override
	protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("application/json");
	    String userID = request.getParameter("userID");
	    
	    ResourceResolver resolver = request.getResourceResolver();
	    Resource userResource = resolver.getResource("/content/users/" + userID);

	    ValueMap props = userResource.getValueMap();

	    jakarta.json.JsonObject userJson = jakarta.json.Json.createObjectBuilder()
	            .add("firstName", props.get("firstName", ""))
	            .add("lastName", props.get("lastName", ""))
	            .add("email", props.get("email", ""))
	            .add("phone", props.get("phone", ""))
	            .build();

	    response.getWriter().write(userJson.toString());
	}



	@Override
	protected void doPost(SlingHttpServletRequest request,SlingHttpServletResponse response)
			throws ServletException, IOException {
		
		ResourceResolver resolver = request.getResourceResolver();
		Resource userResource = resolver.getResource("/content/users");
		
		String userID = request.getParameter("userID");
		Map<String,Object> properties = new HashMap();
		
		properties.put("firstName", request.getParameter("firstName"));
		properties.put("lastName", request.getParameter("lastName"));
		properties.put("email", request.getParameter("email"));
		properties.put("phone", request.getParameter("phone"));
		
		resolver.create(userResource, userID, properties);
		
		resolver.commit();
		
		response.getWriter().write("User Successfully Registered");
		
		
	}
	
	@Override
	protected void doPut(SlingHttpServletRequest request, SlingHttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/plain");
	    String userID = request.getParameter("userID");


	    ResourceResolver resolver = request.getResourceResolver();
	    Resource userResource = resolver.getResource("/content/users/" + userID);
	            String firstName = request.getParameter("firstName");
	            String lastName = request.getParameter("lastName");
	            String email = request.getParameter("email");
	            String phone = request.getParameter("phone");

	            ModifiableValueMap mvProp = userResource.adaptTo(ModifiableValueMap.class);
	            
	            if (firstName != null) mvProp.put("firstName", firstName);
	            if (lastName != null) mvProp.put("lastName", lastName);
	            if (email != null) mvProp.put("email", email);
	            if (phone != null) mvProp.put("phone", phone);

	            resolver.commit();
	            response.getWriter().write("User updated successfully");
	      
	}

	@Override
	protected void doDelete(SlingHttpServletRequest request, SlingHttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/plain");
	    String userID = request.getParameter("userID");

	    ResourceResolver resolver = request.getResourceResolver();
	    Resource userResource = resolver.getResource("/content/users/" + userID);
	    
	        resolver.delete(userResource);
	        resolver.commit();
	        response.getWriter().write("User deleted successfully");
	  
	}

}
