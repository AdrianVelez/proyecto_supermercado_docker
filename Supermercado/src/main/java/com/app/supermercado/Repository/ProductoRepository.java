package com.app.supermercado.Repository;

import com.app.supermercado.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsById(Long id);

    Optional<Producto> findByNombreProducto(String nombreProducto);

}
