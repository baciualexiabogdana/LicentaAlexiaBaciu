import Footer from "./components/Footer";
import Navbar from "./components/NavBar";
import StoreSection from "./components/StoreSection";
import background from "../resources/home_background.png";
import { useEffect } from "react";


export default function Shop(){
     useEffect(() => {
        document.title = "The Door - Shop";
      }, []);
    return (
        <div className="w-full min-h-screen bg-white font-karla">
            <div
                className="relative w-full h-32 bg-cover bg-[center_top_12%]"
                style={{ backgroundImage: `url(${background})` }}
            >
            <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>
                <Navbar />
            </div>
            <StoreSection/>
            <Footer/>
        </div>
    )
}