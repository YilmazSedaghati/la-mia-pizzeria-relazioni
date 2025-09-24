package org.java.la_mia_pizzeria.controller;

import org.java.la_mia_pizzeria.model.OffertaSpeciale;
import org.java.la_mia_pizzeria.model.Pizza;
import org.java.la_mia_pizzeria.repository.OffertaSpecialeRepository;
import org.java.la_mia_pizzeria.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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

        offerta.setPizza(pizza);
        model.addAttribute("offerta", offerta);
        return "offerte/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        OffertaSpeciale offerta = offertaRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Offerta non trovata con id " + id));
        model.addAllAttributes("offerta", offerta);
        return "offerte/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute OffertaSPeciale offerta) {
        offertaRepo.save(offerta);
        return "redirect:/pizza/" + offerta.getPizza().getId();
    }

}
