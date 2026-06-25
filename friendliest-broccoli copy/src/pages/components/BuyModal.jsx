import { useCart } from "../../context/CartContext";

export default function BuyModal({
  magazine,
  user,
  showToast,
  onClose,
  onPurchase,
  hasAccess
}) {
  const { addItem } = useCart();

  // DIGITAL ONLY
  const handleBuyDigital = () => {
    addItem({
      id: magazine.id,
      magazineId: magazine.id,
      title: magazine.title,
      cover: magazine.cover,
      price: magazine.price,
      type: "digital"
    });

    showToast("Added digital version to cart!", "success");
    onClose();
  };

  // PHYSICAL (+5$)
  const handleBuyPhysical = () => {
  
    // physical (+5$)
    addItem({
      id: magazine.id + "-physical",
      magazineId: magazine.id,
      title: magazine.title + " (Physical)",
      cover: magazine.cover,
      price: magazine.price + 5,
      type: "physical"
    });

    showToast("Added physical version to cart!", "success");
    onClose();
  };

  // DIGITAL + PHYSICAL (+5$)
  const handleBuyPhysicalAndDigital = () => {
    // digital
    addItem({
      id: magazine.id,
      magazineId: magazine.id,
      title: magazine.title,
      cover: magazine.cover,
      price: magazine.price,
      type: "digital"
    });

    // physical (+5$)
    addItem({
      id: magazine.id + "-physical",
      magazineId: magazine.id,
      title: magazine.title + " (Physical)",
      cover: magazine.cover,
      price: magazine.price + 5,
      type: "physical"
    });

    showToast("Added digital + physical version to cart!", "success");
    onClose();
  };

  return (
    <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div className="bg-white rounded-lg p-6 w-full max-w-md">
        <h2 className="text-2xl font-bold mb-4">Confirm Purchase</h2>
        {hasAccess ? (
          <p className="mb-6">
            You already have this magazine to read online.  
            <br/>
            Do you want a physical version of the magazine for 5 RON?
          </p>
        ) : (
          <p className="mb-6">
            Do you also want a physical version for extra 5 RON?
          </p>
        )}

        <div className="flex justify-end gap-4">

          {/* Dacă userul ARE acces → doar fizic + cancel */}
          {hasAccess ? (
            <>
              <button
                className="px-4 py-2 bg-green-500 text-white rounded hover:bg-green-600 transition"
                onClick={handleBuyPhysical}
              >
                Yes, please
              </button>

              <button
                className="px-4 py-2 bg-red-500 text-white rounded hover:bg-red-600 transition"
                onClick={onClose}
              >
                Cancel
              </button>
            </>
          ) : (
            <>
              {/* Dacă userul NU are acces → fizic + digital + cancel */}
              <button
                className="px-4 py-2 bg-green-500 text-white rounded hover:bg-green-600 transition"
                onClick={handleBuyPhysicalAndDigital}
              >
                Yes, please
              </button>

              <button
                className="px-4 py-2 bg-[#8AD767] text-white rounded hover:bg-[#7AC657] transition"
                onClick={handleBuyDigital}
              >
                Keep only online
              </button>

              <button
                className="px-4 py-2 bg-red-500 text-white rounded hover:bg-red-600 transition"
                onClick={onClose}
              >
                Cancel
              </button>
            </>
          )}

        </div>
      </div>
    </div>
  );
}
