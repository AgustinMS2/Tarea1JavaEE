package ejemplo06;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class ObservadorEventoD {

    public void aceptar(@Observes EventoB evento) {
        System.out.println("Soy D: He recibido un evento especial: " + evento.getDescripcion());
    }
}
