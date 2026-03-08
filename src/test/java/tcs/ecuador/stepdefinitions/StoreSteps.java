package tcs.ecuador.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

public class StoreSteps {

	EnvironmentVariables variables = SystemEnvironmentVariables.createEnvironmentVariables();

	String url = EnvironmentSpecificConfiguration.from(variables).getProperty("webdriver.base.url");

	@Given("que el usuario esta en la pagina de la tienda")
	public void elUsuarioEstaEnLaPagina() {
		OnStage.theActorCalled("Usuario").attemptsTo(Open.url(url));
	}

}
