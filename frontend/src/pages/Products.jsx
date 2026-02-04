import React, { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchProducts, deleteProduct } from '../store/slices/productsSlice';
import { fetchRawMaterials } from '../store/slices/rawMaterialsSlice';
import ProductForm from '../components/ProductForm';
import { FaEdit, FaTrash, FaPlus } from 'react-icons/fa';
import './Products.css';

function Products() {
  const dispatch = useDispatch();
  const { items: products, loading, error } = useSelector(state => state.products);
  const { items: rawMaterials } = useSelector(state => state.rawMaterials);
  const [showForm, setShowForm] = useState(false);
  const [editingProduct, setEditingProduct] = useState(null);

  useEffect(() => {
    dispatch(fetchProducts());
    dispatch(fetchRawMaterials());
  }, [dispatch]);

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this product?')) {
      await dispatch(deleteProduct(id));
      dispatch(fetchProducts());
    }
  };

  const handleEdit = (product) => {
    setEditingProduct(product);
    setShowForm(true);
  };

  const handleCloseForm = () => {
    setShowForm(false);
    setEditingProduct(null);
  };

  const handleFormSuccess = () => {
    handleCloseForm();
    dispatch(fetchProducts());
  };

  if (loading && products.length === 0) {
    return <div className="container loading">Loading products...</div>;
  }

  if (error) {
    return <div className="container error">Error: {error}</div>;
  }

  return (
    <div className="container">
      <div className="page-header">
        <h2>Products</h2>
        <button className="btn btn-primary" onClick={() => setShowForm(true)}>
          <FaPlus /> Add Product
        </button>
      </div>

      {products.length === 0 ? (
        <div className="card">
          <p>No products found. Create your first product!</p>
        </div>
      ) : (
        <div className="products-grid">
          {products.map(product => (
            <div key={product.id} className="product-card card">
              <div className="product-header">
                <h3>{product.name}</h3>
                <div className="product-actions">
                  <button 
                    className="btn-icon btn-edit" 
                    onClick={() => handleEdit(product)}
                    title="Edit"
                  >
                    <FaEdit />
                  </button>
                  <button 
                    className="btn-icon btn-delete" 
                    onClick={() => handleDelete(product.id)}
                    title="Delete"
                  >
                    <FaTrash />
                  </button>
                </div>
              </div>
              <div className="product-value">
                Value: ${product.value.toFixed(2)}
              </div>
              {product.rawMaterials && product.rawMaterials.length > 0 && (
                <div className="product-materials">
                  <h4>Raw Materials:</h4>
                  <ul>
                    {product.rawMaterials.map(rm => (
                      <li key={rm.id}>
                        {rm.rawMaterialName}: {rm.quantityRequired}
                      </li>
                    ))}
                  </ul>
                </div>
              )}
            </div>
          ))}
        </div>
      )}

      {showForm && (
        <ProductForm
          product={editingProduct}
          rawMaterials={rawMaterials}
          onClose={handleCloseForm}
          onSuccess={handleFormSuccess}
        />
      )}
    </div>
  );
}

export default Products;
