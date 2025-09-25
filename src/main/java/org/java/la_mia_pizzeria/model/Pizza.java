package org.java.la_mia_pizzeria.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String description;

    private String photo;

    private BigDecimal price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @OneToMany(mappedBy = "pizzaOffer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OffertaSpeciale> offerte = new ArrayList<>();

    public Pizza(int id, String name, String description, String photo, BigDecimal price,
            List<OffertaSpeciale> offerte) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.photo = photo;
        this.price = price;
        this.offerte = offerte;
    }

    public List<OffertaSpeciale> getOfferte() {
        return offerte;
    }

    public void setOfferte(List<OffertaSpeciale> offerte) {
        this.offerte = offerte;
    }

    public Pizza(List<OffertaSpeciale> offerte) {
        this.offerte = offerte;
    }

    public void addOfferta(OffertaSpeciale offerta) {
        offerte.add(offerta);
        offerta.setPizzaOffer(this);
    }

    public void removeOfferta(OffertaSpeciale offerta) {
        offerte.remove(offerta);
        offerta.setPizzaOffer(null);
    }

    // Creo Pizza vuota come lista per 
    public Pizza() {
    }

    @ManyToMany
    @JoinTable(
            name = "pizza_ingredienti",
            joinColumns = @JoinColumn(name = "pizza_id"),
            inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private List<Ingrediente> ingredienti = new ArrayList<>();

    public List<Ingrediente> getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(List<Ingrediente> ingredienti) {
        this.ingredienti = ingredienti;
    }
    
}
