package br.com.financecare;

import org.springframework.boot.SpringApplication;
import org.testcontainers.utility.TestcontainersConfiguration;

public class TestFinanceCareApplication {

	public static void main(String[] args) {
		SpringApplication.from(FinanceCareApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
