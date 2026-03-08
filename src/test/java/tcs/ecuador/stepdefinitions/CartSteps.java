package tcs.ecuador.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import java.util.List;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.screenplay.targets.Target;
import tcs.ecuador.userinterfaces.CartUI;
import tcs.ecuador.userinterfaces.StoreUI;
import tcs.ecuador.utils.JsonManager;

public class CartSteps {
	@When("el usuario navega al carrito de compras")
	public void irAlCarrito() {
		OnStage.theActorInTheSpotlight().attemptsTo(Click.on(StoreUI.CART_MENU));
	}
	
	@Then("verificar estar en la pagina de carrito")
    public void verificarPaginaCarrito() {
        OnStage.theActorInTheSpotlight().should(
            seeThat("El título 'Products' es visible", 
                WebElementQuestion.valueOf(CartUI.TITLE_PRODUCTS), isVisible())
        );
    }

	@And("deberia validar todos los productos agregados en el carrito")
	public void verificarProductosEnCarrito() {
		// Obtenemos la lista limpia del JSON (asegúrate de que tu JsonManager retorne List<String>)
        List<String> productosEsperados = JsonManager.leerLista("productos_seleccionados");

        for (String nombreProducto : productosEsperados) {
            OnStage.theActorInTheSpotlight().should(
                seeThat("El producto " + nombreProducto + " aparece en la tabla",
                    WebElementQuestion.valueOf(
                        Target.the("Producto en tabla")
                        .locatedBy("//tbody[@id='tbodyid']//td[text()='" + nombreProducto + "']")
                    ), 
                    isVisible()
                )
            );
        }
    }
}
