package ejemplo06;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

@ApplicationScoped
public class PublicadorEvento implements PublicadorInterface {
	
	@Inject
	private Event<Evento> eventoConcreto;

    @Inject
    private Event<EventoB> eventoEspecial;

    @Override
	public void publicarEvento(String descEvento) {

		Evento e = new Evento(descEvento);
		System.out.println("Notificando evento: " + descEvento);
		eventoConcreto.fire(e);
		

	}

    @Override
    public void publicarEventoEspecial(String descEvento) {
        EventoB e = new EventoB(descEvento);
        System.out.println("Notificando evento especial: " + descEvento);
        eventoEspecial.fire(e);
    }
}
