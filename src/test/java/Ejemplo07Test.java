package ejemplo07Test;

import ejemplo07.aplicacion.ProductoService;
import ejemplo07.dominio.Producto;
import org.jboss.weld.junit5.auto.AddPackages;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ejemplo07.aplicacion.ClienteRepositorio;
import ejemplo07.aplicacion.ClienteService;
import ejemplo07.aplicacion.impl.ClienteServiceImpl;
import ejemplo07.dominio.Cliente;
import ejemplo07.infraestructura.persistencia.EnMemoriaClienteRepositorio;
import jakarta.inject.Inject;

@EnableAutoWeld
@AddPackages(ClienteServiceImpl.class)
@AddPackages(EnMemoriaClienteRepositorio.class)
class Ejemplo07Test {

	@Inject
	private ClienteService clienteService;

    @Inject
    private ProductoService productoService;

	@Test
	@DisplayName("Recuperar clientes")
	void test() {
		for(Cliente cli: clienteService.obtenerClientes()) {
			System.out.println(cli.toString());
		}
		
		clienteService.agregarCliente("Pepe");
		
		for(Cliente cli: clienteService.obtenerClientes()) {
			System.out.println(cli.toString());
		}
	}

    @Test
    @DisplayName("Recuperar productos")
    void testProds() {
        for(Producto prod: productoService.obtenerProductos()) {
            System.out.println(prod.toString());
        }

        productoService.agregarProducto("Clavos", 10);

        for(Producto prod: productoService.obtenerProductos()) {
            System.out.println(prod.toString());
        }
    }
	
	

}
