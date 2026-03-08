package tcs.ecuador.utils;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonManager {

	@SuppressWarnings("unchecked")
	public static void guardarDatosUsuarioJSON(String usuario, String contrasenia) {
		JSONObject datos = new JSONObject();
		datos.put("usuario", usuario);
		datos.put("password", contrasenia);

		try (FileWriter file = new FileWriter("src/test/resources/data/CredencialesUsuario.json")) {
			file.write(datos.toJSONString());
			file.flush();
			System.out.println("Datos guardados en JSON: " + usuario);
		} catch (Exception e) {
			System.err.println("Error al escribir el JSON: " + e.getMessage());
		}
	}

	@SuppressWarnings("unchecked")
	public static void guardarDatosEnJSON(String nombreArchivo, Map<String, Object> nuevosDatos) {
	    String ruta = "src/test/resources/data/" + nombreArchivo + ".json";
	    JSONParser parser = new JSONParser();
	    JSONArray listaProductos = new JSONArray(); // <--- Usamos un ARRAY

	    try {
	        File file = new File(ruta);
	        // 1. Si existe, leemos el array actual
	        if (file.exists()) {
	            Object obj = parser.parse(new FileReader(ruta));
	            if (obj instanceof JSONArray) {
	                listaProductos = (JSONArray) obj;
	            }
	        }

	        // 2. Convertimos el Map a un JSONObject y lo agregamos al array
	        JSONObject nuevoElemento = new JSONObject();
	        nuevoElemento.putAll(nuevosDatos);
	        listaProductos.add(nuevoElemento);

	        // 3. Guardamos el array completo
	        try (FileWriter writer = new FileWriter(ruta)) {
	            writer.write(listaProductos.toJSONString());
	            writer.flush();
	        }
	    } catch (Exception e) {
	        System.err.println("Error: " + e.getMessage());
	    }
	}

	public static String leerDatoV2(String clave) {
		JSONParser parser = new JSONParser();
		try (FileReader reader = new FileReader("src/test/resources/data/datos_usuario.json")) {
			JSONObject jsonObject = (JSONObject) parser.parse(reader);
			return (String) jsonObject.get(clave);
		} catch (Exception e) {
			System.err.println(" Error al leer el JSON: " + e.getMessage());
			return null;
		}
	}

	public static String leerDato(String nombreArchivo, String clave) {
		JSONParser parser = new JSONParser();
		// Construimos la ruta dinámicamente usando el nombre del archivo
		String ruta = "src/test/resources/data/" + nombreArchivo + ".json";

		try (FileReader reader = new FileReader(ruta)) {
			JSONObject jsonObject = (JSONObject) parser.parse(reader);

			// Verificamos si la clave existe para evitar errores
			if (jsonObject.containsKey(clave)) {
				return (String) jsonObject.get(clave);
			} else {
				System.out.println("ADVERTENCIA: La clave '" + clave + "' no existe en " + nombreArchivo);
				return null;
			}
		} catch (Exception e) {
			System.err.println("Error al leer el JSON '" + nombreArchivo + "': " + e.getMessage());
			return null;
		}
	}
	
	public static List<String> leerLista(String nombreArchivo) {
	    String ruta = "src/test/resources/data/" + nombreArchivo + ".json";
	    JSONParser parser = new JSONParser();
	    List<String> listaNombres = new ArrayList<>();

	    try {
	        // Leemos el archivo JSON como un JSONArray
	        Object obj = parser.parse(new FileReader(ruta));
	        JSONArray jsonArray = (JSONArray) obj;

	        // Iteramos sobre el array de objetos JSON
	        for (Object item : jsonArray) {
	            // Cada item es un JSONObject (ej: {"producto": "MacBook Pro", ...})
	            org.json.simple.JSONObject jsonObject = (org.json.simple.JSONObject) item;
	            
	            // Extraemos solo el nombre del producto
	            String nombre = (String) jsonObject.get("producto");
	            listaNombres.add(nombre);
	        }
	    } catch (Exception e) {
	        System.err.println("Error al leer el archivo JSON: " + e.getMessage());
	    }
	    
	    return listaNombres;
	}

}
