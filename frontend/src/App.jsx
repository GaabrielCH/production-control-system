import React from 'react';
import { Routes, Route, Link } from 'react-router-dom';
import Products from './pages/Products';
import RawMaterials from './pages/RawMaterials';
import ProductionSuggestion from './pages/ProductionSuggestion';
import './App.css';

function App() {
  return (
    <div className="app">
      <nav className="navbar">
        <div className="container">
          <h1 className="logo">Production Control System</h1>
          <div className="nav-links">
            <Link to="/" className="nav-link">Products</Link>
            <Link to="/raw-materials" className="nav-link">Raw Materials</Link>
            <Link to="/production" className="nav-link">Production</Link>
          </div>
        </div>
      </nav>

      <main className="main-content">
        <Routes>
          <Route path="/" element={<Products />} />
          <Route path="/raw-materials" element={<RawMaterials />} />
          <Route path="/production" element={<ProductionSuggestion />} />
        </Routes>
      </main>
    </div>
  );
}

export default App;
