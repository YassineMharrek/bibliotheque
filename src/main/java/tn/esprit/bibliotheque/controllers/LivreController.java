package tn.esprit.bibliotheque.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.bibliotheque.entities.*;
import tn.esprit.bibliotheque.services.interfaces.ILivreService;

@RestController
@AllArgsConstructor
@RequestMapping("/livresController")
public class LivreController {
    ILivreService iLivreServices;

    @PostMapping("/creer")
    public Livre creer(@RequestParam String titre,
                       @RequestParam String auteur,
                       @RequestParam String isbn,
                       @RequestParam float prix,
                       @RequestParam Genre genre) throws Exception {
        return iLivreServices.creer(titre, auteur, isbn, prix, genre);
    }


}