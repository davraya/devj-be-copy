package com.dr.devj;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class DevJourneyApplication {

	private final MongoTemplate mongoTemplate;


	public DevJourneyApplication(MongoTemplate mongoTemplate) {
	this.mongoTemplate = mongoTemplate;
	}

	public static void main(String[] args) {

		// Retrieve the PORT environment variable and set it as the server port
		String port = System.getenv("PORT");
		if (port == null || port.isEmpty()) {
			port = "8080"; // Default to 8080 if PORT is not set
		}

		new SpringApplicationBuilder(DevJourneyApplication.class)
				.properties("server.port=" + port)
				.run(args);
	}


	@GetMapping("/health")
	@ResponseBody
	public String healthCheck() {
		return "Application is online";
	}


}

