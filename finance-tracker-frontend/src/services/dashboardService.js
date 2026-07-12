import api from './api';

export const getTransactions = () => api.get('/transactions');
export const getBudgetAnalysis = () => api.get('/budget-analysis');