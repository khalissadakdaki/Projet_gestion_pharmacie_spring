package ma.ensaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.model.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {}
