import { createContext, useReducer, useContext, useEffect } from "react";
import { AuthContext } from "./AuthContext";

const CartContext = createContext();

function cartReducer(state, action) {
  switch (action.type) {
    case "SET_ITEMS":
      return { ...state, items: action.payload };

    case "ADD_ITEM": {
      const existing = state.items.find(i => i.id === action.payload.id);

      // DIGITAL → nu adăugăm dacă există deja
      if (existing && existing.type === "digital") {
        return state;
      }

      // PHYSICAL → creștem cantitatea
      if (existing && existing.type === "physical") {
        return {
          ...state,
          items: state.items.map(i =>
            i.id === action.payload.id
              ? { ...i, qty: (i.qty || 1) + 1 }
              : i
          ),
        };
      }
     // Dacă nu există → adăugăm cu qty = 1
      return {
        ...state,
        items: [...state.items, { ...action.payload, qty: 1 }],
      };
    }


    case "REMOVE_ITEM": {
      const removedItem = state.items.find(i => i.id === action.payload);

      // Dacă ștergem DIGITAL → ștergem și PHYSICAL
      if (removedItem?.type === "digital") {
        return {
          ...state,
          items: state.items.filter(i => i.magazineId !== removedItem.magazineId),
          removedDigital: true
        };
      }

      return {
        ...state,
        items: state.items.filter(i => i.id !== action.payload),
        removedDigital: false
      };
    }

    case "CLEAR_CART":
      return {
        ...state,
        items: [],
      };

    case "INCREMENT_QTY":
      return {
          ...state,
          items: state.items.map(i =>
            i.id === action.payload
              ? { ...i, qty: (i.qty || 1) + 1 }
              : i
          ),
        };

    case "DECREMENT_QTY":
      return {
          ...state,
          items: state.items
            .map(i =>
              i.id === action.payload
                ? { ...i, qty: (i.qty || 1) - 1 }
                : i
            )
            .filter(i => i.qty > 0), // dacă qty devine 0 → ștergem
      };


    default:
      return state;
  }
}

export function CartProvider({ children }) {
  const { user } = useContext(AuthContext);

  const storageKey = user ? `cart_${user.username}` : "cart_guest";

  const [state, dispatch] = useReducer(cartReducer, { items: [] });

  useEffect(() => {
    if (!storageKey) {
      dispatch({ type: "SET_ITEMS", payload: [] });
      return;
    }

    const saved = JSON.parse(localStorage.getItem(storageKey)) || [];
    dispatch({ type: "SET_ITEMS", payload: saved });
  }, [storageKey]);

  // salvează coșul pt userul logat
  useEffect(() => {
    if (storageKey) {
      localStorage.setItem(storageKey, JSON.stringify(state.items));
    }
  }, [state.items, storageKey]);

  const addItem = (item) => {
    dispatch({ type: "ADD_ITEM", payload: item });
  };

  const removeItem = (id) => {
    const result = cartReducer(state, { type: "REMOVE_ITEM", payload: id });
    dispatch({ type: "REMOVE_ITEM", payload: id });

    return result.removedDigital === true;
  };

  const clearCart = () => {
    dispatch({ type: "CLEAR_CART" });
    localStorage.setItem(storageKey, JSON.stringify([]));
  };

  const incrementQty = (id) => {
    dispatch({ type: "INCREMENT_QTY", payload: id });
  };

  const decrementQty = (id) => {
    dispatch({ type: "DECREMENT_QTY", payload: id });
  };


  return (
    <CartContext.Provider value={{ items: state.items, addItem, removeItem, clearCart, incrementQty, decrementQty }}>
      {children}
    </CartContext.Provider>
  );
}

export const useCart = () => useContext(CartContext);
