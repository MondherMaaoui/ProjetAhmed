package com.pfttraining.produits.services;

import com.pfttraining.produits.entities.Categorie;
import com.pfttraining.produits.entities.Produit;
import com.pfttraining.produits.repositories.CategorieRepository;
import com.pfttraining.produits.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepo;

    @Autowired
    private CategorieRepository categorieRepo;

    // Dossier où on stocke les images
    private final String UPLOAD_DIR = "uploads";

    // ===== AJOUT PRODUIT =====
    public Produit save(Produit produit, MultipartFile file) {

        // 🔴 Vérification catégorie
        if (produit.getCategorie() == null || produit.getCategorie().getId() == null) {
            throw new RuntimeException("La catégorie est obligatoire");
        }

        // ✅ Récupérer la catégorie persistée
        Categorie categorie = categorieRepo.findById(produit.getCategorie().getId())
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
        produit.setCategorie(categorie);

        // ⚡ Upload image
        if (file != null && !file.isEmpty()) {
            produit.setImage(uploadFile(file));
        }

        return produitRepo.save(produit);
    }

    // ===== MODIFICATION PRODUIT =====
    public Produit update(Long id, Produit produit, MultipartFile file) {

        Produit p = produitRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        p.setNom(produit.getNom());
        p.setPrix(produit.getPrix());
        p.setDateCreation(produit.getDateCreation());

        // ✅ Catégorie
        if (produit.getCategorie() != null && produit.getCategorie().getId() != null) {
            Categorie categorie = categorieRepo.findById(produit.getCategorie().getId())
                    .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
            p.setCategorie(categorie);
        }

        // ⚡ Image
        if (file != null && !file.isEmpty()) {
            // Supprimer ancienne image si elle existe
            if (p.getImage() != null) {
                try {
                    Path oldFile = Paths.get(UPLOAD_DIR).resolve(p.getImage());
                    Files.deleteIfExists(oldFile);
                } catch (Exception e) {
                    System.out.println("Impossible de supprimer l'ancienne image : " + e.getMessage());
                }
            }

            // Upload nouvelle image
            p.setImage(uploadFile(file));
        }

        return produitRepo.save(p);
    }

    // ===== SUPPRESSION PRODUIT =====
    public void delete(Long id) {
        Produit p = produitRepo.findById(id).orElse(null);
        if (p != null && p.getImage() != null) {
            try {
                Path oldFile = Paths.get(UPLOAD_DIR).resolve(p.getImage());
                Files.deleteIfExists(oldFile);
            } catch (Exception e) {
                System.out.println("Impossible de supprimer l'image : " + e.getMessage());
            }
        }
        produitRepo.deleteById(id);
    }

    // ===== GET PRODUIT =====
    public Produit getById(Long id) {
        return produitRepo.findById(id).orElse(null);
    }

    public Iterable<Produit> getAll() {
        return produitRepo.findAll();
    }

    // ===== MÉTHODE PRIVÉE D’UPLOAD =====
    private String uploadFile(MultipartFile file) {
        try {
            // Crée le dossier uploads s'il n'existe pas
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Nom unique du fichier pour éviter les collisions
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);

            // Copier le fichier
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return fileName;

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'upload de l'image", e);
        }
    }
}
