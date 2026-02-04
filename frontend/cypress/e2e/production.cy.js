describe('Production Suggestion', () => {
  beforeEach(() => {
    // Setup: Create raw materials and products
    cy.visit('/raw-materials');
    
    // Create raw material 1
    cy.contains('Add Raw Material').click();
    cy.get('input[name="name"]').type('Wood');
    cy.get('input[name="stockQuantity"]').type('1000');
    cy.contains('button', 'Create').click();
    
    // Create raw material 2
    cy.contains('Add Raw Material').click();
    cy.get('input[name="name"]').type('Metal');
    cy.get('input[name="stockQuantity"]').type('500');
    cy.contains('button', 'Create').click();
    
    // Create product
    cy.visit('/');
    cy.contains('Add Product').click();
    cy.get('input[name="name"]').type('Chair');
    cy.get('input[name="value"]').type('150.00');
    
    // Add raw materials to product
    cy.contains('Add Material').click();
    cy.get('select').first().select('Wood');
    cy.get('input[placeholder="Quantity"]').first().type('10');
    
    cy.contains('button', 'Create').click();
    cy.wait(1000);
  });

  it('should display production suggestion', () => {
    cy.visit('/production');
    
    cy.contains('Production Suggestion').should('be.visible');
    cy.contains('Total Production Value').should('be.visible');
  });

  it('should calculate production based on available stock', () => {
    cy.visit('/production');
    
    cy.contains('Chair').should('be.visible');
    cy.contains('Suggested Production').should('be.visible');
  });

  it('should refresh production suggestion', () => {
    cy.visit('/production');
    
    cy.contains('Refresh').click();
    cy.contains('Total Production Value').should('be.visible');
  });
});
