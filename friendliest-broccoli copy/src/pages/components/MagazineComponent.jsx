import BuyModal from "./BuyModal";

export default function MagazineComponent({
  magazine,
  user,
  hasAccess,
  setIsModalOpen,
  isModalOpen,
  showToast,
  setHasAccess
}) {
  return (
    <section className="px-6 pt-16 pb-24">
      <div className="w-full flex flex-col items-center">

        {/* Image + description */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4 items-center justify-items-center mx-auto">

          {/* Cover */}
          <div className="md:col-start-2 flex justify-center">
            <img
              src={magazine.cover}
              alt={magazine.title}
              className="w-[520px] h-[720px] rounded-xl object-cover"
            />
          </div>

          {/* Description */}
          <div className="md:col-start-3 justify-self-start flex flex-col justify-center text-[#1f2b3d] max-w-[360px]">
            <h2 className="text-[32px] leading-[1.1] font-black mb-4">
              {magazine.title}
            </h2>

            <p className="text-[15px] leading-[1.5] text-[#7d7d7d] mb-4">
              {magazine.description}
            </p>

            <p className="text-[22px] font-semibold text-black mb-4">
              {magazine.price} RON
            </p>

            <p className="text-[14px] leading-[1.5] text-[#7d7d7d]">
              Body text for describing what this product is and why this product is simply a must-buy.
            </p>
          </div>
        </div>

        {/* Buttons */}
        <div className="flex flex-col sm:flex-row gap-4 mt-4 justify-center w-full max-w-[340px] ">

          {/* BUY*/}
            <button
              onClick={() => {
                if (!user) {
                  const next = encodeURIComponent(window.location.pathname);
                  window.location.href = `/login?next=${next}`;
                } else {
                  setIsModalOpen(true);
                }
              }}
              className="bg-green-400 text-white font-black text-2xl text-center tracking-wide px-10 py-4 rounded-[10px] transition-all duration-300 ease-out hover:scale-105 hover:shadow-[0_0_8px_rgba(34,197,94,0.8)] active:scale-95"
              style={{ minWidth: 260, fontFamily: "Karla, sans-serif" }}
            >
              add to cart
            </button>

        </div>

        {/* Modal */}
        {isModalOpen && (
          <BuyModal
            magazine={magazine}
            user={user}
            showToast={showToast}
            onPurchase={() => setHasAccess(true)}
            onClose={() => setIsModalOpen(false)}
            hasAccess={hasAccess}
          />
        )}
      </div>
    </section>
  );
}
