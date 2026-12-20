describe("Checkout Form Tests", () => {

  it("Should submit the checkout form", () => {

    cy.visit("/");

    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.get("#add-to-cart-sauce-labs-backpack").click();

    cy.get(".shopping_cart_link").click();
    cy.get("#checkout").click();

    cy.get("#first-name").type("Ali");
    cy.get("#last-name").type("Murtaza");
    cy.get("#postal-code").type("54000");

    cy.get("#continue").click();

    cy.get(".title")
      .should("have.text", "Checkout: Overview");

    cy.get("#finish").click();

    cy.get(".complete-header")
      .should("have.text", "Thank you for your order!");

  });

});