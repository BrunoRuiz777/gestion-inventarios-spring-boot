package com.bruno.gestioninventarios.service;

import com.bruno.gestioninventarios.model.Producto;
import com.bruno.gestioninventarios.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Le dice a Spring: "Este es el cerebro de las operaciones del negocio"
public class InventarioService {

    // Inyección de Dependencias: Traemos a nuestro trabajador de la base de datos
    private final ProductoRepository productoRepository;

    // En producción, inyectamos a través del constructor (Buenas prácticas)
    public InventarioService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * POLIMORFISMO Y ABSTRACCIÓN:
     * Fíjate que el parámetro es "Producto".
     * Este único método sirve para guardar un Alimento, un Electrónico o
     * cualquier clase nueva que inventes en el futuro.
     */
    public Producto registrarProducto(Producto nuevoProducto) {
        // Validamos la regla de negocio: ¿Ya existe el SKU?
        if (productoRepository.existsByCodigoSku(nuevoProducto.getCodigoSku())) {
            throw new IllegalArgumentException("El código SKU ya está registrado en el sistema.");
        }

        // El repository sabe automáticamente en qué tabla guardarlo gracias a JPA
        return productoRepository.save(nuevoProducto);
    }

    // Método para listar todo el inventario
    public List<Producto> obtenerInventario() {
        return productoRepository.findAll();
    }
    /**
     * Calcula el capital total inmovilizado en el almacén.
     */
    public double calcularValorTotalInventario() {
        // Obtenemos todos los productos (Alimentos y Electrónicos mezclados)
        List<Producto> inventario = productoRepository.findAll();
        double valorTotal = 0.0;

        for (Producto producto : inventario) {
            // Aplicamos la lógica matemática
            valorTotal += (producto.getPrecioBase() * producto.getStock());
        }

        return valorTotal;
    }
}