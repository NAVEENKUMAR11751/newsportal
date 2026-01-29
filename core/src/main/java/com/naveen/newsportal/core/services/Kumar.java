package com.naveen.newsportal.core.services;

import java.io.IOException;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.naveen.newsportal.core.serviceNaveen.Naveen;

@Component(service=Kumar.class,immediate=true)
@Designate(ocd=NaveenConfiguration.class)
public class Kumar {
	
	private String urlPath;
	
	private static final Logger log=LoggerFactory.getLogger(Kumar.class);
	
	//@Reference
	//Naveen n;
	
	@Activate
	public void activatedK(NaveenConfiguration config) {
		log.info("Hello I am Kumar Now I Activated");
		this.urlPath=config.goRestAPIurl();
		//n.naveen();
	}
	
	@Modified
	public void updatedK(NaveenConfiguration config) {
		log.info("Hello I am Kumar Now I Updated");
		this.urlPath=config.goRestAPIurl();
	}
	
	public String naveenK() {
		CloseableHttpClient httpclient=HttpClients.createDefault();
		HttpGet Req=new HttpGet(urlPath);
		String result=null;
		
		try {
			CloseableHttpResponse response = httpclient.execute(Req);
			HttpEntity entity=response.getEntity();
				if(entity!=null) {
					result=EntityUtils.toString(entity);
				}
			}
		catch(IOException e) {
			e.printStackTrace();
			}
		
		return result;
	}
	

}
