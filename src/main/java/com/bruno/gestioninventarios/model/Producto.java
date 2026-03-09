package com.bruno.gestioninventarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
public abstract class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El SKU no puede estar en blanco")
    @Column(nullable = false, unique = true)
    private String codigoSku;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Column(nullable = false)
    private String nombre;

    // Validación matemática: Un precio jamás puede ser negativo
    @Min(value = 0, message = "El precio base no puede ser menor a 0")
    @Column(nullable = false)
    private double precioBase;

    // Validación de inventario físico
    @Min(value = 0, message = "El stock inicial no puede ser negativo")
    @Column(nullable = false)
    private int stock;

    public Producto(String codigoSku, String nombre, double precioBase, int stock) {
        this.codigoSku = codigoSku;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public abstract String obtenerDetalleEspecial();
}