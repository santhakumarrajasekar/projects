const API_BASE = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080';

export async function fetchInteractions() {
  const response = await fetch(`${API_BASE}/api/messages`);
  if (!response.ok) {
    throw new Error('Failed to load interactions');
  }
  return response.json();
}

export async function fetchInteractionDetail(id) {
  const response = await fetch(`${API_BASE}/api/messages/${id}`);
  if (!response.ok) {
    throw new Error('Failed to load interaction detail');
  }
  return response.json();
}
