package ma.ensaf.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ma.ensaf.model.DetailProduit;
import ma.ensaf.repository.DetailProduitRepository;

@RestController
@RequestMapping("/api/detailproduits")
public class DetailProduitRestController {
    
    @Autowired
    private DetailProduitRepository detailProduitRepository;

    @GetMapping
    public ResponseEntity<List<DetailProduit>> getAll() {
        try {
            List<DetailProduit> detailProduits = detailProduitRepository.findAll();
            return ResponseEntity.ok(detailProduits);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetailProduit> getById(@PathVariable Long id) {
        Optional<DetailProduit> detailProduit = detailProduitRepository.findById(id);
        return detailProduit.map(ResponseEntity::ok)
                           .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DetailProduit> create(@RequestBody DetailProduit detailProduit) {
        try {
            DetailProduit savedDetailProduit = detailProduitRepository.save(detailProduit);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedDetailProduit);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetailProduit> update(@PathVariable Long id, @RequestBody DetailProduit detailProduit) {
        try {
            if (!detailProduitRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            detailProduit.setId(id);
            DetailProduit updatedDetailProduit = detailProduitRepository.save(detailProduit);
            return ResponseEntity.ok(updatedDetailProduit);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            if (!detailProduitRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            detailProduitRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}