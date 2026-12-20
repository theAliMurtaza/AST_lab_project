describe("Assertion Tests", () => {

  beforeEach(() => {
    cy.visit("/");
  });

  it("Should verify username field visibility", () => {

    cy.get("#user-name").should("be.visible");

  });

  it("Should verify website logo text", () => {

    cy.get(".login_logo")
      .should("have.text", "Swag Labs");

  });

  it("Should verify password field attribute", () => {

    cy.get("#password")
      .should("have.attr", "type", "password");

  });

  it("Should not display an error initially", () => {

    cy.get('[data-test="error"]')
      .should("not.exist");

  });

});