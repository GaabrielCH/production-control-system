describe('Raw Materials Management', () => {
  beforeEach(() => {
    cy.visit('/raw-materials');
  });

  it('should display raw materials page', () => {
    cy.contains('Raw Materials').should('be.visible');
    cy.contains('Add Raw Material').should('be.visible');
  });

  it('should create a new raw material', () => {
    cy.contains('Add Raw Material').click();
    
    cy.get('input[name="name"]').type('Steel');
    cy.get('input[name="stockQuantity"]').type('1000');
    
    cy.contains('button', 'Create').click();
    
    cy.contains('Steel').should('be.visible');
    cy.contains('1000').should('be.visible');
  });

  it('should edit a raw material', () => {
    cy.contains('Add Raw Material').click();
    cy.get('input[name="name"]').type('Plastic');
    cy.get('input[name="stockQuantity"]').type('500');
    cy.contains('button', 'Create').click();
    
    cy.contains('Plastic')
      .parent()
      .find('[title="Edit"]')
      .click();
    
    cy.get('input[name="stockQuantity"]').clear().type('750');
    cy.contains('button', 'Update').click();
    
    cy.contains('750').should('be.visible');
  });

  it('should show low stock warning', () => {
    cy.contains('Add Raw Material').click();
    cy.get('input[name="name"]').type('Low Stock Item');
    cy.get('input[name="stockQuantity"]').type('50');
    cy.contains('button', 'Create').click();
    
    cy.contains('Low Stock Item')
      .parent()
      .find('.low-stock')
      .should('exist');
  });
});
