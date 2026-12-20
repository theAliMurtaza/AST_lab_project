describe("Navigation Tests", () => {

  it("Should navigate through the All Items menu", () => {

    cy.visit("/");

    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.get(".shopping_cart_link").click();

    cy.get(".title").should("have.text", "Your Cart");

    cy.get("#react-burger-menu-btn").click();
    cy.get("#inventory_sidebar_link")
      .should("be.visible")
      .click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");

  });

 it("Should visit products and cart pages", () => {

  cy.visit("/");

  cy.get("#user-name").type("standard_user");
  cy.get("#password").type("secret_sauce");
  cy.get("#login-button").click();

  // Verify products page
  cy.url().should("include", "/inventory.html");
  cy.get(".title").should("have.text", "Products");

  // Navigate to cart page
  cy.get(".shopping_cart_link").click();

  cy.url().should("include", "/cart.html");
  cy.get(".title").should("have.text", "Your Cart");

});

});