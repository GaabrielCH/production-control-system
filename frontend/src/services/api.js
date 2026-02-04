import axios from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Products API
export const productsAPI = {
  getAll: () => api.get('/products'),
  getById: (id) => api.get(`/products/${id}`),
  create: (product) => api.post('/products', product),
  update: (id, product) => api.put(`/products/${id}`, product),
  delete: (id) => api.delete(`/products/${id}`),
  addRawMaterial: (productId, rawMaterial) => 
    api.post(`/products/${productId}/raw-materials`, rawMaterial),
  removeRawMaterial: (productId, rawMaterialAssociationId) => 
    api.delete(`/products/${productId}/raw-materials/${rawMaterialAssociationId}`),
};

// Raw Materials API
export const rawMaterialsAPI = {
  getAll: () => api.get('/raw-materials'),
  getById: (id) => api.get(`/raw-materials/${id}`),
  create: (rawMaterial) => api.post('/raw-materials', rawMaterial),
  update: (id, rawMaterial) => api.put(`/raw-materials/${id}`, rawMaterial),
  delete: (id) => api.delete(`/raw-materials/${id}`),
};

// Production API
export const productionAPI = {
  getSuggestion: () => api.get('/production/suggestion'),
};

export default api;
