import { useState, useEffect } from 'react';
import { getBudgets, createBudget, deleteBudget } from '../services/budgetService';
import { getCategories } from '../services/transactionService';

function Budgets() {
  const [budgets, setBudgets] = useState([]);
  const [categories, setCategories] = useState([]);
  const [showForm, setShowForm] = useState(false);

  const [formData, setFormData] = useState({
    monthlyLimit: '',
    categoryId: '',
  });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    const [budgetRes, catRes] = await Promise.all([getBudgets(), getCategories()]);
    setBudgets(budgetRes.data);
    setCategories(catRes.data);
  };

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    await createBudget(formData);
    setFormData({ monthlyLimit: '', categoryId: '' });
    setShowForm(false);
    loadData();
  };

  const handleDelete = async (id) => {
    if (window.confirm('Delete this budget?')) {
      await deleteBudget(id);
      loadData();
    }
  };

  return (
    <div>
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-2xl font-bold">Budgets</h1>
        <button
          onClick={() => setShowForm(!showForm)}
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          {showForm ? 'Cancel' : '+ Add Budget'}
        </button>
      </div>

      {showForm && (
        <form onSubmit={handleSubmit} className="bg-white p-6 rounded-lg shadow mb-6 grid grid-cols-2 gap-4">
          <input
            type="number" step="0.01" name="monthlyLimit" placeholder="Monthly Limit (₹)"
            value={formData.monthlyLimit} onChange={handleChange}
            className="border rounded p-2" required
          />
          <select name="categoryId" value={formData.categoryId} onChange={handleChange} className="border rounded p-2" required>
            <option value="">Select Category</option>
            {categories.map((c) => (
              <option key={c.id} value={c.id}>{c.name}</option>
            ))}
          </select>
          <button type="submit" className="col-span-2 bg-green-600 text-white py-2 rounded hover:bg-green-700">
            Save Budget
          </button>
        </form>
      )}

      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        {budgets.map((b) => (
          <div key={b.id} className="bg-white p-4 rounded-lg shadow flex justify-between items-center">
            <div>
              <p className="font-semibold">{b.categoryName}</p>
              <p className="text-gray-600 text-sm">₹{b.monthlyLimit} for {b.month}/{b.year}</p>
            </div>
            <button onClick={() => handleDelete(b.id)} className="text-red-600 hover:underline">Delete</button>
          </div>
        ))}
      </div>
    </div>
  );
}

export default Budgets;