package com.pfttraining.produits.services;

import com.pfttraining.produits.entities.Categorie;
import com.pfttraining.produits.repositories.CategorieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    // ➕ Ajouter une catégorie
    public Categorie ajouterCategorie(Categorie categorie) {
    	
        return categorieRepository.save(categorie);
        
    }

    // 📄 Lister toutes les catégories
    public List<Categorie> listerCategories() {
        return categorieRepository.findAll();
    }

    // 🔍 Trouver une catégorie par id
    public Optional<Categorie> getCategorieById(Long id) {
        return categorieRepository.findById(id);
    }

    // ✏️ Modifier une catégorie
    public Categorie modifierCategorie(Long id, Categorie categorie) {
        Categorie cat = categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));

        cat.setLibelle(categorie.getLibelle());
        return categorieRepository.save(cat);
    }

    // ❌ Supprimer une catégorie
    public void supprimerCategorie(Long id) {
        categorieRepository.deleteById(id);
    }
}
