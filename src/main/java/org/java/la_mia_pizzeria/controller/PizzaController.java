package org.java.la_mia_pizzeria.controller;

import org.java.la_mia_pizzeria.model.Pizza;
import org.java.la_mia_pizzeria.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PizzaController {

    private final PizzaRepository pizzaRep;

    public PizzaController(PizzaRepository pizzaRep) {
        this.pizzaRep = pizzaRep;
    }

    /*esercizio 1 
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("pizze", pizzaRep.findAll());
        return "index";
    }*/
    @GetMapping("/")
    public String index(Model model, @RequestParam(name = "search", required = false) String search) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("pizza", pizzaRep.findByNameContainingIgnoreCase(search));
        } else {
            model.addAttribute("pizza", pizzaRep.findAll());
        }
        model.addAttribute("search", search);
        return "index";
    }

    @GetMapping("/pizza/{id}")
    public String pizzaDetail(@PathVariable Integer id, Model model) {
        Pizza pizza = pizzaRep.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza non trovata con " + id));
        model.addAttribute("pizza", pizza);
        return "detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("pizza", new Pizza());
        model.addAttribute("ingredienti", ingredienteRepo.findAll())
        return "pizze/form";
    }
    

}
