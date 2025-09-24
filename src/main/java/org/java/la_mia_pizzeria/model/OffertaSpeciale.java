package org.java.la_mia_pizzeria.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OffertaSpeciale {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String offerName;
    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "pizza_id", nullable=false)
    private Pizza pizzaOffer;
}
