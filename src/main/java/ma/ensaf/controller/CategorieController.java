package ma.ensaf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import ma.ensaf.model.Categorie;
import ma.ensaf.repository.CategorieRepository;

@Controller
@RequestMapping("/categories")
public class CategorieController {
	@Autowired
    private CategorieRepository categorieRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categorieRepository.findAll());
        return "categories";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("categorie", new Categorie());
        return "categorie_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Categorie categorie) {
        categorieRepository.save(categorie);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("categorie", categorieRepository.findById(id).orElse(null));
        return "categorie_form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categorieRepository.deleteById(id);
        return "redirect:/categories";
    }
}
