import { BrowserRouter, Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
import './App.css';
import Login from "./pages/Login";
import Subscriptions from "./pages/Subscriptions";
import { AuthProvider } from "./context/AuthContext";
import ProtectedRoute from "./context/ProtectedRoute";
import { ToastProvider } from "./context/ToastContext";
import BuyTheLatest from "./pages/BuyTheLatest";
import ReadMagazine from "./pages/ReadMagazine";
import Contact from "./pages/Contact";
import Shop from "./pages/Shop";
import BuyMagazine from "./pages/BuyMagazine";
import ShoppingCart from "./pages/ShoppingCart";
import { CartProvider } from "./context/CartContext";
import Profile from "./pages/Profile";
import PaymentSuccess from "./pages/PaymentSuccess";

function App() {
  return (
    
    <ToastProvider>
        <AuthProvider>
          <CartProvider>
            <BrowserRouter>
              <Routes>
                <Route path="/" element={<Home />} />
                <Route path="/contact" element={<Contact />} />
                <Route path="/login" element={<Login/>} />
                <Route path="/subscriptions" element={<ProtectedRoute><Subscriptions/></ProtectedRoute>} />
                <Route path="/buy-latest" element={<BuyTheLatest/>} />
                <Route path="/shop" element={<Shop/>} />
                <Route path="/read/:id" element={<ProtectedRoute><ReadMagazine /></ProtectedRoute>} />
                <Route path="/buy-magazine/:id" element={<BuyMagazine />} />
                <Route path="/cart" element={<ShoppingCart />} />
                <Route path="/profile" element={<Profile />} />
                <Route path="/payment-success" element={<PaymentSuccess />} />
              </Routes>
            </BrowserRouter>
          </CartProvider>
         </AuthProvider>
    </ToastProvider>
  );
}

export default App;
