package tcs.ecuador.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class PlaceOrderUI {
	
	public static final Target PLACE_ORDER_TITLE = Target.the("Título del modal de compra")
	        .located(By.id("orderModalLabel"));
	
	// Etiqueta del total (id="totalm")
    public static final Target TOTAL_LABEL = Target.the("Etiqueta de Total")
            .located(By.id("totalm"));

    // Campos del formulario
    public static final Target NAME_FIELD = Target.the("Campo Nombre")
            .located(By.id("name"));

    public static final Target COUNTRY_FIELD = Target.the("Campo País")
            .located(By.id("country"));

    public static final Target CITY_FIELD = Target.the("Campo Ciudad")
            .located(By.id("city"));

    public static final Target CREDIT_CARD_FIELD = Target.the("Campo Tarjeta")
            .located(By.id("card"));

    public static final Target MONTH_FIELD = Target.the("Campo Mes")
            .located(By.id("month"));

    public static final Target YEAR_FIELD = Target.the("Campo Año")
            .located(By.id("year"));

    // Botones del modal
    public static final Target PURCHASE_BUTTON = Target.the("Botón Purchase")
            .locatedBy("//button[contains(text(),'Purchase')]");
            
    public static final Target CLOSE_BUTTON = Target.the("Botón Close")
            .locatedBy("//div[@id='orderModal']//button[contains(text(),'Close')]");
    
    // Este XPath busca cualquier h2 que contenga el texto específico, ignorando espacios al inicio o final
    public static final Target SUCCESS_MESSAGE = Target.the("Mensaje de éxito")
            .locatedBy("//h2[normalize-space()='Thank you for your purchase!']");

}
