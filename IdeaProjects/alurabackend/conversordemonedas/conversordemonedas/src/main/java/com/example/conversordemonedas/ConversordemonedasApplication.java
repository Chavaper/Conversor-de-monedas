package com.example.conversordemonedas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ConversordemonedasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ConversordemonedasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Menu menu = new Menu();
		while (true) {
			int opcion = menu.elegirMenu(sc);
			if(opcion==7) break;
			menu.convertirMoneda(opcion,sc);
		}
	}
}
