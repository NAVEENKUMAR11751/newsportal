package com.naveen.newsportal.core.servlets;

import java.io.IOException;

import javax.servlet.Servlet;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;



@Component(service=Servlet.class) 

@SlingServletPaths("/bin/naveen/1")

public class TestServlet extends SlingAllMethodsServlet{

    protected void doGet(SlingHttpServletRequest req,SlingHttpServletResponse res) throws IOException{
        res.getWriter().write("Hello i am from Get method");
    }

    protected void doPost(SlingHttpServletRequest req,SlingHttpServletResponse res) throws IOException{
        res.getWriter().write("Hello I am from doPost Method");
    }

    protected void doPut(SlingHttpServletRequest req,SlingHttpServletResponse res) throws IOException{
        res.getWriter().write("Hello I am from doPut");
    }

    protected void doDelete(SlingHttpServletRequest req,SlingHttpServletResponse res) throws IOException{
        res.getWriter().write("I am from doDelete");
    }

}
