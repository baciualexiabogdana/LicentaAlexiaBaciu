import Footer from "./components/Footer";
import Navbar from "./components/NavBar";
import background from "../resources/home_background.png";
import { useContext, useEffect, useState } from "react";
import { useCart } from "../context/CartContext";
import { CheckoutModal } from "./components/CheckoutModal";
import { AuthContext } from "../context/AuthContext";
import { ToastContext } from "../context/ToastContext";

export default function ShoppingCart() {
  const { items, removeItem, decrementQty, incrementQty} = useCart();
  const {user} = useContext(AuthContext);
  const [modalOpen, setModalOpen] = useState(false);
  const { showToast } = useContext(ToastContext);

  useEffect(() => {
    document.title = "The Door - Cart";
  }, []);

  const total = items.reduce((sum, item) => {
    const price = Number(item.price) || 0;
    const qty = Number(item.qty) || 1;
    return sum + price * qty;
  }, 0);

  function handleCheckout() {
    const hasPhysical = items.some(
      (item) => item.type?.toLowerCase() === "physical",
    );

    if (hasPhysical) {
      setModalOpen(true);
    } else {
      handlePay({ shipping: null, items }); 
   }
  }

  async function handlePay({ shipping, items: cartItems }) {
      console.log("handlePay CALLED");
    try {
      const digitalMagazineIds = cartItems
        .filter(item => item.type === "digital")
        .map(item => item.magazineId.toString());

      const physicalMagazineIds = cartItems
        .filter(item => item.type === "physical")
        .map(item => item.magazineId.toString());

      const payload = {
          digitalMagazineIds,
          physicalMagazineIds,
          shippingAddress: physicalMagazineIds.length > 0 ? shipping : null,
          total
      };

      const res = await fetch("http://localhost:8080/api/payments/create-session", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${user.token}`
        },
        body: JSON.stringify(payload)
      });

      const data = await res.json();
      window.location.href = data.url;

    } catch (err) {
      console.log(err.message);
      showToast(err.message, "error");
    }
  }

  return (
    <div className="w-full min-h-screen bg-white font-karla">
      <div
        className="relative w-full h-32 bg-cover bg-[center_top_12%]"
        style={{ backgroundImage: `url(${background})` }}
      >
        <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>
        <Navbar />
      </div>

      <section className="px-6 py-12 max-w-3xl mx-auto">
        <h1 className="text-4xl font-black mb-10 text-[#1f2b3d]">Your Cart</h1>

        {items.length === 0 ? (
          <p className="text-gray-500 text-lg">Your cart is empty.</p>
        ) : (
          <>
            <div className="flex flex-col gap-4">
              {items.map((item) => {
                const price = Number(item.price) || 0;
                const qty = Number(item.qty) || 1;

                return (
                  <div
                    key={item.id}
                    className="flex items-center justify-between bg-white shadow p-4 rounded-lg"
                  >
                    <div className="flex items-center gap-4">
                      <img
                        src={item.cover}
                        alt={item.title}
                        className="w-20 h-28 rounded object-cover"
                      />
                      <div>
                        <h3 className="font-bold">{item.title}</h3>
                        <p className="text-sm text-gray-500 capitalize">
                          {item.type}
                        </p>
                        <p className="font-semibold">
                          {(price * qty).toFixed(2)} RON
                        </p>
                        {qty > 1 && (
                          <p className="text-sm text-gray-500">
                            Quantity: {qty}
                          </p>
                        )}
                      </div>
                    </div>

                    <div className="flex items-center gap-3">
                      {item.type === "physical" && (
                        <div className="flex items-center gap-2">
                          <button
                            onClick={() => decrementQty(item.id)}
                            className="px-2 py-1 bg-gray-200 rounded hover:bg-gray-300"
                          >
                            -
                          </button>

                          <span className="font-semibold">{qty}</span>

                          <button
                            onClick={() => incrementQty(item.id)}
                            className="px-2 py-1 bg-gray-200 rounded hover:bg-gray-300"
                          >
                            +
                          </button>
                        </div>
                      )}
                      {item.type === "digital" && (
                        <button
                          onClick={() => {
                            const digitalItem = items.find(i => i.id === item.id);
                            // verificăm dacă există și physical pentru aceeași revistă
                            const hasPhysical = items.some(
                              i => i.type === "physical" && i.magazineId === digitalItem.magazineId
                            );

                            const removedDigital = removeItem(item.id);

                            if (removedDigital && hasPhysical) {
                              showToast(
                                "You cannot buy physical unless you have a digital version",
                                "info"
                              );
                            }
                          }}
                          
                          className="text-red-500 font-bold hover:text-red-700 transition"
                        >
                          Remove
                        </button>
                      )}
                    </div>
                  </div>
                );
              })}
            </div>

            <div className="text-right mt-10">
              <p className="text-xl font-bold mb-4">
                Total: {total.toFixed(2)} RON
              </p>
              <button
                onClick={handleCheckout}
                className="bg-green-500 text-white px-8 py-3 rounded-lg text-xl font-bold hover:bg-green-600 transition"
              >
                Proceed to Checkout
              </button>
            </div>
          </>
        )}
      </section>

      <Footer />

      <CheckoutModal
        isOpen={modalOpen}
        onClose={() => setModalOpen(false)}
        onPay={handlePay}
        cartItems={items}
      />
    </div>
  );
}
