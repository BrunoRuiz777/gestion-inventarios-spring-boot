package com.bruno.gestioninventarios.controller;

// 1. IMPORTACIONES: Todas las herramientas y modelos que la clase necesita
import com.bruno.gestioninventarios.model.*;
import com.bruno.gestioninventarios.service.InventarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // Le dice a Spring: "Yo recibo las peticiones del navegador web"
public class InventarioController {

    private final InventarioService inventarioService;

    // Inyectamos el cerebro (Service)
    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    /**
     * MÉTODO DE LECTURA (GET)
     * Cuando alguien entre a "<a href="http://localhost:8080/">...</a>", se ejecutará este método.
     */
    @GetMapping("/")
    public String mostrarPanelPrincipal(Model model) {
        // 1. Pedimos los datos al cerebro (Service)
        var listaProductos = inventarioService.obtenerInventario();
        double valorTotal = inventarioService.calcularValorTotalInventario();

        // 2. Empaquetamos los datos en el 'Model' para enviarlos al HTML
        model.addAttribute("productos", listaProductos);
        model.addAttribute("valorTotal", valorTotal);

        // 3. Retornamos el nombre del archivo HTML que queremos mostrar (sin el .html)
        return "index";
    }

    /**
     * MÉTODO DE ESCRITURA (POST)
     * @PostMapping atrapa los datos enviados por el formulario HTML al hacer clic en "Guardar"
     */
    @PostMapping("/guardar")
    public String guardarProductoManual(
            @RequestParam String tipo,
            @RequestParam String sku,
            @RequestParam String nombre,
            @RequestParam double precio,
            @RequestParam int stock,
            @RequestParam(required = false) String fechaCaducidad,
            @RequestParam(required = false) String marca,
            @RequestParam(required = false, defaultValue = "0") int garantia,
            @RequestParam(required = false) String talla) { // <-- ¡AQUÍ VA! Justo antes de la llave {

        // POLIMORFISMO DE SUBTIPADO:
        if ("ALIMENTO".equals(tipo)) {
            Alimento nuevoAlimento = new Alimento(sku, nombre, precio, stock, fechaCaducidad);
            inventarioService.registrarProducto(nuevoAlimento);

        } else if ("ELECTRONICO".equals(tipo)) {
            Electronico nuevoElectronico = new Electronico(sku, nombre, precio, stock, marca, garantia);
            inventarioService.registrarProducto(nuevoElectronico);

            // NUESTRO NUEVO CÓDIGO (Usando la variable talla que recibimos arriba)
            // ... tu código anterior ...
            // ... (resto de tu método guardarProductoManual)
        } else if ("ROPA".equals(tipo)) {
            Producto nuevaRopa = new Ropa(sku, nombre, precio, stock, talla);

            verificarSiEsDevolvible(nuevaRopa); // Llamamos al auxiliar

            inventarioService.registrarProducto(nuevaRopa);
        }

        // ¡AQUÍ VA EL RETURN! Pertenece a guardarProductoManual
        return "redirect:/";
    } // <-- Aquí termina tu @PostMapping


    // ==========================================
    // MÉTODO AUXILIAR (Totalmente independiente)
    // ==========================================
    private void verificarSiEsDevolvible(Producto producto) {
        if (producto instanceof Devolvible pDevolvible) {
            System.out.println("✅ Este producto se puede devolver.");
            System.out.println("Política: " + pDevolvible.obtenerPoliticaDevolucion());
        }

    }
} // <-- Aquí la clase InventarioController