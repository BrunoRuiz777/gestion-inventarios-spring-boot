package com.bruno.gestioninventarios.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity // Le dice a la base de datos: "Crea una tabla para Alimento"
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true) // Le dice a Lombok que no olvide los atributos del padre
public class Alimento extends Producto { // HERENCIA: Alimento "es un" Producto

    private String fechaCaducidad;

    // Constructor que une lo de Alimento con lo de Producto
    public Alimento(String codigoSku, String nombre, double precioBase, int stock, String fechaCaducidad) {
        // 'super' manda los datos generales a la clase padre (Producto)
        super(codigoSku, nombre, precioBase, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    // POLIMORFISMO: Obligados a reescribir este método porque la clase padre lo exige
    @Override
    public String obtenerDetalleEspecial() {
        return "🍎 ALIMENTO | Caduca el: " + this.fechaCaducidad;
    }
}