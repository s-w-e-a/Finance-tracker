import { useState, useEffect } from 'react';
import { PieChart, Pie, Cell, Tooltip, Legend, ResponsiveContainer, BarChart, Bar, XAxis, YAxis, CartesianGrid } from 'recharts';
import { getTransactions, getBudgetAnalysis } from '../services/dashboardService';

const COLORS = ['#3B82F6', '#EF4444', '#10B981', '#F59E0B', '#8B5CF6', '#EC4899'];

function Dashboard() {
  const [transactions, setTransactions] = useState([]);
  const [analysis, setAnalysis] = useState([]);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    const [txRes, analysisRes] = await Promise.all([getTransactions(), getBudgetAnalysis()]);
    setTransactions(txRes.data);
    setAnalysis(analysisRes.data);
  };

  // --- Calculate summary numbers ---
  const totalIncome = transactions
    .filter((t) => t.type === 'INCOME')
    .reduce((sum, t) => sum + Number(t.amount), 0);

  const totalExpense = transactions
    .filter((t) => t.type === 'EXPENSE')
    .reduce((sum, t) => sum + Number(t.amount), 0);

  const balance = totalIncome - totalExpense;

  // --- Prepare data for the Pie Chart: spending grouped by category ---
  const categoryTotals = {};
  transactions
    .filter((t) => t.type === 'EXPENSE')
    .forEach((t) => {
      categoryTotals[t.categoryName] = (categoryTotals[t.categoryName] || 0) + Number(t.amount);
    });

  const pieData = Object.entries(categoryTotals).map(([name, value]) => ({ name, value }));

  return (
    <div>
      <h1 className="text-2xl font-bold mb-6">Dashboard</h1>

      {/* Summary Cards */}
      <div className="grid grid-cols-3 gap-4 mb-8">
        <div className="bg-white p-4 rounded-lg shadow">
          <p className="text-gray-500 text-sm">Total Income</p>
          <p className="text-2xl font-bold text-green-600">₹{totalIncome.toFixed(2)}</p>
        </div>
        <div className="bg-white p-4 rounded-lg shadow">
          <p className="text-gray-500 text-sm">Total Expense</p>
          <p className="text-2xl font-bold text-red-600">₹{totalExpense.toFixed(2)}</p>
        </div>
        <div className="bg-white p-4 rounded-lg shadow">
          <p className="text-gray-500 text-sm">Balance</p>
          <p className={`text-2xl font-bold ${balance >= 0 ? 'text-blue-600' : 'text-red-600'}`}>
            ₹{balance.toFixed(2)}
          </p>
        </div>
      </div>

      <div className="grid grid-cols-2 gap-6">
        {/* Pie Chart: spending by category */}
        <div className="bg-white p-6 rounded-lg shadow">
          <h2 className="font-semibold mb-4">Spending by Category</h2>
          {pieData.length > 0 ? (
            <ResponsiveContainer width="100%" height={300}>
              <PieChart>
                <Pie data={pieData} dataKey="value" nameKey="name" cx="50%" cy="50%" outerRadius={100} label>
                  {pieData.map((entry, index) => (
                    <Cell key={index} fill={COLORS[index % COLORS.length]} />
                  ))}
                </Pie>
                <Tooltip />
                <Legend />
              </PieChart>
            </ResponsiveContainer>
          ) : (
            <p className="text-gray-500">No expense data yet</p>
          )}
        </div>

        {/* Budget Analysis */}
        <div className="bg-white p-6 rounded-lg shadow">
          <h2 className="font-semibold mb-4">Budget Analysis</h2>
          {analysis.length > 0 ? (
            <div className="space-y-4">
              {analysis.map((a) => (
                <div key={a.categoryId}>
                  <div className="flex justify-between text-sm mb-1">
                    <span>{a.categoryName}</span>
                    <span>₹{a.amountSpent} / ₹{a.monthlyLimit}</span>
                  </div>
                  <div className="w-full bg-gray-200 rounded-full h-3">
                    <div
                      className={`h-3 rounded-full ${a.overBudget ? 'bg-red-500' : 'bg-green-500'}`}
                      style={{ width: `${Math.min(a.percentageUsed, 100)}%` }}
                    ></div>
                  </div>
                  {a.overBudget && <p className="text-red-500 text-xs mt-1">Over budget!</p>}
                </div>
              ))}
            </div>
          ) : (
            <p className="text-gray-500">No budgets set yet</p>
          )}
        </div>
      </div>
    </div>
  );
}

export default Dashboard;