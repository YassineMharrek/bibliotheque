package tn.esprit.bibliotheque.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name="T_Complexe")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder //Constructeur personalisé
@ToString

public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 5, message = "Le prénom doit contenir entre 2 et 5 lettres")
    @Pattern(regexp = "^[A-Z][a-zA-Z]{3,10}$", message = "Le prénom doit commencer par une majuscule")
    private String prenom;

}
