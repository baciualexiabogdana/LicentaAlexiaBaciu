import Footer from "./components/Footer";
import Navbar from "./components/NavBar";
import background from "../resources/home_background.png";
import { useEffect, useState , useContext} from "react";
import { AuthContext } from "../context/AuthContext";

export default function Profile() {
  const { user } = useContext(AuthContext);
  const [magazines, setMagazines] = useState([]);
  const [loading, setLoading] = useState(true);
  const [subscription, setSubscription] = useState(null);

  useEffect(() => {
    document.title = "The Door - Profile";

    async function fetchMagazines() {
      try {
        const res = await fetch("http://localhost:8080/api/buy/my-magazines", {
          headers: {
            Authorization: `Bearer ${user?.token}`,
          },
        });

        if (!res.ok) {
          console.error("Failed to load magazines");
          return;
        }

        const data = await res.json();
        setMagazines(data);
      } finally {
        setLoading(false);
      }
    }

    async function fetchSubscription() {
      try {
        const res = await fetch("http://localhost:8080/api/user_subscription", {
          headers: {
            Authorization: `Bearer ${user?.token}`,
          },
        });

        if (!res.ok) {
          console.error("Failed to load subscription");
          return;
        }

        const data = await res.json();
        setSubscription(data); 
      } catch (err) {
        console.error(err);
      }
    }

    if (user){
      fetchMagazines();
      fetchSubscription();
    } 
  }, [user]);

  const cancelSubscription = async () => {
    await fetch("http://localhost:8080/api/payments/cancel", {
      method: "POST",
      headers: {
        Authorization: `Bearer ${user.token}`,
      },
    });

    window.location.reload();
  };

  return (
    <div className="w-full min-h-screen bg-white font-karla">
      <div
        className="relative w-full h-32 bg-cover bg-[center_top_12%]"
        style={{ backgroundImage: `url(${background})` }}
      >
        <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>
        <Navbar />
      </div>
      <section className="px-6 py-12 max-w-4xl mx-auto">
        <h1 className="text-2xl font-bold mb-4 text-[#1f2b3d]">
          My Magazines
        </h1>

        {loading ? (
          <p className="text-gray-500">Loading...</p>
        ) : magazines.length === 0 ? (
          <p className="text-gray-500">You haven't purchased any magazines yet.</p>
        ) : (
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
            {magazines.map((mag) => (
              <div
                key={mag.id}
                className="bg-white shadow rounded-xl p-4 flex flex-col"
              >
                <img
                  src={mag.cover}
                  alt={mag.title}
                  className="w-full h-64 object-cover rounded-lg mb-4"
                />

                <h3 className="font-bold text-lg mb-2">{mag.title}</h3>

                <p className="text-sm text-gray-500 mb-4">
                  {mag.description?.substring(0, 80)}...
                </p>
                <button
                  onClick={() => window.location.href = `/read/${mag.id}`}
                  className="mt-auto bg-green-500 text-white px-4 py-2 rounded-lg font-bold hover:bg-green-600 transition"
                >
                  Read now
                </button>
              </div>
            ))}
          </div>
        )}
      </section>
      {subscription && (
        <section className="px-6 py-12 max-w-4xl mx-auto">
          <h1 className="text-2xl font-bold mb-4 text-[#1f2b3d]">
            My Subscription:
          </h1>

          <div className="bg-white shadow rounded-xl p-6">
            <p className="text-lg">
              <strong>Plan:</strong> {subscription.planName}
            </p>

            <p className="text-lg">
              <strong>Price:</strong> {subscription.planPrice} RON
            </p>

            <p className="text-lg">
              <strong>Available until:</strong> {subscription.endDate}
            </p>

            <p
              className={`text-lg font-bold mt-2 ${
                subscription.status === "ACTIVE"
                  ? "text-green-600"
                  : "text-red-600"
              }`}
            >
              Status: {subscription.status}
            </p>

            <div className="flex gap-4 mt-6">
              <button
                className="px-4 py-2 bg-yellow-500 hover:bg-yellow-400 text-white font-semibold rounded-lg transition"
                onClick={() => window.location.href = "/subscriptions"}
              >
                Change Plan
              </button>

              <button
                className="px-4 py-2 bg-gray-500 hover:bg-gray-400 text-white font-semibold rounded-lg transition"
                onClick={cancelSubscription}
              >
                Cancel Subscription
              </button>
            </div>
          </div>
        </section>
      )}
      <Footer/>
    </div>
  );
}
