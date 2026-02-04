import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import { productionAPI } from '../../services/api';

export const fetchProductionSuggestion = createAsyncThunk(
  'production/fetchSuggestion',
  async () => {
    const response = await productionAPI.getSuggestion();
    return response.data;
  }
);

const productionSlice = createSlice({
  name: 'production',
  initialState: {
    suggestion: null,
    loading: false,
    error: null,
  },
  reducers: {
    clearSuggestion: (state) => {
      state.suggestion = null;
    },
    clearError: (state) => {
      state.error = null;
    },
  },
  extraReducers: (builder) => {
    builder
      .addCase(fetchProductionSuggestion.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchProductionSuggestion.fulfilled, (state, action) => {
        state.loading = false;
        state.suggestion = action.payload;
      })
      .addCase(fetchProductionSuggestion.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message;
      });
  },
});

export const { clearSuggestion, clearError } = productionSlice.actions;
export default productionSlice.reducer;
