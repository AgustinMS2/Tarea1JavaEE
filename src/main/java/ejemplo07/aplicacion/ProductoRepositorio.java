package ejemplo07.aplicacion;

import java.util.List;

import ejemplo07.dominio.Producto;

public interface ProductoRepositorio {
    List<Producto> findAll();
    void agregar(Producto producto);
}
