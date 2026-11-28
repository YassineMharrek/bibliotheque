package tn.esprit.bibliotheque;
import tn.esprit.bibliotheque.entities.Genre;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BibliothequeApplication {

	public static void main(String[] args) {
		SpringApplication.run(BibliothequeApplication.class, args);
		System.out.println("Test Webhook");

	}
}
