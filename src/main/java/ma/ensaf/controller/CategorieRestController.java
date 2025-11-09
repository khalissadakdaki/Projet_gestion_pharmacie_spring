package ma.ensaf.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ma.ensaf.model.Categorie;
import ma.ensaf.repository.CategorieRepository;

@RestController
@RequestMapping("/api/categories")
public class CategorieRestController {
    
    @Autowired
    private CategorieRepository categorieRepository;

    @GetMapping
    public ResponseEntity<List<Categorie>> getAll() {
        try {
            List<Categorie> categories = categorieRepository.findAll();
            return ResponseEntity.ok(categories);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categorie> getById(@PathVariable Long id) {
        Optional<Categorie> categorie = categorieRepository.findById(id);
        return categorie.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Categorie> create(@RequestBody Categorie categorie) {
        try {
            Categorie savedCategorie = categorieRepository.save(categorie);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCategorie);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categorie> update(@PathVariable Long id, @RequestBody Categorie categorie) {
        try {
            if (!categorieRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            categorie.setId(id);
            Categorie updatedCategorie = categorieRepository.save(categorie);
            return ResponseEntity.ok(updatedCategorie);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            if (!categorieRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            categorieRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}