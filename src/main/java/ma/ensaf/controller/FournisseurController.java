package ma.ensaf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import ma.ensaf.model.Fournisseur;
import ma.ensaf.repository.FournisseurRepository;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/fournisseurs")
public class FournisseurController {
	@Autowired
    private FournisseurRepository fournisseurRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        return "fournisseurs";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("fournisseur", new Fournisseur());
        return "fournisseur-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Fournisseur fournisseur) {
        fournisseurRepository.save(fournisseur);
        return "redirect:/fournisseurs";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("fournisseur", fournisseurRepository.findById(id).orElse(null));
        return "fournisseur-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        fournisseurRepository.deleteById(id);
        return "redirect:/fournisseurs";
    }
}
