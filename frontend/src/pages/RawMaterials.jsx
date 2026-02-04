import React, { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchRawMaterials, deleteRawMaterial } from '../store/slices/rawMaterialsSlice';
import RawMaterialForm from '../components/RawMaterialForm';
import { FaEdit, FaTrash, FaPlus } from 'react-icons/fa';
import './RawMaterials.css';

function RawMaterials() {
  const dispatch = useDispatch();
  const { items: rawMaterials, loading, error } = useSelector(state => state.rawMaterials);
  const [showForm, setShowForm] = useState(false);
  const [editingMaterial, setEditingMaterial] = useState(null);

  useEffect(() => {
    dispatch(fetchRawMaterials());
  }, [dispatch]);

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this raw material?')) {
      await dispatch(deleteRawMaterial(id));
      dispatch(fetchRawMaterials());
    }
  };

  const handleEdit = (material) => {
    setEditingMaterial(material);
    setShowForm(true);
  };

  const handleCloseForm = () => {
    setShowForm(false);
    setEditingMaterial(null);
  };

  const handleFormSuccess = () => {
    handleCloseForm();
    dispatch(fetchRawMaterials());
  };

  if (loading && rawMaterials.length === 0) {
    return <div className="container loading">Loading raw materials...</div>;
  }

  if (error) {
    return <div className="container error">Error: {error}</div>;
  }

  return (
    <div className="container">
      <div className="page-header">
        <h2>Raw Materials</h2>
        <button className="btn btn-primary" onClick={() => setShowForm(true)}>
          <FaPlus /> Add Raw Material
        </button>
      </div>

      {rawMaterials.length === 0 ? (
        <div className="card">
          <p>No raw materials found. Create your first raw material!</p>
        </div>
      ) : (
        <div className="card">
          <table className="table">
            <thead>
              <tr>
                <th>Name</th>
                <th>Stock Quantity</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {rawMaterials.map(material => (
                <tr key={material.id}>
                  <td>{material.name}</td>
                  <td>
                    <span className={`stock-badge ${material.stockQuantity < 100 ? 'low-stock' : ''}`}>
                      {material.stockQuantity}
                    </span>
                  </td>
                  <td>
                    <div className="table-actions">
                      <button
                        className="btn-icon btn-edit"
                        onClick={() => handleEdit(material)}
                        title="Edit"
                      >
                        <FaEdit />
                      </button>
                      <button
                        className="btn-icon btn-delete"
                        onClick={() => handleDelete(material.id)}
                        title="Delete"
                      >
                        <FaTrash />
                      </button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {showForm && (
        <RawMaterialForm
          material={editingMaterial}
          onClose={handleCloseForm}
          onSuccess={handleFormSuccess}
        />
      )}
    </div>
  );
}

export default RawMaterials;
