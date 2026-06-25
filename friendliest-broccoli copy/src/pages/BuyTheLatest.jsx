import { useEffect, useState, useContext } from "react";
import { AuthContext } from "../context/AuthContext";
import { ToastContext } from "../context/ToastContext";
import Navbar from "./components/NavBar";
import Footer from "./components/Footer";
import background from "../resources/home_background.png";
import MagazineComponent from "./components/MagazineComponent";
import useMagazineAccess from "../hooks/useMagazineAccess";

export default function BuyTheLatest() {
  const [magazine, setMagazine] = useState(null);
  const [isModalOpen, setIsModalOpen] = useState(false);

  const { user } = useContext(AuthContext);
  const { showToast } = useContext(ToastContext);
  const [hasAccess, setHasAccess] = useMagazineAccess(magazine, user, showToast);

  useEffect(() => {
    document.title = "The Door - Buy the Latest";

    fetch("http://localhost:8080/api/magazines/latest")
      .then((res) => res.json())
      .then((data) => setMagazine(data))
      .catch(() => {
        showToast("Eroare la încărcarea revistei", "error");
      });
  }, [showToast]);

  if (!magazine) return <div className="text-white p-10">Loading...</div>;

  return (
    <div className="w-full min-h-screen bg-white">
      <div
        className="relative w-full h-24 bg-cover bg-[center_top_4%]"
        style={{ backgroundImage: `url(${background})` }}
      >
        <div className="absolute inset-0 bg-zinc-500/50"></div>
        <Navbar />
      </div>

        <MagazineComponent
          magazine={magazine}
          user={user}
          hasAccess={hasAccess}
          isModalOpen={isModalOpen}
          setIsModalOpen={setIsModalOpen}
          showToast={showToast}
          setHasAccess={setHasAccess}
      />

      <Footer />
    </div>
  );
}
