package com.pfttraining.produits.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pfttraining.produits.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> { }
