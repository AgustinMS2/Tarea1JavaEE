package ejemplo06;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class ObservadorEventoB {
	
	
	 public void aceptar(@Observes Evento evento) {
	        System.out.println("Soy B: He recibido un evento: " + evento.getDescripcion());
	 }
}
