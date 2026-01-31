package com.learnwithharry.spring_boot_concepts;

import com.learnwithharry.spring_boot_concepts.features.Scheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringBootConceptsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootConceptsApplication.class, args);
	}

}
