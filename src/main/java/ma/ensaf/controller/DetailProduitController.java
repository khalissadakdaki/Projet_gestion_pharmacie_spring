package ma.ensaf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.ui.Model;
import ma.ensaf.repository.DetailProduitRepository;

@Controller
@RequestMapping("/details")
public class DetailProduitController {
	@Autowired
    private DetailProduitRepository detailRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("details", detailRepository.findAll());
        return "details_show"; 
    }
	
    @GetMapping("/{id}")
    public String show(@PathVariable Long id, Model model) {
        model.addAttribute("detail", detailRepository.findById(id).get());
        return "details_show";
    }
}
