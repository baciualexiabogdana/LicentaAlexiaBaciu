import { useEffect, useState, useContext } from "react";
import { useParams } from "react-router-dom";
import { AuthContext } from "../context/AuthContext";
import { ToastContext } from "../context/ToastContext";
import Navbar from "./components/NavBar";
import Footer from "./components/Footer";
import background from "../resources/home_background.png";

export default function ReadMagazine() {
  const { id } = useParams();
  const { user } = useContext(AuthContext);
  const { showToast } = useContext(ToastContext);

  const [numPages, setNumPages] = useState(null);

  useEffect(() => {
    document.title = "The Door - Reading";

    fetch(`http://localhost:8080/api/read/${id}/pages`, {
      headers: {
        Authorization: `Bearer ${user.token}`,
      },
    })
      .then(async (res) => {
        if (!res.ok) {
          const text = await res.text();
          throw new Error(text || "Eroare server");
        }
        return res.json();
      })
      .then(setNumPages)
      .catch((err) => showToast(err.message, "error"));

    // block print, save, inspect, screenshot
    const blockKeys = (e) => {
      const key = e.key.toLowerCase();

      if (e.metaKey && key === "p") {
        e.preventDefault();
        showToast("Print este dezactivat.", "error");
      }

      if (e.metaKey && key === "s") {
        e.preventDefault();
        showToast("Salvarea este dezactivată.", "error");
      }

      if (e.metaKey && e.shiftKey && key === "i") {
        e.preventDefault();
        showToast("Inspect este dezactivat.", "error");
      }

      if (e.key === "PrintScreen") {
        e.preventDefault();
        navigator.clipboard.writeText("");
        showToast("Screenshot blocat.", "error");
      }
    };

    window.addEventListener("keydown", blockKeys);
    window.addEventListener("contextmenu", (e) => e.preventDefault());
    document.body.style.userSelect = "none";

    return () => {
      window.removeEventListener("keydown", blockKeys);
      window.removeEventListener("contextmenu", (e) => e.preventDefault());
      document.body.style.userSelect = "auto";
    };
  }, [id, user, showToast]);

  if (!numPages) return <div className="p-10 text-black">Loading...</div>;

  return (
    <div className="w-full min-h-screen font-karla">
      <Navbar />

      <div className="fixed inset-0 -z-10">
        <img
          src={background}
          alt="background"
          className="w-full h-full object-cover"
        />
        <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>
      </div>

      <div className="pt-32 overflow-y-scroll h-screen p-4">
        {Array.from({ length: numPages }, (_, i) => (
          <img
            key={i}
            src={`http://localhost:8080/api/read/${id}/page/${i + 1}`}
            alt={`Pagina ${i + 1}`}
            className="mx-auto my-4 shadow-lg pointer-events-none select-none"
            draggable="false"
          />
        ))}
      </div>

      <Footer />
    </div>
  );
}
