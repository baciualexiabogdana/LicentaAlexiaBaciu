import { useEffect, useState } from "react";

export default function useMagazineAccess(magazine, user, showToast) {
  const [hasAccess, setHasAccess] = useState(false);

  useEffect(() => {
    if (!magazine || !user) return;

    fetch(`http://localhost:8080/api/buy/${magazine.id}/read`, {
      headers: { Authorization: `Bearer ${user.token}` },
    })
      .then((res) => setHasAccess(res.status === 200))
      .catch(() => showToast("Eroare la verificarea accesului", "error"));
  }, [magazine, user, showToast]);

  return [hasAccess, setHasAccess];
}
