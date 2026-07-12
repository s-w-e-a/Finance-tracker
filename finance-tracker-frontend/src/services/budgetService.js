import api from './api';

export const getBudgets = () => api.get('/budgets');
export const createBudget = (data) => api.post('/budgets', data);
export const deleteBudget = (id) => api.delete(`/budgets/${id}`);
export const getBudgetAnalysis = () => api.get('/budget-analysis');