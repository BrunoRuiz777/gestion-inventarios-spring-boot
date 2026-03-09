package com.bruno.gestioninventarios;

import com.bruno.gestioninventarios.model.Alimento;
import com.bruno.gestioninventarios.model.Electronico;
import com.bruno.gestioninventarios.model.Producto;
import com.bruno.gestioninventarios.service.InventarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component // Le dice a Spring: "Yo soy un componente del sistema, tómame en cuenta al arrancar"
public class DataSeeder implements CommandLineRunner {

    private final InventarioService inventarioService;

    // Inyectamos nuestro cerebro (Service)
    public DataSeeder(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n🚀 --- INICIANDO PRUEBA DE MOTOR Y POLIMORFISMO --- 🚀");

        try {
            // 1. Instanciar objetos de las subclases
            Alimento manzanas = new Alimento("ALM-001", "Manzanas Golden", 15.50, 100, "2026-04-01");
            Electronico laptop = new Electronico("ELEC-001", "Laptop Dell XPS", 25000.00, 5, "Dell", 12);
            Alimento leche = new Alimento("ALM-002", "Leche Entera 1L", 25.00, 50, "2026-03-20");

            // 2. Guardarlos usando el servicio (El Service acepta ambos porque heredan de Producto)
            inventarioService.registrarProducto(manzanas);
            inventarioService.registrarProducto(laptop);
            inventarioService.registrarProducto(leche);

            System.out.println("✅ Productos guardados exitosamente en la base de datos H2.");

            // 3. Demostrar el POLIMORFISMO al llamar métodos comunes
            System.out.println("\n📦 CATÁLOGO DE INVENTARIO:");
            List<Producto> inventario = inventarioService.obtenerInventario();

            for (Producto p : inventario) {
                // AQUÍ ESTÁ LA MAGIA:
                // Java no sabe si 'p' es Alimento o Electrónico, solo le pide su "Detalle Especial".
                // Cada objeto responde de manera diferente (Polimorfismo dinámico).
                System.out.println(" -> " + p.obtenerDetalleEspecial());
            }

            // 4. Probar la lógica matemática del negocio
            double valorTotal = inventarioService.calcularValorTotalInventario();
            System.out.println("\n💰 VALOR TOTAL DEL ALMACÉN: $" + valorTotal);
            System.out.println("----------------------------------------------------\n");

        } catch (Exception e) {
            System.err.println("❌ ERROR DURANTE LA PRUEBA: " + e.getMessage());
        }
    }
}