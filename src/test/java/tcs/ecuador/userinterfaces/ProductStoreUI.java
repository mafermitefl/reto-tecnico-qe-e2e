package tcs.ecuador.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class ProductStoreUI extends PageObject {

	public static final Target TITTLE_LABEL = Target.the("titulo de la pagina").located(By.id("nava"));

//	public static final Target OPTION_PHONES = Target.the("opción de Phones").located(By.linkText("Phones"));
//
//	public static final Target OPTION_LAPTOPS = Target.the("opción de Laptops").located(By.linkText("Laptops"));
//	
//	public static final Target OPTION_MONITORS = Target.the("opción de Monitors").located(By.linkText("Monitors"));

	public static final Target CATEGORY_OPTION = Target.the("categoría {0}")
			.locatedBy("//a[@id='itemc' and text()='{0}']");

	public static final Target PRODUCT_NAME = Target.the("producto {0}")
			.locatedBy("//a[contains(@class, 'hrefch') and text()='{0}']");
	
	public static final Target PRODUCT_LABEL = Target.the("producto {0} en pantalla")
	        .locatedBy("//h2[@class='name' and text()='{0}']");
	
	public static final Target ADD_TO_CART_BUTTON = Target.the("botón Add to cart")
	        .locatedBy("//a[text()='Add to cart']");

}
