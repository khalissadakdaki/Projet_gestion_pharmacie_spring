package ma.ensaf.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ma.ensaf.model.Fournisseur;
import ma.ensaf.repository.FournisseurRepository;

@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurRestController {
    
    @Autowired
    private FournisseurRepository fournisseurRepository;

    @GetMapping
    public ResponseEntity<List<Fournisseur>> getAll() {
        try {
            List<Fournisseur> fournisseurs = fournisseurRepository.findAll();
            return ResponseEntity.ok(fournisseurs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fournisseur> getById(@PathVariable Long id) {
        Optional<Fournisseur> fournisseur = fournisseurRepository.findById(id);
        return fournisseur.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Fournisseur> create(@RequestBody Fournisseur fournisseur) {
        try {
            Fournisseur savedFournisseur = fournisseurRepository.save(fournisseur);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedFournisseur);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fournisseur> update(@PathVariable Long id, @RequestBody Fournisseur fournisseur) {
        try {
            if (!fournisseurRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            fournisseur.setId(id);
            Fournisseur updatedFournisseur = fournisseurRepository.save(fournisseur);
            return ResponseEntity.ok(updatedFournisseur);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            if (!fournisseurRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            fournisseurRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}