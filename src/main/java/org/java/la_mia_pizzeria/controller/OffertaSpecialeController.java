package org.java.la_mia_pizzeria.controller;

import org.java.la_mia_pizzeria.model.OffertaSpeciale;
import org.java.la_mia_pizzeria.model.Pizza;
import org.java.la_mia_pizzeria.repository.OffertaSpecialeRepository;
import org.java.la_mia_pizzeria.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/offerte")
public class OffertaSpecialeController {

    private final OffertaSpecialeRepository offertaRepo;
    private final PizzaRepository pizzaRepo;

    public OffertaSpecialeController(OffertaSpecialeRepository offertaRepo, PizzaRepository pizzaRepo) {
        this.offertaRepo = offertaRepo;
        this.pizzaRepo = pizzaRepo;
    }

    @GetMapping("/create/{pizzaId}")
    public String createOffer(@PathVariable Integer pizzaId, Model model) {
        OffertaSpeciale offerta = new OffertaSpeciale();

        Pizza pizza = pizzaRepo.findById(pizzaId)
                .orElseThrow(() -> new IllegalArgumentException("Pizza con id " + pizzaId + " non trovata!"));

        offerta.setPizzaOffer(pizza);
        model.addAttribute("offerta", offerta);
        return "offer/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        OffertaSpeciale offerta = offertaRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Offerta non trovata con id " + id));
        model.addAttribute("offerta", offerta);
        return "offer/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute OffertaSpeciale offerta) {
        offertaRepo.save(offerta);
        return "redirect:/pizza/" + offerta.getPizzaOffer().getId();
    }

}
