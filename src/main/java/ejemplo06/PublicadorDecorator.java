package ejemplo06;

import jakarta.annotation.Priority;
import jakarta.decorator.Decorator;
import jakarta.decorator.Delegate;
import jakarta.enterprise.inject.Any;
import jakarta.inject.Inject;

@Decorator
@Priority(1)
public abstract class PublicadorDecorator implements PublicadorInterface {

    @Inject
    @Delegate
    private PublicadorInterface publicadorADecorar;

    @Override
    public void publicarEvento(String descEvento) {
        System.out.println("Pasando por el decorador");
        publicadorADecorar.publicarEvento(descEvento);
    }
}