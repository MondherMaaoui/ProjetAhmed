package com.pfttraining.produits.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pfttraining.produits.entities.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long> { }
