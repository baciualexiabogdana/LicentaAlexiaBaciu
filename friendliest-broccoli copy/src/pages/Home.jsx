import home from "../resources/home_background.png";
import { useEffect, useContext } from "react";
import Navbar from "./components/NavBar";
import { ToastContext } from "../context/ToastContext";
import magazineCover from "../resources/magazine.png";
import Footer from "./components/Footer";
import prettyLineBot from "../resources/prettyLineBot.png";
import StoreSection from "./components/StoreSection";

export default function Home() {
  const { showToast } = useContext(ToastContext);

  useEffect(() => {
    document.title = "The Door";
    const params = new URLSearchParams(window.location.search);
    if (params.get("loginSuccess") === "true") {
      showToast("Logged in successfully!", "success");

      window.history.replaceState({}, "", "/");
    }
  }, []);

  return (
    <>
      <div className="w-full ">
        <Navbar />
        {/* -----------------HOME------------------ */}
        <section className="relative w-full h-screen overflow-hidden">
          <img
            src={home}
            alt="background home page"
            className="absolute inset-0 w-full h-full object-cover"
          />
          <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>

          <div className="relative z-10 flex flex-col items-center justify-center h-full text-white text-center px-6">
            <h1 className="font-play text-[350px] leading-[0.9] tracking-[-0.04em] font-black">
              the <br /> DOOR
            </h1>
            <p className="text-2xl mt-4 font-karla">
              Bun venit pe site-ul meu, have fun shopping with student money
            </p>
          </div>
        </section>
      </div>
      <section className="pt-10">
        <img
          src={prettyLineBot}
          alt="pretty line decoration"
          className="w-65 h-24 flex justify-center mx-auto mb-10s"
        />
      </section>

      {/* -----------------ABOUT------------------ */}
      <section className="pt-8 bg-white">
        <div className="max-w-6xl mx-auto">
          <h2 className="text-3xl md:text-5xl font-black text-center mb-6">
            wanna know something about me?
          </h2>

          <div className="grid grid-cols-1 md:grid-cols-[1fr_2fr_1fr] gap-10 items-center">
            <p className="text-m leading-6 text-gray-700 text-justify font-karla">
              Sunt genul de persoană care nu caută să fie înțeleasă din prima,
              dar care lasă urme în lucruri mici. Îmi place să observ detalii pe
              care alții le ignoră și să construiesc din ele lumi care spun
              ceva, fără să explice prea mult. Nu mă grăbesc, pentru că știu că
              lucrurile care contează nu se întâmplă niciodată pe repede
              înainte.
              <br />
              <br />
              Mă regăsesc între contraste – între liniște și agitație, între
              fragilitate și forță, între copilărie și ceea ce devin. Îmi place
              să transform emoții în forme vizibile, fie că e vorba de imagini,
              texte sau idei care capătă sens abia când le privești de mai multe
              ori.
            </p>

            <div className="flex justify-center">
              <img
                src={magazineCover}
                alt="Magazine cover"
                className="w-[700px] md:w-[1000px] "
              />
            </div>

            <p className="text-m leading-6 text-gray-700 text-justify font-karla">
              Nu cred în perfecțiune, dar cred în autentic. În lucrurile care nu
              sunt perfecte, dar sunt reale. În momentele care nu sunt
              spectaculoase, dar rămân. Încerc să nu mă iau prea în serios,
              pentru că uneori tocmai acolo apare sinceritatea.
              <br />
              <br />
              Pentru mine, totul e despre cum se simte, nu doar despre cum
              arată. Despre atmosferă, despre poveste, despre acel ceva care nu
              poate fi explicat complet, dar se simte imediat. Asta încerc să
              construiesc și aici: un spațiu în care lucrurile simple capătă
              greutate. Nu știu exact unde mă duc, dar știu sigur că nu vreau să
              fie ceva obișnuit.
            </p>
          </div>
        </div>
      </section>

      {/* -----------------STORE------------------ */}
      <StoreSection/>

      <Footer />
    </>
  );
}
