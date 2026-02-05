package com.devsenior.andresh;

import java.util.ArrayList;
import java.util.List;

public class Carrito {

    private List<Producto> productos;

    public Carrito() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) throws ProductoInvalidoException {
        if (producto == null || producto.getPrecio() <= 0 || cantidad <= 0) {
            throw new ProductoInvalidoException("Producto inválido o cantidad no válida.");
        }

        for (int i = 0; i < cantidad; i++) {
            productos.add(producto);
        }
    }

    public double calcularTotal(){
        return productos.stream()
                        .mapToDouble(Producto::getPrecio)
                        .sum();
    }

    public int totalProductos() {
        return productos.size();
    }


}
