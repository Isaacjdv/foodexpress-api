package com.example.isaacd.controlador;

import com.example.isaacd.modelo.Cliente;
import com.example.isaacd.modelo.Producto;
import com.example.isaacd.repositorio.ClienteRepositorio;
import com.example.isaacd.repositorio.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteControlador {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Autowired
    private ProductoRepositorio productoRepositorio;

    // Métodos de Cliente
    // Obtener todos los clientes
    @GetMapping
    public Iterable<Cliente> obtenerTodosLosClientes() {
        return clienteRepositorio.findAll();
    }

    // Obtener un cliente por su ID
    @GetMapping("/{id}")
    public Cliente obtenerClientePorId(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteRepositorio.findById(id);
        if (cliente.isPresent()) {
            return cliente.get();
        } else {
            throw new RuntimeException("Cliente no encontrado con id: " + id);
        }
    }

    // Crear un cliente
    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    // Actualizar un cliente
    @PutMapping("/{id}")
    public Cliente actualizarCliente(@PathVariable Long id, @RequestBody Cliente clienteActualizado) {
        if (clienteRepositorio.existsById(id)) {
            clienteActualizado.setId(id);
            return clienteRepositorio.save(clienteActualizado);
        } else {
            throw new RuntimeException("Cliente no encontrado con id: " + id);
        }
    }

    // Eliminar un cliente
    @DeleteMapping("/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        if (clienteRepositorio.existsById(id)) {
            clienteRepositorio.deleteById(id);
            return "Cliente eliminado con éxito";
        } else {
            throw new RuntimeException("Cliente no encontrado con id: " + id);
        }
    }

    // Métodos de Producto
    // Obtener todos los productos
    @GetMapping("/productos")
    public Iterable<Producto> obtenerTodosLosProductos() {
        return productoRepositorio.findAll();
    }

    // Obtener un producto por su ID
    @GetMapping("/productos/{id}")
    public Producto obtenerProductoPorId(@PathVariable Long id) {
        Optional<Producto> producto = productoRepositorio.findById(id);
        if (producto.isPresent()) {
            return producto.get();
        } else {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
    }

    // Crear un producto
    @PostMapping("/productos")
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepositorio.save(producto);
    }

    // Actualizar un producto
    @PutMapping("/productos/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto productoActualizado) {
        if (productoRepositorio.existsById(id)) {
            productoActualizado.setId(id);
            return productoRepositorio.save(productoActualizado);
        } else {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
    }

    // Eliminar un producto
    @DeleteMapping("/productos/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        if (productoRepositorio.existsById(id)) {
            productoRepositorio.deleteById(id);
            return "Producto eliminado con éxito";
        } else {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
    }
}
