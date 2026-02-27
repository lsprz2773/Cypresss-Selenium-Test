// saucedemo.cy.js
// Equivalente en Cypress del test SauceDemoTest.java

describe("SauceDemo - Login y agregar 4 productos al carrito", () => {

  // Productos a agregar al carrito
  const PRODUCTOS = [
    "Sauce Labs Bolt T-Shirt",
    "Sauce Labs Backpack",
    "Sauce Labs Bike Light",
    "Sauce Labs Fleece Jacket"
  ];

  beforeEach(() => {
    cy.visit("https://www.saucedemo.com/");
  });

  it("Login exitoso y agregar 4 productos al carrito", () => {

    // Login
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    // Validar inventario cargado
    cy.get("#inventory_container").should("be.visible");
    cy.title().should("include", "Swag Labs");
    cy.log("Login exitoso");

    // Agregar cada producto al carrito
    PRODUCTOS.forEach((nombreProducto) => {

      cy.contains(".inventory_item_name", nombreProducto)
        .parents(".inventory_item")
        .within(($item) => {

          // Obtener y loggear el precio
          cy.get(".inventory_item_price").invoke("text").then((price) => {
            cy.log("Agregando: " + nombreProducto + " - " + price);
          });

          // Clic en botón Add to cart
          cy.get("button").click();
        });
    });

    // Validar que el badge del carrito muestre 4
    cy.get(".shopping_cart_badge")
      .should("be.visible")
      .and("have.text", "4");

    cy.log("4 productos agregados correctamente al carrito");
  });

});