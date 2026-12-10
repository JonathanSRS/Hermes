package com.srs.consumer_hermes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class ConsumerHermesApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsumerHermesApplication.class, args);
	}

}
