package com.infusyx;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class InfusyxCrudDemoApplication {
	
	  
//	    private static Environment environment;

	public static void main(String[] args) {
		SpringApplication.run(InfusyxCrudDemoApplication.class, args);
		System.out.println("running..");
//		//System.out.println("Loaded port: " + System.getProperty("server.port"));
//
//		try {
//			System.out.println(environment.getProperty("server.port"));
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}

}
