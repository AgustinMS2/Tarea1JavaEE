package ejemplo07.aplicacion.impl;

import java.util.List;

import ejemplo07.aplicacion.ProductoRepositorio;
import ejemplo07.aplicacion.ProductoService;
import ejemplo07.dominio.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductoServiceImpl implements ProductoService {

    @Inject
    private ProductoRepositorio productoRepositorio;

    @Override
    public void agregarProducto(String nombre, double precio) {
        System.out.println("Agregando producto: " + nombre + ", precio: $" + precio);

        Producto productoNuevo = new Producto(nombre,precio);
        productoRepositorio.agregar(productoNuevo);

    }

    @Override
    public void borrarProducto(int idi) {
        // TODO Auto-generated method stub
    }

    @Override
    public List<Producto> obtenerProductos() {
        System.out.println("Recuperando todos los productos");
        return productoRepositorio.findAll();
    }

}
