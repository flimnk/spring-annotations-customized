package br.com.flimnk.spring_annotations;

import br.com.flimnk.spring_annotations.controller.HelloController;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class SpringAnottationsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringAnottationsApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Arrays.stream(HelloController.class.getDeclaredMethods())
                .forEach(method -> System.out.println(Arrays.toString(method.getAnnotations())));
    }
}
