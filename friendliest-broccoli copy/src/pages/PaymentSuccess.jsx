import { useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { useCart } from "../context/CartContext";

export default function PaymentSuccess() {
  const navigate = useNavigate();
  const { clearCart } = useCart();
  

  useEffect(() => {
    setTimeout(() => {
      clearCart();
      navigate("/profile");
    }, 2000);
  }, []);

  return (
    <div className="text-center mt-20">
      <h1 className="text-3xl font-bold text-green-600">Payment succeeded!</h1>
      <p className="mt-4 text-lg">Redirecting to your profile...</p>
    </div>
  );
}
