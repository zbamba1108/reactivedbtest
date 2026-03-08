package boog.dev.reactivedbtest;

import ch.qos.logback.core.util.*;
import io.r2dbc.spi.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;
import reactor.core.publisher.*;

@SpringBootApplication
public class ReactivedbtestApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReactivedbtestApplication.class, args);
	}

	@Autowired
	private Controller controller;

	/*@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {
			for (int i=0; i<10; i++) {
				String title = ("Book " + i);
				controller.createBook(title);
				System.out.println("book Created");
			}
		};

    }*/
}
