package ejemplo07.aplicacion;

import java.util.List;

import ejemplo07.dominio.Producto;

public interface ProductoService {
    public void agregarProducto(String nombre, double precio);
    public void borrarProducto(int id);
    public List<Producto> obtenerProductos();

}
