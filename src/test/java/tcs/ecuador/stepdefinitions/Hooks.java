package tcs.ecuador.stepdefinitions;

import java.io.FileWriter;
import java.io.IOException;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class Hooks {
	
	private static boolean isSetupDone = false;
	
	@Before
    public void setupFeature() {
        if (!isSetupDone) {
            System.out.println(">>> Ejecutando configuración al INICIO del Feature");
            OnStage.setTheStage(new OnlineCast());
            isSetupDone = true;
        }
    }

    @After
    public void tearDownFeature() {
        // Aquí no cerramos el driver todavía, 
        // porque queremos que sobreviva entre escenarios del mismo feature.
    }
    
    @BeforeAll
    public static void prepararArchivoParaNuevaEjecucion() {
        String rutaArchivo = "src/test/resources/data/productos_seleccionados.json";
        
        try (FileWriter file = new FileWriter(rutaArchivo)) {
            // Esto sobrescribe el archivo y lo deja vacío al iniciar la suite
            file.write("[]"); 
            file.flush();
            System.out.println("Archivo JSON reseteado para la nueva ejecución.");
        } catch (IOException e) {
            System.err.println("Error al resetear el JSON: " + e.getMessage());
        }
    }

}
