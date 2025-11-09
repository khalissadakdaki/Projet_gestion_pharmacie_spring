package ma.ensaf.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.model.Fournisseur;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {}
