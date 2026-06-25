import { useState } from "react";

function Field({
  label,
  id,
  type = "text",
  placeholder,
  value,
  onChange,
  required,
}) {
  return (
    <div className="flex flex-col gap-2">
      <label
        htmlFor={id}
        className="text-xs font-semibold tracking-[0.18em] uppercase text-gray-500 font-karla"
      >
        {label}
      </label>

      <input
        id={id}
        type={type}
        placeholder={placeholder}
        value={value}
        onChange={(e) => onChange(e.target.value)}
        required={required}
        className="w-full rounded-xl border border-gray-200 bg-white px-4 py-3 text-sm text-gray-800 placeholder-gray-400 outline-none transition-all duration-200 focus:border-rose-400 focus:ring-2 focus:ring-rose-200 font-karla"
      />
    </div>
  );
}

export function CheckoutModal({ isOpen, onClose, onPay, cartItems = [] }) {
  const [form, setForm] = useState({
    name: "",
    email: "",
    phone: "",
    address: "",
    city: "",
    postal: "",
    country: "",
  });

  const [loading, setLoading] = useState(false);

  const set = (key) => (val) => {
    setForm((prev) => ({ ...prev, [key]: val }));
  };

  const displayItems = cartItems;

  const physicalCount = cartItems.filter(
    (item) => item.type?.toLowerCase() === "physical",
  ).length;

  const total = displayItems.reduce((sum, item) => {
    const price = Number(item.price) || 0;
    const qty = Number(item.qty) || 1;
    return sum + price * qty;
  }, 0);

  async function handleSubmit(e) {
    e.preventDefault();
    setLoading(true);

    try {
      await onPay?.({
        shipping: form,
        items: cartItems,
      });
    } finally {
      setLoading(false);
    }
  }

  if (!isOpen) return null;

  return (
    <div
      className="fixed inset-0 z-50 flex items-center justify-center bg-black/45 p-4 font-karla"
      onClick={(e) => e.target === e.currentTarget && onClose()}
    >
      <div className="relative w-full max-w-2xl max-h-[92vh] overflow-y-auto rounded-3xl bg-white shadow-2xl">
        <div className="sticky top-0 z-10 flex items-start justify-between border-b border-gray-100 bg-white px-8 py-6 rounded-t-3xl">
          <div>
            <h2 className="text-3xl font-bold text-gray-900 font-karla">
              Shipping details
            </h2>
            <p className="mt-1 text-sm text-gray-500 font-karla">
              {physicalCount} physical item
              {physicalCount !== 1 ? "s" : ""} in your order
            </p>
          </div>

          <button
            type="button"
            onClick={onClose}
            className="flex h-10 w-10 items-center justify-center rounded-full bg-rose-50 text-rose-500 transition hover:bg-rose-100 hover:text-rose-600"
          >
            ✕
          </button>
        </div>

        <div className="px-8 py-7">
          <div className="mb-8 rounded-2xl border border-rose-100 bg-rose-50/50 overflow-hidden">
            <div className="border-b border-rose-100 bg-white px-5 py-4">
              <p className="text-sm font-bold text-gray-800 font-karla">
                Order summary
              </p>
            </div>

            {displayItems.length === 0 ? (
              <div className="px-5 py-4 text-sm text-gray-500 font-karla">
                Your cart is empty.
              </div>
            ) : (
              <>
                {displayItems.map((item) => {
                  const price = Number(item.price) || 0;
                  const qty = Number(item.qty) || 1;
                  const type = item.type?.toLowerCase();

                  return (
                    <div
                      key={item.id}
                      className="flex items-center justify-between border-b border-rose-100 px-5 py-4 last:border-b-0"
                    >
                      <div className="flex items-center gap-3">
                        <span
                          className={`rounded-full px-3 py-1 text-xs font-bold uppercase tracking-wider font-karla ${
                            type === "physical"
                              ? "bg-rose-100 text-rose-600"
                              : "bg-gray-100 text-gray-600"
                          }`}
                        >
                          {type === "physical" ? "Print" : "Digital"}
                        </span>

                        <div>
                          <p className="text-sm font-semibold text-gray-800 font-karla">
                            {item.title || item.name || "Untitled magazine"}
                          </p>
                          {qty > 1 && (
                            <p className="text-xs text-gray-500 font-karla">
                              Quantity: {qty}
                            </p>
                          )}
                        </div>
                      </div>

                      <span className="text-sm font-bold text-gray-900 font-karla">
                        {(price * qty).toFixed(2)} RON
                      </span>
                    </div>
                  );
                })}

                <div className="flex items-center justify-between bg-white px-5 py-4">
                  <span className="text-sm font-semibold uppercase tracking-wider text-gray-500 font-karla">
                    Total
                  </span>
                  <span className="text-xl font-bold text-rose-600 font-karla">
                    {total.toFixed(2)} RON
                  </span>
                </div>
              </>
            )}
          </div>

          <form onSubmit={handleSubmit} className="space-y-5">
            <Field
              label="Full name"
              id="name"
              placeholder="Doina Popescu"
              value={form.name}
              onChange={set("name")}
              required
            />

            <Field
              label="Email"
              id="email"
              type="email"
              placeholder="doina.popescu@example.com"
              value={form.email}
              onChange={set("email")}
              required
            />

            <Field
              label="Phone number"
              id="phone"
              type="tel"
              placeholder="+40 712 345 678"
              value={form.phone}
              onChange={set("phone")}
              required
            />

            <Field
              label="Street address"
              id="address"
              placeholder="Strada Exemplu 123"
              value={form.address}
              onChange={set("address")}
              required
            />

            <div className="grid grid-cols-1 gap-5 md:grid-cols-2">
              <Field
                label="City"
                id="city"
                placeholder="Bucuresti"
                value={form.city}
                onChange={set("city")}
                required
              />

              <Field
                label="Postal code"
                id="postal"
                placeholder="10001"
                value={form.postal}
                onChange={set("postal")}
                required
              />
            </div>

            <Field
              label="Country"
              id="country"
              placeholder="Romania"
              value={form.country}
              onChange={set("country")}
              required
            />

            <div className="border-t border-gray-100 pt-6">
              <button
                type="submit"
                disabled={loading}
                className="w-full rounded-2xl bg-rose-600 px-6 py-4 text-base font-bold text-white transition hover:bg-rose-700 disabled:cursor-not-allowed disabled:opacity-60 font-karla shadow-sm"
              >
                {loading ? "Processing..." : `Pay ${total.toFixed(2)}`} RON
              </button>

              <button
                type="button"
                onClick={onClose}
                className="mt-3 w-full rounded-2xl border border-rose-200 bg-white px-6 py-4 text-base font-bold text-rose-600 transition hover:bg-rose-50 font-karla"
              >
                Cancel
              </button>

              <p className="mt-4 text-center text-xs text-gray-500 font-karla">
                Secure checkout for your order details.
              </p>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
}
