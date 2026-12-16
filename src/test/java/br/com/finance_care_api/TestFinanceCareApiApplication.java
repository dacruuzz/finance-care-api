package br.com.finance_care_api;

import org.springframework.boot.SpringApplication;

public class TestFinanceCareApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(FinanceCareApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
