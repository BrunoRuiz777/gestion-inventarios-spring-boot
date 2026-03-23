package com.bruno.gestioninventarios.model;

/**
 * INTERFAZ: Define un comportamiento común que pueden compartir
 * diferentes clases sin importar su jerarquía.
 */
public interface Devolvible {
    boolean esElegibleParaDevolucion();
    String obtenerPoliticaDevolucion();
}