export default function MagazineHomeView({
  img,
  title,
  price,
  onBuy,
  user,
  onViewDetails
}) {
  return (
    <article className="bg-white rounded-[8px] shadow-none overflow-hidden flex flex-col h-full">
      <img
        src={img}
        alt={title ? `${title} cover` : "Magazine cover"}
        className="w-full max-h-[600px] object-cover rounded-b-[8px]"
      />
      <div className="p-4 flex flex-col gap-3 flex-1 bg-white">
        <div className="p-4 flex flex-row justify-between items-center bg-white w-full">
              <h3 className="text-xl font-bold text-gray-900">
                  {title ?? "Untitled magazine"}
                </h3>
                <h3
                  className="text-xl font-bold text-gray-900"
                >
                  {price + "RON" ?? "No price available."}
                </h3>
        </div>
       
        <div className="flex flex-row justify-between items-center mt-2">
          <button
            onClick={() => {
                if (!user) {
                  const next = encodeURIComponent(window.location.pathname);
                  window.location.href = `/login?next=${next}`;
                } else {
                  onBuy()
                }
              }}
            className="bg-green-400 text-white font-black text-xl text-center tracking-wide px-10 py-4 rounded-[10px] transition-all duration-300 ease-out hover:scale-105 hover:shadow-[0_0_8px_rgba(34,197,94,0.8)] active:scale-95"
            style={{ fontFamily: "Karla, sans-serif" }}
          >
            add to cart
          </button>


           {/*to modify this on Click to add view details*/}
         <button
            onClick={onViewDetails} 
            className="bg-indigo-500 text-white font-black text-xl text-center tracking-wide px-10 py-4 rounded-[10px] transition-all duration-300 ease-out hover:scale-105 hover:shadow-[0_0_14px_rgba(120,120,126,0.5)] active:scale-95"
            style={{ fontFamily: "Karla, sans-serif" }}
          >
           view details
          </button>
        </div>
      </div>
    </article>
  );
}
