package org.java.la_mia_pizzeria.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Ingrediente {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    @ManyToMany(mappedBy= "ingredienti")
    private List<Pizza> pizze = new ArrayList<>();

    public Ingrediente(Integer id, String nome, List<Pizza> pizze) {
        this.id = id;
        this.nome = nome;
        this.pizze = pizze;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Pizza> getPizze() {
        return pizze;
    }

    public void setPizze(List<Pizza> pizze) {
        this.pizze = pizze;
    }

    // Costruttore vuoto necessario per IngredienteController per poter Mappare /create
    public Ingrediente(){}
    
}
