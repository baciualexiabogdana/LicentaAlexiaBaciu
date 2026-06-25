import prettyLine from "../../resources/prettyLine.png";
import prettyLineBot from "../../resources/prettyLineBot.png";
import MagazineHomeView from "./MagazineHomeView";
import { useEffect, useState, useContext } from "react";
import { useNavigate } from "react-router-dom";
import BuyModal from "./BuyModal";
import { AuthContext } from "../../context/AuthContext";
import { ToastContext } from "../../context/ToastContext";
import useMagazineAccess from "../../hooks/useMagazineAccess";

export default function StoreSection() {
  const { user, loading } = useContext(AuthContext);
  const { showToast } = useContext(ToastContext);
  const [magazines, setMagazines] = useState([]);
  const navigate = useNavigate();

  const [isModalOpen, setIsModalOpen] = useState(false);
  const [selectedMagazine, setSelectedMagazine] = useState(null);

  const openModal = (magazine) => {
    setSelectedMagazine(magazine);
    setIsModalOpen(true);
  };

  const [hasAccess] = useMagazineAccess(selectedMagazine, user, showToast)

  useEffect(() => {
    fetch("http://localhost:8080/api/magazines")
      .then((res) => res.json())
      .then((data) => setMagazines(data));
  }, []);


if (loading) {
  return <div className="text-center py-10">Loading...</div>;
}


  return (
    <section className="py-30 px-6 md:px-16 bg-white">
      {/* top decoration */}
      <section className="pb-16">
        <img
          src={prettyLine}
          alt="pretty line decoration"
          className="w-65 h-24 flex justify-center mx-auto mb-10s"
        />
      </section>

      {/* magazine grid */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
        {magazines.length === 0 ? (
          <p className="col-span-full text-center text-gray-500">
            Loading magazines...
          </p>
        ) : (
          magazines.map((magazine) => (
            <MagazineHomeView
                key={magazine.id}
                img={magazine.cover}
                title={magazine.title}
                price={magazine.price}
                onBuy={() => openModal(magazine)}
                user={user}
                onViewDetails={() => navigate(`/buy-magazine/${magazine.id}`, { state: { magazine },})}
            />
          ))
        )}
      </div>

        {isModalOpen && (
        <BuyModal
          magazine={selectedMagazine}
          user={user}
          showToast={showToast}
          onClose={() => setIsModalOpen(false)}
          hasAccess={hasAccess} 
        />
      )}

      {/* bottom decoration */}
      <section className="pt-10">
        <img
          src={prettyLineBot}
          alt="pretty line decoration"
          className="w-65 h-24 flex justify-center mx-auto mb-10s"
        />
      </section>
    </section>
  );
}
