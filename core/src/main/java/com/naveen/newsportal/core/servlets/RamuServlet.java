package com.naveen.newsportal.core.servlets;

import javax.servlet.Servlet;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service=Servlet.class,immediate=true)
@SlingServletPaths("/bin/ramu/servlet/12")
public class RamuServlet extends SlingAllMethodsServlet{

    private static final Logger log=LoggerFactory.getLogger(RamuServlet.class);

    protected void doGet(SlingHttpServletRequest req,SlingHttpServletResponse res){
            log.info("I am from DoGet");
    }

    protected void doPost(SlingHttpServletRequest req,SlingHttpServletResponse res){
            log.info("I am from DoGet");
    }

    protected void doPut(SlingHttpServletRequest req,SlingHttpServletResponse res){
            log.info("I am from DoGet");
    }

    protected void doDelete(SlingHttpServletRequest req,SlingHttpServletResponse res){
            log.info("I am from DoGet");
    }




}
