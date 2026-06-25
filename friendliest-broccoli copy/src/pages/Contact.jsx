import { useRef, useState, useEffect } from "react";
import Footer from "./components/Footer";
import Navbar from "./components/NavBar";
import background from "../resources/home_background.png";
import prettyLine from "../resources/prettyLine.png";
import prettyLineBot from "../resources/prettyLineBot.png";

export default function Contact() {
  useEffect(() => {
    document.title = "The Door - Contact";
  }, []);

  const formRef = useRef(null);

  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    email: "",
    message: "",
  });

  const [status, setStatus] = useState(null);

  function hideStatus() {
    setTimeout(() => {
      setStatus(null);
    }, 3000);
  }

  function clickSendForm(e) {
    e.preventDefault();
    if (
      !formData.firstName ||
      !formData.lastName ||
      !formData.email ||
      !formData.message
    ) {
      setStatus({
        type: "error",
        message: "Te rog completează toate câmpurile.",
      });
      hideStatus();
      return;
    }

    if (!/\S+@\S+\.\S+/.test(formData.email)) {
      setStatus({ type: "error", message: "Adresa de email invalida!" });
      hideStatus();
      return;
    }

    formRef.current.submit();

    setFormData({ firstName: "", lastName: "", email: "", message: "" });
    setStatus({ type: "success", message: "Mesaj trimis cu succes!" });
    hideStatus();
  }

  return (
    <div className="w-full min-h-screen bg-white font-karla">
      <div
        className="relative w-full h-32 bg-cover bg-[center_top_12%]"
        style={{ backgroundImage: `url(${background})` }}
      >
        <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>
        <Navbar />
        {/* -----------------FORMULAR------------------ */}
      </div>
      <section className="py-16">
        <div className="max-w-3xl w-full mx-auto px-6">
          <img
            src={prettyLine}
            alt="pretty line decoration"
            className="w-65 h-24 flex justify-center mx-auto mb-16"
          />
          <form
            ref={formRef}
            action="https://formsubmit.co/baciualexiabogdana@yahoo.com"
            method="POST"
            onSubmit={clickSendForm}
            className="grid grid-cols-1 md:grid-cols-2 gap-6"
          >
            <input type="hidden" name="_captcha" value="false" />
            <div className="flex flex-col">
              <label className="text-gray-700 mb-1">First name</label>
              <input
                type="text"
                name="firstName"
                className="border border-gray-300 rounded-lg px-4 py-2"
                placeholder="Jane"
                value={formData.firstName}
                onChange={(e) =>
                  setFormData({ ...formData, firstName: e.target.value })
                }
              />
            </div>

            <div className="flex flex-col">
              <label className="text-gray-700 mb-1">Last name</label>
              <input
                type="text"
                name="lastName"
                className="border border-gray-300 rounded-lg px-4 py-2"
                placeholder="Doe"
                value={formData.lastName}
                onChange={(e) =>
                  setFormData({ ...formData, lastName: e.target.value })
                }
              />
            </div>

            <div className="flex flex-col md:col-span-2">
              <label className="text-gray-700 mb-1">Email address</label>
              <input
                type="email"
                name="email"
                className="border border-gray-300 rounded-lg px-4 py-2"
                placeholder="email@emailexampledomain.net"
                required
                value={formData.email}
                onChange={(e) =>
                  setFormData({ ...formData, email: e.target.value })
                }
              />
            </div>

            <div className="flex flex-col md:col-span-2">
              <label className="text-gray-700 mb-1">Your message</label>
              <textarea
                className="border border-gray-300 rounded-lg px-4 py-2 h-32"
                placeholder="Enter your question or message"
                value={formData.message}
                name="message"
                required
                onChange={(e) =>
                  setFormData({ ...formData, message: e.target.value })
                }
              ></textarea>
            </div>

            <div className="flex justify-start md:col-span-2">
              <button
                type="submit"
                className="flex-1 min-w-0 bg-indigo-500 text-white
                 font-black text-2xl tracking-wide px-6 py-3 rounded-[8px] 
                 transition-all duration-300 ease-out hover:scale-105 
                 active:scale-95 hover:shadow-[0_0_14px_rgba(120,120,126,0.5)]"
              >
                Submit
              </button>
            </div>
            {status && (
              <div
                className={`fixed top-6 right-6 px-6 py-3 rounded-xl shadow-lg text-white 
                            ${status.type === "error" ? "bg-red-500" : "bg-green-500"}`}
              >
                {status.message}
              </div>
            )}
          </form>
        </div>
      </section>
      <section className="pt-10 ">
        <img
          src={prettyLineBot}
          alt="pretty line decoration"
          className="w-65 h-24 flex justify-center mx-auto mb-10s"
        />
      </section>

      <Footer />
    </div>
  );
}
