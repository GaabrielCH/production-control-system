describe('Products Management', () => {
  beforeEach(() => {
    cy.visit('/');
  });

  it('should display products page', () => {
    cy.contains('Products').should('be.visible');
    cy.contains('Add Product').should('be.visible');
  });

  it('should open product form when clicking Add Product', () => {
    cy.contains('Add Product').click();
    cy.contains('New Product').should('be.visible');
    cy.get('input[name="name"]').should('be.visible');
    cy.get('input[name="value"]').should('be.visible');
  });

  it('should create a new product', () => {
    cy.contains('Add Product').click();
    
    cy.get('input[name="name"]').type('Test Product');
    cy.get('input[name="value"]').type('99.99');
    
    cy.contains('button', 'Create').click();
    
    cy.contains('Test Product').should('be.visible');
    cy.contains('$99.99').should('be.visible');
  });

  it('should edit a product', () => {
    // First create a product
    cy.contains('Add Product').click();
    cy.get('input[name="name"]').type('Product to Edit');
    cy.get('input[name="value"]').type('50.00');
    cy.contains('button', 'Create').click();
    
    // Find and click edit button
    cy.contains('Product to Edit')
      .parent()
      .parent()
      .find('[title="Edit"]')
      .click();
    
    cy.get('input[name="name"]').clear().type('Edited Product');
    cy.get('input[name="value"]').clear().type('75.00');
    cy.contains('button', 'Update').click();
    
    cy.contains('Edited Product').should('be.visible');
    cy.contains('$75.00').should('be.visible');
  });

  it('should delete a product', () => {
    // Create a product
    cy.contains('Add Product').click();
    cy.get('input[name="name"]').type('Product to Delete');
    cy.get('input[name="value"]').type('25.00');
    cy.contains('button', 'Create').click();
    
    // Delete it
    cy.contains('Product to Delete')
      .parent()
      .parent()
      .find('[title="Delete"]')
      .click();
    
    // Confirm deletion
    cy.on('window:confirm', () => true);
    
    cy.contains('Product to Delete').should('not.exist');
  });
});
