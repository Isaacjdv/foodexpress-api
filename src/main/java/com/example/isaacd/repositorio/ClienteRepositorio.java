// ClienteRepositorio.java
package com.example.isaacd.repositorio;

import com.example.isaacd.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
}
