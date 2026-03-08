Feature: Agregar un producto en la tienda online

  @AgregarProductos
  Scenario Outline: Seleccionar productos de una categoria y agrega al carrito
    Given que el usuario esta en la pagina de la tienda
    When el usuario selecciona la categoria "<categoria>" y el producto "<producto>"
    Then deberia ver el nombre "<producto>" en pantalla
    And dar clic en el botón Add to cart del producto "<producto>"
    And se guardan los datos de los productos seleccionados en el json "productos_seleccionados"

    Examples:
      | categoria | producto         |
      | Laptops   | MacBook Pro      |
      | Phones    | Sony xperia z5   |
      
  @VisualizarCarrito
  Scenario Outline: Visualiza productos agregados en el carrito
    Given que el usuario esta en la pagina de la tienda
    When el usuario navega al carrito de compras
    Then deberia validar todos los productos agregados en el carrito
    
  @CompletarFormulario
  Scenario: Completar formulario de compra
    When el usuario completa el formulario de compra con nombre "<nombre>", pais "<pais>", ciudad "<ciudad>", tarjeta "<tarjeta>", mes "<mes>" y año "<anio>"

    Examples:
      | nombre | pais    | ciudad    | tarjeta    | mes | anio |
      | Mafer  | Ecuador | Guayaquil | 1234567890 | 03  | 2026 |

  @FinalizarCompra
  Scenario: Finalizar la compra
    Then la compra finaliza con éxito
    
    