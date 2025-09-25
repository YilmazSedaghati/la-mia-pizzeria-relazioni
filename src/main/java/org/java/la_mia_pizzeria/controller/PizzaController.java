package org.java.la_mia_pizzeria.controller;

import org.java.la_mia_pizzeria.model.Pizza;
import org.java.la_mia_pizzeria.repository.IngredienteRepository;
import org.java.la_mia_pizzeria.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PizzaController {

    private final PizzaRepository pizzaRep;

    public PizzaController(PizzaRepository pizzaRep, IngredienteRepository ingredienteRepo) {
        this.pizzaRep = pizzaRep;
        this.ingredienteRepo = ingredienteRepo;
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
        model.addAttribute("ingredienti", ingredienteRepo.findAll());
        return "pizze/form";
    }

    private final IngredienteRepository ingredienteRepo;
    // Inserito costruttore in PizzaController

    //! METODO POST PER CREARE E AGGIORNARE PIZZA
    @PostMapping("/save")
    public String save(@ModelAttribute Pizza pizza) {
        pizzaRep.save(pizza);
        return "redirect:/";
    }

    // ! GET APRE IL PRECOMPILATO CON I DATI DELLA PIZZA/E CREATA/E
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Pizza pizza = pizzaRep.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza non trovata con id: " + id));
        model.addAttribute("pizza", pizza);
        model.addAttribute("ingredienti", ingredienteRepo.findAll());
        return "pizze/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        Pizza pizza = pizzaRep.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza non trovata con id: " + id));
        pizzaRep.delete(pizza);
        return "redirect:/";
    }

}
