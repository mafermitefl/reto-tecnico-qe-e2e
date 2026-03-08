package tcs.ecuador.stepdefinitions;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.screenplay.waits.WaitUntil;
import tcs.ecuador.userinterfaces.CartUI;
import tcs.ecuador.userinterfaces.PlaceOrderUI;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PlaceOrderSteps {

	@When("el usuario completa el formulario de compra con nombre {string}, pais {string}, ciudad {string}, tarjeta {string}, mes {string} y año {string}")
	public void completarFormulario(String nombre, String pais, String ciudad, String tarjeta, String mes,
			String anio) {
		theActorInTheSpotlight().attemptsTo(Click.on(CartUI.PLACE_ORDER_BUTTON),
				WaitUntil.the(PlaceOrderUI.PLACE_ORDER_TITLE, isVisible()).forNoMoreThan(5).seconds(),
				Enter.theValue(nombre).into(PlaceOrderUI.NAME_FIELD),
				Enter.theValue(pais).into(PlaceOrderUI.COUNTRY_FIELD),
				Enter.theValue(ciudad).into(PlaceOrderUI.CITY_FIELD),
				Enter.theValue(tarjeta).into(PlaceOrderUI.CREDIT_CARD_FIELD),
				Enter.theValue(mes).into(PlaceOrderUI.MONTH_FIELD), Enter.theValue(anio).into(PlaceOrderUI.YEAR_FIELD),
				Click.on(PlaceOrderUI.PURCHASE_BUTTON));
	}

	@Then("la compra finaliza con éxito")
	public void verificarCompraExitosa() {
		// Esto imprimirá en tu consola qué texto detecta exactamente
		String textoDetectado = Text.of(PlaceOrderUI.SUCCESS_MESSAGE).answeredBy(theActorInTheSpotlight());
		System.out.println("Texto detectado en el modal: [" + textoDetectado + "]");

		theActorInTheSpotlight().should(seeThat("El mensaje de confirmación es visible",
				WebElementQuestion.valueOf(PlaceOrderUI.SUCCESS_MESSAGE), isVisible()));
	}

}
