package com.example.isaacd.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double monto;
    private String metodoPago;

    // Relación con Pedido
    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false) // Asegúrate de que solo haya un nombre de columna
    private Pedido pedido;

    // Constructor vacío
    public Pago() {}

    // Constructor con parámetros
    public Pago(Long id, Double monto, String metodoPago, Pedido pedido) {
        this.id = id;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.pedido = pedido;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
