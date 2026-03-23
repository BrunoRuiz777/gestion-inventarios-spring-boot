package com.bruno.gestioninventarios.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@EqualsAndHashCode(callSuper = true) // Le dice a Lombok que respete los datos del padre
@NoArgsConstructor
public class Ropa extends Producto implements Devolvible {

    private String talla;

    public Ropa(String sku, String nombre, double precio, int stock, String talla) {
        super(sku, nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public String obtenerDetalleEspecial() {
        return "👕 ROPA | Talla: " + this.talla;
    }

    @Override
    public boolean esElegibleParaDevolucion() {
        return true;
    }

    @Override
    public String obtenerPoliticaDevolucion() {
        return "Devolución permitida en los primeros 30 días con etiqueta original.";
    }
}