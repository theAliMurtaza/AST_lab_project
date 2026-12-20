describe("Aliases and Custom Commands", () => {

  it("Should use an alias for the username field", () => {

    cy.visit("/");

    cy.get("#user-name").as("username");

    cy.get("@username").type("standard_user");

    cy.get("@username")
      .should("have.value", "standard_user");

  });

  it("Should login using a custom command", () => {

    cy.login("standard_user", "secret_sauce");

    cy.url().should("include", "/inventory.html");

    cy.get(".title")
      .should("have.text", "Products");

  });

});