package tcs.ecuador.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CartUI {
	
	public static final Target TITLE_PRODUCTS = Target.the("Título de la sección")
	        .locatedBy("//h2[text()='Products']");
	
	public static final Target PRODUCT_IN_CART = Target.the("producto en carrito")
	        .locatedBy("//td[text()='{0}']");
	
	public static final Target PLACE_ORDER_BUTTON = Target.the("Botón Place Order")
            .locatedBy("//button[contains(text(),'Place Order')]");

}
