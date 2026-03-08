package tcs.ecuador.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features", // Dónde están tus .feature
    glue = "tcs.ecuador.stepdefinitions"     // Dónde está el código Java
)

public class TestRunner {

}
