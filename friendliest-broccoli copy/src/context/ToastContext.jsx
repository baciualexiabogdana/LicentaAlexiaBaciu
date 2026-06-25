import { createContext, useState, useCallback } from "react";

export const ToastContext = createContext();

export function ToastProvider({ children }) {
  const [toast, setToast] = useState(null);

  const showToast = useCallback((message, type = "error") => {
    setToast({ message, type });

    setTimeout(() => {
      setToast(null);
    }, 3000);
  }, []);

  return (
    <ToastContext.Provider value={{ showToast }}>
      {children}

      {toast && (
        <div
          className={`
            fixed top-6 left-6 z-50 px-6 py-4 rounded-xl text-white shadow-lg
            animate-slide-in
            ${
              toast.type === "success"
                ? "bg-green-500"
                : toast.type === "error"
                ? "bg-red-500"
                : toast.type === "info"
                ? "bg-blue-500"
                : "bg-gray-500"
            }
          `}
        >
          {toast.message}
        </div>
      )}
    </ToastContext.Provider>
  );
}
