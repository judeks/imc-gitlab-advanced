package tech.chillo.imc;

import org.springframework.boot.SpringApplication;

public class TestMsImcApplication {

	public static void main(String[] args) {
		SpringApplication.from(MsImcApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
