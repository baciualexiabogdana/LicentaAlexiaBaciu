/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./src/**/*.{js,jsx,ts,tsx}"],
  theme: {
    extend: {
      fontFamily: {
        hand: ["Just another hand", "cursive"],
        libre: ["Libre Franklin", "sans-serif"],
        karla: ["Karla", "sans-serif"],
        hiragino: ['"Hiragino Kaku Gothic StdN"', "sans-serif"],
        play: ['"Playfair Display"', "serif"],
      },
    },
  },
  plugins: [],
};
