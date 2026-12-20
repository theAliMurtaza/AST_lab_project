describe("Login Tests", () => {

  it("Should login with valid credentials", () => {

    cy.visit("/");

    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");

  });

  it("Should reject invalid credentials", () => {

    cy.visit("/");

    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrong_password");
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain", "Username and password do not match");

  });

  it("Should reject empty credentials", () => {

    cy.visit("/");

    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain", "Username is required");

  });

});