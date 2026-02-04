import React, { useState, useEffect } from 'react';
import { useDispatch } from 'react-redux';
import { createProduct, updateProduct } from '../store/slices/productsSlice';
import { FaTimes, FaPlus, FaTrash } from 'react-icons/fa';
import './ProductForm.css';

function ProductForm({ product, rawMaterials, onClose, onSuccess }) {
  const dispatch = useDispatch();
  const [formData, setFormData] = useState({
    name: '',
    value: '',
    rawMaterials: []
  });

  useEffect(() => {
    if (product) {
      setFormData({
        name: product.name || '',
        value: product.value || '',
        rawMaterials: product.rawMaterials || []
      });
    }
  }, [product]);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleAddRawMaterial = () => {
    setFormData(prev => ({
      ...prev,
      rawMaterials: [...prev.rawMaterials, {
        rawMaterialId: '',
        quantityRequired: ''
      }]
    }));
  };

  const handleRawMaterialChange = (index, field, value) => {
    const updatedRawMaterials = [...formData.rawMaterials];
    updatedRawMaterials[index] = {
      ...updatedRawMaterials[index],
      [field]: value
    };
    setFormData(prev => ({
      ...prev,
      rawMaterials: updatedRawMaterials
    }));
  };

  const handleRemoveRawMaterial = (index) => {
    setFormData(prev => ({
      ...prev,
      rawMaterials: prev.rawMaterials.filter((_, i) => i !== index)
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const productData = {
      name: formData.name,
      value: parseFloat(formData.value),
      rawMaterials: formData.rawMaterials
        .filter(rm => rm.rawMaterialId && rm.quantityRequired)
        .map(rm => ({
          rawMaterialId: parseInt(rm.rawMaterialId),
          quantityRequired: parseFloat(rm.quantityRequired)
        }))
    };

    try {
      if (product) {
        await dispatch(updateProduct({ id: product.id, product: productData })).unwrap();
      } else {
        await dispatch(createProduct(productData)).unwrap();
      }
      onSuccess();
    } catch (error) {
      console.error('Error saving product:', error);
      alert('Error saving product: ' + error.message);
    }
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal product-form-modal" onClick={e => e.stopPropagation()}>
        <div className="modal-header">
          <h2>{product ? 'Edit Product' : 'New Product'}</h2>
          <button className="btn-close" onClick={onClose}>
            <FaTimes />
          </button>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="name">Product Name *</label>
            <input
              type="text"
              id="name"
              name="name"
              className="form-control"
              value={formData.name}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label htmlFor="value">Value ($) *</label>
            <input
              type="number"
              id="value"
              name="value"
              className="form-control"
              value={formData.value}
              onChange={handleChange}
              step="0.01"
              min="0"
              required
            />
          </div>

          <div className="raw-materials-section">
            <div className="section-header">
              <h3>Raw Materials</h3>
              <button
                type="button"
                className="btn btn-secondary btn-sm"
                onClick={handleAddRawMaterial}
              >
                <FaPlus /> Add Material
              </button>
            </div>

            {formData.rawMaterials.map((rm, index) => (
              <div key={index} className="raw-material-row">
                <div className="form-group">
                  <select
                    className="form-control"
                    value={rm.rawMaterialId}
                    onChange={(e) => handleRawMaterialChange(index, 'rawMaterialId', e.target.value)}
                  >
                    <option value="">Select Material</option>
                    {rawMaterials.map(material => (
                      <option key={material.id} value={material.id}>
                        {material.name}
                      </option>
                    ))}
                  </select>
                </div>
                <div className="form-group">
                  <input
                    type="number"
                    className="form-control"
                    placeholder="Quantity"
                    value={rm.quantityRequired}
                    onChange={(e) => handleRawMaterialChange(index, 'quantityRequired', e.target.value)}
                    step="0.01"
                    min="0"
                  />
                </div>
                <button
                  type="button"
                  className="btn-icon btn-delete"
                  onClick={() => handleRemoveRawMaterial(index)}
                >
                  <FaTrash />
                </button>
              </div>
            ))}
          </div>

          <div className="form-actions">
            <button type="button" className="btn btn-secondary" onClick={onClose}>
              Cancel
            </button>
            <button type="submit" className="btn btn-primary">
              {product ? 'Update' : 'Create'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default ProductForm;
