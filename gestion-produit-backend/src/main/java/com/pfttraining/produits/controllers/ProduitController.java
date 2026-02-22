package com.pfttraining.produits.controllers;

import com.pfttraining.produits.entities.Produit;
import com.pfttraining.produits.services.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "http://localhost:4200")
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    // ===== LISTE =====
    @GetMapping
    public Iterable<Produit> getAll() {
        return produitService.getAll();
    }

    // ===== GET BY ID =====
    @GetMapping("/{id}")
    public Produit getById(@PathVariable Long id) {
        return produitService.getById(id);
    }

    // ===== AJOUT =====
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Produit save(
            @RequestPart("produit") Produit produit,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        return produitService.save(produit, file);
    }

    // ===== MODIFICATION =====
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Produit update(
            @PathVariable Long id,
            @RequestPart("produit") Produit produit,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        return produitService.update(id, produit, file);
    }

    // ===== SUPPRESSION =====
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        produitService.delete(id);
    }
}
