// ProductoRepositorio.java
package com.example.isaacd.repositorio;

import com.example.isaacd.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
}
