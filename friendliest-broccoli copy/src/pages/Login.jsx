import { useEffect, useState, useContext } from "react";
import background from "../resources/home_background.png";
import { AuthContext } from "../context/AuthContext";
import { ToastContext } from "../context/ToastContext";

export default function Login() {
  useEffect(() => {
    document.title = "The Door - Login";
  }, []);
  const { login } = useContext(AuthContext);
  const [isLogin, setIsLogin] = useState(true);
  const { showToast } = useContext(ToastContext);

  const [formData, setFormData] = useState({
    username: "",
    email: "",
    password: "",
  });

  const handleSubmit = async (e) => {
    e.preventDefault();

    const url = isLogin
      ? "http://localhost:8080/api/auth/login"
      : "http://localhost:8080/api/auth/register";

    const payload = isLogin
      ? {
          email: formData.email,
          password: formData.password,
        }
      : {
          username: formData.username,
          email: formData.email,
          password: formData.password,
        };

    try {
      const response = await fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      if (!response.ok) {
        const text = await response.text();
        throw new Error(text || "Invalid credentials");
      }

      const data = await response.json();
      login(data);

      const params = new URLSearchParams(window.location.search);
      const nextPath = params.get("next") || "/";
      window.location.href = nextPath;
    } catch (error) {
      showToast(error.message, "error");
    }
  };

  return (
    <div className="w-full h-screen flex font-karla">
      <div className="w-1/3 h-full bg-white/90 backdrop-blur-md flex items-center justify-center p-12">
        <div className="w-full max-w-md">
          <h2 className="text-5xl font-bold mb-10">
            {isLogin ? "Log In" : "Sign Up"}
          </h2>
          <form className="space-y-6" onSubmit={handleSubmit}>
            {!isLogin && (
              <div>
                <label className="block mb-1 text-gray-700 font-bold">
                  Username
                </label>
                <input
                  type="text"
                  placeholder="ex: funky_monkey"
                  className="w-full border border-gray-300 rounded-lg px-4 py-2"
                  value={formData.username}
                  onChange={(e) =>
                    setFormData({ ...formData, username: e.target.value })
                  }
                />
              </div>
            )}

            <div>
              <label className="block mb-1 text-gray-700 font-karla font-bold">
                Email
              </label>
              <input
                type="email"
                placeholder="ex: funky_monkey@domain.com"
                className="w-full border border-gray-300 rounded-lg px-4 py-2 font-karla"
                value={formData.email}
                onChange={(e) =>
                  setFormData({ ...formData, email: e.target.value })
                }
              />
            </div>

            <div>
              <label className="block mb-1 text-gray-700 font-karla font-bold">
                Password
              </label>
              <input
                type="password"
                placeholder="IAmAFunkyMonkey123!"
                className="w-full border border-gray-300 rounded-lg px-4 py-2 font-karla"
                value={formData.password}
                onChange={(e) =>
                  setFormData({ ...formData, password: e.target.value })
                }
              />
            </div>

            <button
              type="submit"
              className="w-full bg-black text-white py-3 rounded-xl font-semibold hover:bg-gray-800 transition font-karla"
            >
              {isLogin ? "Log In" : "Sign Up"}
            </button>
          </form>

          <p className="mt-6 text-center text-gray-700 font-karla">
            {isLogin ? "Nu ai cont?" : "Ai deja cont?"}{" "}
            <button
              className="text-red-400 font-semibold hover:underline"
              onClick={() => setIsLogin(!isLogin)}
            >
              {isLogin ? "Creează unul" : "Log-In"}
            </button>
          </p>
        </div>
      </div>
      <div className="w-2/3 h-full relative">
        <img
          src={background}
          alt="background home page"
          className="absolute inset-0 w-full h-full object-cover"
        />
        <div className="absolute inset-0 opacity-55 bg-zinc-500"></div>

        <a
          href="/"
          className="
        absolute inset-0 flex items-center justify-center 
        text-white text-7xl font-play tracking-wide
        transition-all duration-300
        "
        >
          The DOOR
        </a>
      </div>
    </div>
  );
}
