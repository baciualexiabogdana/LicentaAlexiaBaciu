import { FaTiktok, FaLinkedin, FaInstagram, FaEnvelope } from "react-icons/fa";

export default function Footer() {
  return (
    <footer className="bg-white py-10 mt-20 text-black">
      <div className="max-w-8xl mx-auto px-10 border-t-2 border-grey-200 pt-6 flex flex-col md:flex-row justify-between">
        <div className="mb-6 md:mb-0">
          <p className="text-2xl font-karla">www.thedoor.ro</p>
          <div className="flex flex-row gap-5 mt-16 text-2xl">
            <a
              href="https://www.tiktok.com/@baciulex"
              target="_blank"
              rel="noreferrer"
              className="hover:text-red-500 transition"
            >
              <FaTiktok />
            </a>

            <a
              href="https://www.linkedin.com/in/alexia-bogdana-baciu-3a0b08266/"
              target="_blank"
              rel="noreferrer"
              className="hover:text-blue-700 transition"
            >
              <FaLinkedin />
            </a>

            <a
              href="https://www.instagram.com/baciulex/?hl=en"
              target="_blank"
              rel="noreferrer"
              className="hover:text-purple-500 transition"
            >
              <FaInstagram />
            </a>

            <a
              href="https://mail.google.com/mail/?view=cm&fs=1&to=baciualexiabogdana@yahoo.com"
              className="hover:text-blue-300 transition"
              target="_blank"
              rel="noreferrer"
            >
              <FaEnvelope />
            </a>
          </div>
        </div>

        <div>
          <p className="font-play mb-2 text-xl">SOCIALS</p>
          <ul className="space-y-1 font-semibold">
            <li>
              <a
                href="https://www.tiktok.com/@baciulex"
                className="hover:underline font-karla"
                target="_blank"
                rel="noreferrer"
              >
                TikTok
              </a>
            </li>
            <li>
              <a
                href="https://www.linkedin.com/in/alexia-bogdana-baciu-3a0b08266/"
                className="hover:underline font-karla"
                target="_blank"
                rel="noreferrer"
              >
                LinkedIn
              </a>
            </li>
            <li>
              <a
                href="https://www.instagram.com/baciulex/?hl=en"
                className="hover:underline font-karla"
                target="_blank"
                rel="noreferrer"
              >
                Instagram
              </a>
            </li>
          </ul>
        </div>
      </div>
    </footer>
  );
}
