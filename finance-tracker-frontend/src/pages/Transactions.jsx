import { useState, useEffect } from 'react';
import {
  getTransactions,
  createTransaction,
  updateTransaction,
  deleteTransaction,
  getCategories,
  exportTransactions,
} from '../services/transactionService';


function Transactions() {
  const [transactions, setTransactions] = useState([]);
  const [categories, setCategories] = useState([]);
  const [showForm, setShowForm] = useState(false);
  const [editingId, setEditingId] = useState(null);

  const [formData, setFormData] = useState({
    amount: '',
    date: '',
    description: '',
    type: 'EXPENSE',
    categoryId: '',
  });

  // Load transactions + categories when page first opens
  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    const [txRes, catRes] = await Promise.all([getTransactions(), getCategories()]);
    setTransactions(txRes.data);
    setCategories(catRes.data);
  };

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (editingId) {
      await updateTransaction(editingId, formData);
    } else {
      await createTransaction(formData);
    }

    setFormData({ amount: '', date: '', description: '', type: 'EXPENSE', categoryId: '' });
    setEditingId(null);
    setShowForm(false);
    loadData(); // refresh the list
  };

  const handleEdit = (t) => {
    setFormData({
      amount: t.amount,
      date: t.date,
      description: t.description,
      type: t.type,
      categoryId: t.categoryId,
    });
    setEditingId(t.id);
    setShowForm(true);
  };

  const handleDelete = async (id) => {
    if (window.confirm('Delete this transaction?')) {
      await deleteTransaction(id);
      loadData();
    }
  };

  const filteredCategories = categories.filter((c) => c.type === formData.type);
  
  const handleExport = async () => {
  const response = await exportTransactions();
  const url = window.URL.createObjectURL(new Blob([response.data]));
  const link = document.createElement('a');
  link.href = url;
  link.setAttribute('download', 'transactions.csv');
  document.body.appendChild(link);
  link.click();
  link.remove();
};
  
  return (
    <div>
      <div className="flex justify-between items-center mb-6">
  <h1 className="text-2xl font-bold">Transactions</h1>
  <div className="flex gap-3">
    <button
      onClick={handleExport}
      className="bg-gray-600 text-white px-4 py-2 rounded hover:bg-gray-700"
    >
      Export CSV
    </button>
    <button
      onClick={() => { setShowForm(!showForm); setEditingId(null); }}
      className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
    >
      {showForm ? 'Cancel' : '+ Add Transaction'}
    </button>
  </div>
</div>

      {showForm && (
        <form onSubmit={handleSubmit} className="bg-white p-6 rounded-lg shadow mb-6 grid grid-cols-2 gap-4">
          <input
            type="number" step="0.01" name="amount" placeholder="Amount"
            value={formData.amount} onChange={handleChange}
            className="border rounded p-2" required
          />
          <input
            type="date" name="date"
            value={formData.date} onChange={handleChange}
            className="border rounded p-2" required
          />
          <input
            type="text" name="description" placeholder="Description"
            value={formData.description} onChange={handleChange}
            className="border rounded p-2 col-span-2"
          />
          <select name="type" value={formData.type} onChange={handleChange} className="border rounded p-2">
            <option value="EXPENSE">Expense</option>
            <option value="INCOME">Income</option>
          </select>
          <select name="categoryId" value={formData.categoryId} onChange={handleChange} className="border rounded p-2" required>
            <option value="">Select Category</option>
            {filteredCategories.map((c) => (
              <option key={c.id} value={c.id}>{c.name}</option>
            ))}
          </select>
          <button type="submit" className="col-span-2 bg-green-600 text-white py-2 rounded hover:bg-green-700">
            {editingId ? 'Update' : 'Save'} Transaction
          </button>
        </form>
      )}

      <div className="bg-white rounded-lg shadow overflow-hidden">
        <table className="w-full text-left">
          <thead className="bg-gray-100">
            <tr>
              <th className="p-3">Date</th>
              <th className="p-3">Description</th>
              <th className="p-3">Category</th>
              <th className="p-3">Type</th>
              <th className="p-3">Amount</th>
              <th className="p-3">Actions</th>
            </tr>
          </thead>
          <tbody>
            {transactions.map((t) => (
              <tr key={t.id} className="border-t">
                <td className="p-3">{t.date}</td>
                <td className="p-3">{t.description}</td>
                <td className="p-3">{t.categoryName}</td>
                <td className={`p-3 ${t.type === 'EXPENSE' ? 'text-red-600' : 'text-green-600'}`}>
                  {t.type}
                </td>
                <td className="p-3">₹{t.amount}</td>
                <td className="p-3 space-x-2">
                  <button onClick={() => handleEdit(t)} className="text-blue-600 hover:underline">Edit</button>
                  <button onClick={() => handleDelete(t.id)} className="text-red-600 hover:underline">Delete</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default Transactions;