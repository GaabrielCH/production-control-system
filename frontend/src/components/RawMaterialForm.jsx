import React, { useState, useEffect } from 'react';
import { useDispatch } from 'react-redux';
import { createRawMaterial, updateRawMaterial } from '../store/slices/rawMaterialsSlice';
import { FaTimes } from 'react-icons/fa';
import './RawMaterialForm.css';

function RawMaterialForm({ material, onClose, onSuccess }) {
  const dispatch = useDispatch();
  const [formData, setFormData] = useState({
    name: '',
    stockQuantity: ''
  });

  useEffect(() => {
    if (material) {
      setFormData({
        name: material.name || '',
        stockQuantity: material.stockQuantity || ''
      });
    }
  }, [material]);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const materialData = {
      name: formData.name,
      stockQuantity: parseFloat(formData.stockQuantity)
    };

    try {
      if (material) {
        await dispatch(updateRawMaterial({ id: material.id, rawMaterial: materialData })).unwrap();
      } else {
        await dispatch(createRawMaterial(materialData)).unwrap();
      }
      onSuccess();
    } catch (error) {
      console.error('Error saving raw material:', error);
      alert('Error saving raw material: ' + error.message);
    }
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal" onClick={e => e.stopPropagation()}>
        <div className="modal-header">
          <h2>{material ? 'Edit Raw Material' : 'New Raw Material'}</h2>
          <button className="btn-close" onClick={onClose}>
            <FaTimes />
          </button>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="name">Material Name *</label>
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
            <label htmlFor="stockQuantity">Stock Quantity *</label>
            <input
              type="number"
              id="stockQuantity"
              name="stockQuantity"
              className="form-control"
              value={formData.stockQuantity}
              onChange={handleChange}
              step="0.01"
              min="0"
              required
            />
          </div>

          <div className="form-actions">
            <button type="button" className="btn btn-secondary" onClick={onClose}>
              Cancel
            </button>
            <button type="submit" className="btn btn-primary">
              {material ? 'Update' : 'Create'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default RawMaterialForm;
