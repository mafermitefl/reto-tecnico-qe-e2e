package tcs.ecuador.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import tcs.ecuador.userinterfaces.ProductStoreUI;

public class SeleccionarProducto implements Task {

    private final String categoria;
    private final String producto;

    // Constructor para recibir los datos (pueden venir de tu CSV)
    public SeleccionarProducto(String categoria, String producto) {
        this.categoria = categoria;
        this.producto = producto;
    }

    // Método estático para que el StepDefinition se lea como lenguaje natural
    public static SeleccionarProducto conLosDatos(String categoria, String producto) {
        return Tasks.instrumented(SeleccionarProducto.class, categoria, producto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(ProductStoreUI.CATEGORY_OPTION.of(categoria)),
            Click.on(ProductStoreUI.PRODUCT_NAME.of(producto))
        );
    }

}
