package tn.esprit.bibliotheque.services.interfaces;

import tn.esprit.bibliotheque.entities.*;

public interface ILivreService {
    float calculPrixInflation(float prix, float taux) throws Exception;

    Livre creer(String titre, String auteur, String isbn, float prix, Genre genre) throws Exception;
}
