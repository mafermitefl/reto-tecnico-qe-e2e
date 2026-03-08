package tcs.ecuador.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class StoreUI {
	
	public static final Target CART_MENU = Target.the("enlace al carrito")
	        .locatedBy("//a[contains(text(), 'Cart')]");
	
}
