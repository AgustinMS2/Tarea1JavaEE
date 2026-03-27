package ejemplo07.dominio;

public class Producto {
    private int id;
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        super();
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString() { return "Producto [nombre=" + nombre + ", precio=" + precio + "]"; }

}
