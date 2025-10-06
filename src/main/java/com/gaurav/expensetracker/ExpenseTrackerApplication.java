package com.gaurav.expensetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.gaurav.expensetracker.config.AppConfig;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class ExpenseTrackerApplication {
	public static void main(String[] args) {

		SpringApplication.run(ExpenseTrackerApplication.class, args);
	}
}
