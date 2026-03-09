package com.bruno.gestioninventarios.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Electronico extends Producto { // HERENCIA: Hereda las validaciones de Producto

    // Encapsulamiento: Protegemos que no nos manden una marca vacía
    @NotBlank(message = "La marca del producto electrónico es obligatoria")
    private String marca;

    // Encapsulamiento de regla de negocio: Exigimos garantía mínima
    @Min(value = 1, message = "La garantía mínima por ley debe ser de 1 mes")
    private int mesesGarantia;

    // Constructor
    public Electronico(String codigoSku, String nombre, double precioBase, int stock, String marca, int mesesGarantia) {
        super(codigoSku, nombre, precioBase, stock);
        this.marca = marca;
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public String obtenerDetalleEspecial() {
        return "💻 ELECTRÓNICO | Marca: " + this.marca + " | Garantía: " + this.mesesGarantia + " meses";
    }
}