import React, { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchProductionSuggestion } from '../store/slices/productionSlice';
import { FaSync, FaIndustry } from 'react-icons/fa';
import './ProductionSuggestion.css';

function ProductionSuggestion() {
  const dispatch = useDispatch();
  const { suggestion, loading, error } = useSelector(state => state.production);

  useEffect(() => {
    dispatch(fetchProductionSuggestion());
  }, [dispatch]);

  const handleRefresh = () => {
    dispatch(fetchProductionSuggestion());
  };

  if (loading) {
    return <div className="container loading">Calculating production suggestion...</div>;
  }

  if (error) {
    return <div className="container error">Error: {error}</div>;
  }

  return (
    <div className="container">
      <div className="page-header">
        <h2>
          <FaIndustry /> Production Suggestion
        </h2>
        <button className="btn btn-primary" onClick={handleRefresh}>
          <FaSync /> Refresh
        </button>
      </div>

      {!suggestion || suggestion.suggestedProduction.length === 0 ? (
        <div className="card empty-state">
          <FaIndustry size={48} color="#ccc" />
          <h3>No Production Possible</h3>
          <p>
            There are no products that can be produced with the current raw materials stock.
            Please check your inventory and product configurations.
          </p>
        </div>
      ) : (
        <>
          <div className="total-value-card card">
            <h3>Total Production Value</h3>
            <div className="total-value">
              ${suggestion.totalValue.toFixed(2)}
            </div>
          </div>

          <div className="card">
            <h3>Suggested Production</h3>
            <table className="table production-table">
              <thead>
                <tr>
                  <th>Product</th>
                  <th>Quantity</th>
                  <th>Unit Value</th>
                  <th>Total Value</th>
                </tr>
              </thead>
              <tbody>
                {suggestion.suggestedProduction.map((item, index) => (
                  <tr key={index}>
                    <td className="product-name">{item.productName}</td>
                    <td className="quantity">{item.quantity}</td>
                    <td className="unit-value">${item.productValue.toFixed(2)}</td>
                    <td className="total-value-cell">${item.totalValue.toFixed(2)}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>

          <div className="card info-card">
            <h4>ℹ️ How it works</h4>
            <p>
              The system prioritizes products by their value (highest first) and calculates
              the maximum quantity that can be produced based on available raw materials.
              Once materials are allocated to a product, they are not available for
              subsequent products in the list.
            </p>
          </div>
        </>
      )}
    </div>
  );
}

export default ProductionSuggestion;
