import { Link, Outlet, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

function Layout() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <div className="min-h-screen bg-gray-50">
      <nav className="bg-white shadow px-6 py-4 flex justify-between items-center">
        <div className="flex gap-6">
          <Link to="/dashboard" className="font-bold text-lg">Finance Tracker</Link>
          <Link to="/dashboard" className="text-gray-600 hover:text-blue-600">Dashboard</Link>
          <Link to="/transactions" className="text-gray-600 hover:text-blue-600">Transactions</Link>
          <Link to="/budgets" className="text-gray-600 hover:text-blue-600">Budgets</Link>
        </div>
        <div className="flex items-center gap-4">
          <span className="text-gray-600">Hi, {user}</span>
          <button onClick={handleLogout} className="text-red-600 hover:underline">Logout</button>
        </div>
      </nav>
      <main className="p-6">
        <Outlet />
      </main>
    </div>
  );
}

export default Layout;