package ejemplo07.infraestructura.persistencia;

import java.util.ArrayList;
import java.util.List;

import ejemplo07.aplicacion.ProductoRepositorio;
import ejemplo07.dominio.Producto;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EnMemoriaProductoRepositorio implements ProductoRepositorio {

    private List<Producto> productos;

    @PostConstruct
    private void cargar() {
        productos = new ArrayList<Producto>();
        productos.add(new Producto("Martillo", 700));
        productos.add(new Producto("Pala", 650));
        productos.add(new Producto("Hacha", 910));
    }

    @Override
    public List<Producto> findAll() {
        return productos;
    }

    @Override
    public void agregar(Producto producto) {
        productos.add(producto);
    }

}
