package com.example.NotificaBot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
// import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

// @SpringBootApplication(exclude = {DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
@SpringBootApplication
public class NotificaBotApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificaBotApplication.class, args);
	}

}
