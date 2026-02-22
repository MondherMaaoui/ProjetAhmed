package com.pfttraining.produits.controllers;

import com.pfttraining.produits.entities.Categorie;
import com.pfttraining.produits.services.CategorieService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:4200") // utile pour Angular
public class CategorieController {

    private final CategorieService categorieService;

    public CategorieController(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    // ➕ Ajouter une catégorie
    @PostMapping
    public Categorie ajouterCategorie(@RequestBody Categorie categorie) {
        return categorieService.ajouterCategorie(categorie);
    }

    // 📄 Lister toutes les catégories
    @GetMapping
    public List<Categorie> listerCategories() {
        return categorieService.listerCategories();
    }

    // 🔍 Récupérer une catégorie par id
    @GetMapping("/{id}")
    public Categorie getCategorie(@PathVariable Long id) {
        return categorieService.getCategorieById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "Catégorie non trouvée")
                );
    }

    // ✏️ Modifier une catégorie
    @PutMapping("/{id}")
    public Categorie modifierCategorie(
            @PathVariable Long id,
            @RequestBody Categorie categorie) {
        return categorieService.modifierCategorie(id, categorie);
    }

    // ❌ Supprimer une catégorie
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimerCategorie(@PathVariable Long id) {
        categorieService.supprimerCategorie(id);
    }
}
