# Reto Técnico - Automatización E2E con Serenity BDD

Este proyecto automatiza el flujo de compra de la tienda **Demoblaze** utilizando **Serenity BDD**, el patrón **Screenplay** y **Cucumber**.

## Requisitos del Sistema
Para ejecutar este proyecto, necesitas tener instalado:
* **Java JDK:** 17 o superior.
* **Maven:** 3.6.0 o superior.
* **IDE:** Eclipse (Configurado para Java).
* **Navegador:** Google Chrome.

## Tecnologías y Dependencias
El proyecto utiliza una arquitectura basada en componentes (gestionada en el `pom.xml`):

| Dependencia | Descripción |
| :--- | :--- |
| **Serenity Core/Screenplay** | Framework principal para el patrón Screenplay. |
| **Serenity Cucumber** | Integración de BDD con reportes automáticos. |
| **Serenity WebDriver** | Orquestación inteligente del navegador. |
| **JSON Simple** | Gestión de datos dinámicos y persistencia. |
| **JUnit 4** | Runner de ejecución de pruebas. |

## Configuración del IDE (Eclipse)
Para que el proyecto se visualice correctamente:
1. **Importación:** File > Import > **Existing Maven Projects**.
2. **Plugin de Cucumber:**
   * Ve a **Help** > **Eclipse Marketplace**.
   * Busca e instala **"Cucumber Eclipse Plugin"**.
   * Reinicia Eclipse.

## Instrucciones de Ejecución
Asegúrate de estar en la carpeta raíz donde se encuentra el archivo `pom.xml`.

**Clonar el repositorio:**
   ```bash
   git clone https://github.com/mafermitefl/PruebaTecnicaBG.git
   cd PruebaTecnicaBG 
   ```

Puedes ejecutar las pruebas utilizando los siguientes comandos de Maven:

* **Limpiar el proyecto:** 
  ```bash
  mvn clean
  ```

* **Ejecutar todas las pruebas:** 
  ```bash
  mvn test
  ```

* **Ejecutar por tag específico (ej. Retiro):** 
  ```bash
  mvn test -Dcucumber.filter.tags="@RegistroSistema"
  ```

---


## Reportes y Evidencias de Prueba
Al finalizar la ejecución, Serenity genera un reporte visual interactivo.

* **Ubicación del reporte:** 📂 target/site/serenity/index.html

Contenido: El reporte incluye capturas de pantalla automáticas en cada paso, tiempos de ejecución y trazabilidad completa de los escenarios.


## Diseño Técnico
Este proyecto destaca por:

* **Patrón Screenplay:** Separación total de Tareas, Elementos de UI y Actores, garantizando un código altamente mantenible.

* **Manejo de Datos (JSON):** Uso de archivos JSON para persistir información, permitiendo que el flujo de compra sea dinámico y los escenarios independientes.

* **Optimización:** Configuración de restart.browser.for.each = never para una ejecución fluida sin recargas innecesarias del navegador.