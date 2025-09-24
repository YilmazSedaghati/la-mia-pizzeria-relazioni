package org.java.la_mia_pizzeria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LaMiaPizzeriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(LaMiaPizzeriaApplication.class, args);
	}

	// Questo metodo produce un bean gestito da Spring
    /*@Bean
    CommandLineRunner init(PizzaRepository pizzaRepository) {
        return args -> {
		pizzaRepository.save(new Pizza("Quattro Stagioni", "Pomodoro, mozzarella, funghi, prosciutto cotto, carciofini e olive", 
                                           "https://example.com/pizzadiavola.jpg", new BigDecimal("6.50")));
        };
    }*/

}
