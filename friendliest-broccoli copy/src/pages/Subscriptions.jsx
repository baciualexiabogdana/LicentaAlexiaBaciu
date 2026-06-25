import { useEffect, useState, useContext } from "react";
import background from "../resources/home_background.png";
import Navbar from "./components/NavBar";
import Footer from "./components/Footer";
import { AuthContext } from "../context/AuthContext";

export default function Subscriptions() {
  const { user } = useContext(AuthContext);

  useEffect(() => {
    document.title = "The Door - Subscription Plans";
  }, []);
  const [plans, setPlans] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPlans = async () => {
      try {
        const response = await fetch("http://localhost:8080/api/subscriptions");

        if (!response.ok) {
          throw new Error("Failed to load subscription plans");
        }

        const data = await response.json();
        setPlans(data);
      } catch (error) {
        console.error("Error loading plans:", error);
      } finally {
        setLoading(false);
      }
    };

    fetchPlans();
  }, []);

  const startSubscription = async (planId) => {
    const res = await fetch("http://localhost:8080/api/payments/create-subscription-session", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${user.token}`,
      },
      body: JSON.stringify({ planId }),
    });

    const data = await res.json();
    window.location.href = data.url;
  };


  if (loading) {
    return (
      <div className="w-full h-screen flex items-center justify-center text-white text-4xl font-karla">
        Loading plans...
      </div>
    );
  }

  return (
    <div className="w-full min-h-screen relative font-karla">
      <Navbar />
      <div className="absolute inset-0 -z-10">
        <img
          src={background}
          alt="background for the subsctiption page"
          className="absolute inset-0 w-full h-full object-cover"
        />
        <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>
      </div>

      <div className="relative z-10 max-w-6xl mx-auto pt-32 pb-20 px-6 text-white">
        <h1 className="text-5xl  mb-16 text-left font-play">
          Subscription Plans:
        </h1>

        <div className="grid grid-cols-1 md:grid-cols-3 gap-16">
          {plans.map((plan) => (
            <div
              key={plan.id}
              className="p-8 rounded-2xl backdrop-blur-md bg-white/10 border border-white/20 shadow-xl transition hover:scale-105 hover:bg-white/20"
            >
              <h2 className="text-4xl font-bold mb-4">{plan.name}</h2>
              <p className="text-lg mb-6 opacity-90">{plan.description}</p>

              <p className="text-5xl font-semibold mb-2">{plan.price} RON</p>
              <p className="text-md mb-8 opacity-80">
                {plan.durationInDays} days access
              </p>

              <button className="w-full bg-yellow-500 hover:bg-yellow-400 text-white font-semibold py-3 rounded-xl transition"
                      onClick={() => startSubscription(plan.id)}
              >
                Choose Plan
              </button>
            </div>
          ))}
        </div>
      </div>
      <Footer />
    </div>
  );
}
