import { useLocation, useParams } from "react-router-dom";
import { useEffect, useState, useContext } from "react";
import { AuthContext } from "../context/AuthContext";
import { ToastContext } from "../context/ToastContext";
import Navbar from "./components/NavBar";
import Footer from "./components/Footer";
import background from "../resources/home_background.png";
import MagazineComponent from "./components/MagazineComponent";

export default function BuyMagazine() {
  const { state } = useLocation();
  const { id } = useParams();

  const { user } = useContext(AuthContext);
  const { showToast } = useContext(ToastContext);

  // 1. Revista venită din navigate()
  const [magazine, setMagazine] = useState(state?.magazine ?? null);

  // 2. Acces digital
  const [hasAccess, setHasAccess] = useState(false);
  const [isModalOpen, setIsModalOpen] = useState(false);

  // 3. Dacă userul dă refresh → facem fetch după ID
  useEffect(() => {
    if (!magazine) {
      fetch(`http://localhost:8080/api/magazines/${id}`)
        .then((res) => res.json())
        .then((data) => setMagazine(data))
        .catch(() => showToast("Eroare la încărcarea revistei", "error"));
    }
  }, [id, magazine, showToast]);

  // 4. Verificare acces digital
  useEffect(() => {
    if (!magazine || !user) return;

    fetch(`http://localhost:8080/api/buy/${magazine.id}/read`, {
      headers: { Authorization: `Bearer ${user.token}` },
    })
      .then((res) => setHasAccess(res.status === 200))
      .catch(() => showToast("Eroare la verificarea accesului", "error"));
  }, [magazine, user, showToast]);

  const handleOpen = () => {
    window.location.href = `/read/${magazine.id}`;
  };

  if (!magazine) return <div className="p-10">Loading...</div>;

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
        handleOpen={handleOpen}
      />

      <Footer />
    </div>
  );
}
