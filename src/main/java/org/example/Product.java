package org.example;

@Entity

@Table(name = "products") // CHANGE: Table name if needed

public class Product {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;  // CHANGE: Fields based on requirements

    private double price;

    private int stock;

    public Product() {} // Mandatory No-arg constructor

    public Product(String name, double price, int stock) { // CHANGE: Fields

        this.name = name;

        this.price = price;

        this.stock = stock;

    }

    // MANDATORY: Right-click -> Generate -> Getters & Setters

    // MANDATORY: Right-click -> Generate -> toString()

}
