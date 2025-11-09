package ma.ensaf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import ma.ensaf.repository.TagRepository;

import org.springframework.ui.Model;
import ma.ensaf.model.Tag;

@Controller
@RequestMapping("/tags")
public class TagController {
	@Autowired
    private TagRepository tagRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tags", tagRepository.findAll());
        return "tags";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("tag", new Tag());
        return "tag-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Tag tag) {
        tagRepository.save(tag);
        return "redirect:/tags";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("tag", tagRepository.findById(id).orElse(null));
        return "tag-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        tagRepository.deleteById(id);
        return "redirect:/tags";
    }
}
