package ma.ensaf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.ui.Model;
import ma.ensaf.model.Produit;
import ma.ensaf.repository.CategorieRepository;
import ma.ensaf.repository.FournisseurRepository;
import ma.ensaf.repository.ProduitRepository;
import ma.ensaf.repository.TagRepository;

@Controller
@RequestMapping("/produits")
public class ProduitController {
	@Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;
    
    @Autowired
    private TagRepository tagRepository;

    // Afficher liste
    @GetMapping
    public String list(Model model) {
        model.addAttribute("produits", produitRepository.findAll());
        return "produits";
    }
 // Formulaire d'ajout
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll()); // ← IMPORTANT
        return "produit-form";
    }

    // Sauvegarder produit
    @PostMapping("/save")
    public String save(@ModelAttribute Produit produit) {
        produitRepository.save(produit);
        return "redirect:/produits";
    }

    // Formulaire de modification
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("produit", produitRepository.findById(id).orElse(null));
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll()); // ← IMPORTANT
        return "produit-form";
    }

    // Supprimer produit
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        produitRepository.deleteById(id);
        return "redirect:/produits";
    }
}
