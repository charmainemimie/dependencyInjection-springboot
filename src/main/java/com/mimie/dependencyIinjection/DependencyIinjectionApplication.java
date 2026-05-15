package com.mimie.dependencyIinjection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DependencyIinjectionApplication {

	public static void main(String[] args) {


	ApplicationContext context = SpringApplication.run(DependencyIinjectionApplication.class, args);
	Dev obj=context.getBean(Dev.class);
	obj.build();
	}
}
