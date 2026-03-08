package tcs.ecuador.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.screenplay.waits.WaitUntil;
import tcs.ecuador.tasks.SeleccionarProducto;
import tcs.ecuador.userinterfaces.ProductStoreUI;
import tcs.ecuador.utils.JsonManager;

public class ProductStoreSteps {

	@When("el usuario selecciona la categoria {string} y el producto {string}")
	public void elUsuarioSeleccionaLaCategoriaYElProducto(String categoria, String producto) {
		OnStage.theActorInTheSpotlight().attemptsTo(SeleccionarProducto.conLosDatos(categoria, producto));
	}

	@Then("deberia ver el nombre {string} en pantalla")
	public void verificarDetalle(String producto) {
		// 1. Verificación de existencia (usando WaitUntil es más seguro en Screenplay)
		OnStage.theActorInTheSpotlight()
				.attemptsTo(WaitUntil.the(ProductStoreUI.PRODUCT_LABEL.of(producto), isVisible()));

		// 2. Verificación de contenido (esto sí usa seeThat con el matcher de texto)
		OnStage.theActorInTheSpotlight().should(
				seeThat(WebElementQuestion.valueOf(ProductStoreUI.PRODUCT_LABEL.of(producto)), containsText(producto)));
	}

	@And("dar clic en el botón Add to cart del producto {string}")
	public void elUsuarioAgregaElProducto(String producto) {
		Actor actor = OnStage.theActorInTheSpotlight();
	    
	    actor.attemptsTo(
	        Click.on(ProductStoreUI.ADD_TO_CART_BUTTON)
	    );

	    // Esperar y aceptar la alerta usando el driver del actor
	    WebDriverWait wait = new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.alertIsPresent());
	    
	    actor.attemptsTo(
	        Switch.toAlert().andAccept()
	    );
	    
	    // Guardado inteligente en lista
	    actor.remember("productoSeleccionado", producto);
	}
	
	@And("se guardan los datos de los productos seleccionados en el json {string}")
	public void guardarProductosEnJson(String nombreArchivo) {
		String producto = theActorInTheSpotlight().recall("productoSeleccionado");

	    // 2. Creamos el Mapa tal como lo exige tu método
	    Map<String, Object> datos = new HashMap<>();
	    datos.put("producto", producto); // Aquí defines la llave

	    // 3. Enviamos el mapa
	    JsonManager.guardarDatosEnJSON(nombreArchivo, datos);
	}
}
