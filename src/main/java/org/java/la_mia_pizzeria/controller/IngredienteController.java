package org.java.la_mia_pizzeria.controller;

import org.java.la_mia_pizzeria.model.Ingrediente;
import org.java.la_mia_pizzeria.repository.IngredienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/ingredienti")
public class IngredienteController {

    private final IngredienteRepository ingredienteRepo;

    public IngredienteController(IngredienteRepository ingredienteRepo) {
        this.ingredienteRepo = ingredienteRepo;
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("ingrediente", new Ingrediente());
        return "ingrediente/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Ingrediente ingrediente) {
        ingredienteRepo.save(ingrediente);
        return "redirect:/ingredienti";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        ingredienteRepo.deleteById(id);
        return "redirect:/ingredienti";
    }

    // Gestione ed indirizzamento a ingrediente.html da index
    @GetMapping
    public String index(Model model) {
        model.addAttribute("ingredienti", ingredienteRepo.findAll());
        return "ingredienti";
    }

}
