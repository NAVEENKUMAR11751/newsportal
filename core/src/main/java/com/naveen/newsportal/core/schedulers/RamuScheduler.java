// package com.naveen.newsportal.core.schedulers;

// import org.osgi.service.component.annotations.Component;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;

// @Component(service=Runnable.class,immediate =true,property={"scheduler.expression = 0/2 * * * * ?"}
// )
// public class RamuScheduler implements Runnable{

//     private static final Logger log =LoggerFactory.getLogger(RamuScheduler.class);

//     @Override
//     public void run() {
//         log.info("I am RamuScheduler i will run every 2 sec");
//     }

// }

