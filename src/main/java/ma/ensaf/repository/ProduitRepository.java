package ma.ensaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.model.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {}
