package tn.esprit.bibliotheque.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "livre")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLivre;

    @Column(name = "titre_livre")
    private String titre;

    private String auteur;
    private String isbn;
    private float prix;

    @Enumerated(EnumType.STRING)
    private Genre genre;


}