package com.bruno.gestioninventarios.repository;

import com.bruno.gestioninventarios.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring: "Este es el puente oficial hacia la base de datos"
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // ¡Aquí está la magia!
    // Solo con heredar (extends) de JpaRepository, Spring ya nos regala métodos como:
    // save() para guardar
    // findAll() para listar todos
    // findById() para buscar uno
    // deleteById() para borrar
    // Todo esto ¡SIN ESCRIBIR UNA SOLA LÍNEA DE SQL!

    // También podemos crear búsquedas personalizadas usando la convención de nombres:
    // Spring leerá este nombre y creará el SQL "SELECT * FROM producto WHERE codigo_sku = ?"
    boolean existsByCodigoSku(String codigoSku);
}