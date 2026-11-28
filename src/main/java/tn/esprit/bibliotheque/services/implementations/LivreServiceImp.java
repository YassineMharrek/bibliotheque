package tn.esprit.bibliotheque.services.implementations;

import org.springframework.stereotype.Service;
import tn.esprit.bibliotheque.entities.*;
import tn.esprit.bibliotheque.repositories.LivreRepository;
import tn.esprit.bibliotheque.services.interfaces.ILivreService;

@Service
public class LivreServiceImp implements ILivreService {

    private final LivreRepository livreRepository;

    public LivreServiceImp(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    @Override
    public float calculPrixInflation(float prix, float taux) throws Exception {
        if (prix < 0 || taux < 0) {
            throw new Exception("Le prix et le taux doivent être positifs");
        }
        return prix * taux;
    }
    @Override
    public Livre creer(String titre, String auteur, String isbn, float prix, Genre genre) throws Exception {
        Livre livre = new Livre();
        livre.setTitre(titre);
        livre.setAuteur(auteur);
        livre.setIsbn(isbn);
        livre.setPrix(prix);
        livre.setGenre(genre);
        return livreRepository.save(livre);
    }

}