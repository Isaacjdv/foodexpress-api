// PagoRepositorio.java
package com.example.isaacd.repositorio;

import com.example.isaacd.modelo.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagoRepositorio extends JpaRepository<Pago, Long> {
}
