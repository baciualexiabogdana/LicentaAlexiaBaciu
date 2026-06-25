import { FaShoppingBasket, FaSignOutAlt, FaUserCircle } from "react-icons/fa";
import { useContext, useState, useRef } from "react";
import { AuthContext } from "../../context/AuthContext";
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faBagShopping } from "@fortawesome/free-solid-svg-icons";
import { useCart } from "../../context/CartContext";

export default function Navbar() {
  const { user, logout } = useContext(AuthContext);
  const { clearCart } = useCart();

  const isLoggedIn = !!user;

  const [open, setOpen] = useState(false);
  const timeoutRef = useRef(null);

  const [openLogin, setOpenLogin] = useState(false);
  const timeoutLoginRef = useRef(null);

  const handleEnter = () => {
    clearTimeout(timeoutRef.current);
    setOpen(true);
  };

  function handleLogout() {
  clearCart();
  logout();
}


  const handleLeave = () => {
    timeoutRef.current = setTimeout(() => {
      setOpen(false);
    }, 400);
  };

  const handleLoginEnter = () => {
    clearTimeout(timeoutLoginRef.current);
    setOpenLogin(true);
  };

  const handleLoginLeave = () => {
    timeoutLoginRef.current = setTimeout(() => {
      setOpenLogin(false);
    }, 400);
  };

  return (
    <nav className="absolute top-4 left-0 w-full z-20 px-6 md:px-10 py-6 flex items-center text-white">
      <div
        className="relative text-center text-lg"
        onMouseEnter={handleEnter}
        onMouseLeave={handleLeave}
      >
        <div className="group inline-block cursor-pointer">
          <a href="/">
            <FontAwesomeIcon
              icon={faBagShopping}
              className="text-3xl text-white transition-all duration-300 ease-out
                group-hover:text-green-400
                group-hover:scale-125
                group-hover:drop-shadow-[0_0_8px_rgba(34,197,94,0.8)]"
            />
          </a>
        </div>
        <div
          className={`
            absolute top-0 left-full ml-4
            flex flex-row gap-5
            whitespace-nowrap
            font-karla text-lg
            transition-all duration-300 ease-out
            ${
              open
                ? "opacity-100 translate-x-0 pointer-events-auto"
                : "opacity-0 -translate-x-2 pointer-events-none"
            }
            `}
        >
          <a
            href="/buy-latest"
            className="relative inline-block duration-300 hover:text-yellow-300 before:content-[''] before:absolute before:left-1/2 before:-translate-x-1/2 before:-bottom-1 before:h-[2px] before:w-0 before:bg-yellow-300 before:transition-all before:duration-300 hover:before:w-full"
          >
            buy the latest
          </a>

          <a
            href="/shop"
            className="relative inline-block duration-300 hover:text-yellow-300 before:content-[''] before:absolute before:left-1/2 before:-translate-x-1/2 before:-bottom-1 before:h-[2px] before:w-0 before:bg-yellow-300 before:transition-all before:duration-300 hover:before:w-full"
          >
            shop
          </a>

          {isLoggedIn && (
            <a
              href="/subscriptions"
              className="relative inline-block duration-300 hover:text-yellow-300 before:content-[''] before:absolute before:left-1/2 before:-translate-x-1/2 before:-bottom-1 before:h-[2px] before:w-0 before:bg-yellow-300 before:transition-all before:duration-300 hover:before:w-full"
            >
              subscriptions
            </a>
          )}

          <a
            href="/contact"
            className="relative inline-block duration-300 hover:text-yellow-300 before:content-[''] before:absolute before:left-1/2 before:-translate-x-1/2 before:-bottom-1 before:h-[2px] before:w-0 before:bg-yellow-300 before:transition-all before:duration-300 hover:before:w-full"
          >
            contact
          </a>
        </div>
      </div>
      <div className="ml-auto hidden md:flex items-center gap-6">
        {isLoggedIn ? (
          <>
          <div className="relative group">
              <a href="/cart">
                <FaShoppingBasket
                  className="text-3xl text-white transition-all duration-300 ease-out
                    group-hover:scale-125
                    group-hover:text-fuchsia-400
                    group-hover:drop-shadow-[0_0_6px_rgba(232,121,249,0.7)]"
                />
              </a>

              <span className="font-karla absolute left-1/2 -translate-x-1/2 top-10 bg-slate-300 text-black text-sm px-3 py-1 rounded-md opacity-0 group-hover:opacity-100 transition pointer-events-none">
                cart
              </span>
            </div>
            <div className="relative group">
              <a href="/profile">
                <FaUserCircle
                  className="text-3xl text-white transition-all duration-300 ease-out
                    group-hover:scale-125
                    group-hover:text-indigo-400
                    group-hover:drop-shadow-[0_0_6px_rgba(129,140,248,0.7)]"
                />
              </a>

              <span className="font-karla absolute left-1/2 -translate-x-1/2 top-10 bg-slate-300 text-black text-sm px-3 py-1 rounded-md opacity-0 group-hover:opacity-100 transition pointer-events-none">
                {user.username}'s library
              </span>
            </div>

            <div className="relative group">
              <button type="button" onClick={handleLogout}>
                <FaSignOutAlt
                  className="text-3xl text-white transition-all duration-300 ease-out
                    group-hover:text-red-500
                    group-hover:scale-125
                    group-hover:drop-shadow-[0_0_6px_rgba(248,113,113,0.7)]"
                />
              </button>

              <span
                className="font-karla absolute 
              left-1/2 -translate-x-1/2 top-10 bg-slate-300 
              text-black text-sm px-3 py-1 rounded-md opacity-0 
              group-hover:opacity-100 transition pointer-events-none"
              >
                Logout
              </span>
            </div>
          </>
        ) : (
          <div
            className="relative"
            onMouseEnter={handleLoginEnter}
            onMouseLeave={handleLoginLeave}
          >
            <div className="group inline-block cursor-pointer">
              <a href={`/login?next=${encodeURIComponent(window.location.pathname)}`}>
                <FaUserCircle
                  className="text-3xl text-white transition-all duration-300 ease-out
                    group-hover:scale-125
                    group-hover:text-indigo-400
                    group-hover:drop-shadow-[0_0_6px_rgba(129,140,248,0.7)]"
                />
              </a>
            </div>

            <div
              className={`
                absolute top-0 right-full mr-4
                flex flex-row gap-5 whitespace-nowrap
                font-karla text-lg
                transition-all duration-300 ease-out
                ${
                  openLogin
                    ? "opacity-100 translate-x-0 pointer-events-auto"
                    : "opacity-0 translate-x-2 pointer-events-none"
                }
              `}
            >
              <a
                href={`/login?next=${encodeURIComponent(window.location.pathname)}`}
                className="relative inline-block duration-300 hover:text-yellow-300
                  before:content-[''] before:absolute before:left-1/2 before:-translate-x-1/2
                  before:-bottom-1 before:h-[2px] before:w-0 before:bg-yellow-300
                  before:transition-all before:duration-300 hover:before:w-full"
              >
                login
              </a>
            </div>
          </div>
        )}
      </div>
    </nav>
  );
}
