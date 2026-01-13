const API_URL = 'http://localhost:8090/api';

const api = {
    getToken: () => localStorage.getItem('token'),
    
    setToken: (token) => localStorage.setItem('token', token),
    
    removeToken: () => localStorage.removeItem('token'),
    
    getHeaders: () => {
        const headers = {
            'Content-Type': 'application/json'
        };
        const token = api.getToken();
        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }
        return headers;
    },

    request: async (endpoint, options = {}) => {
        try {
            const response = await fetch(`${API_URL}${endpoint}`, {
                ...options,
                headers: api.getHeaders()
            });

            if (response.status === 401) {
                api.removeToken();
                window.location.hash = '/login';
                throw new Error('Session expired');
            }

            if (!response.ok) {
                const errorData = await response.json().catch(() => ({}));
                throw new Error(errorData.message || 'Something went wrong');
            }

            // Return null for 204 No Content
            if (response.status === 204) return null;

            return response.json();
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    },

    get: (endpoint) => api.request(endpoint),
    
    post: (endpoint, body) => api.request(endpoint, {
        method: 'POST',
        body: JSON.stringify(body)
    }),
    
    put: (endpoint, body) => api.request(endpoint, {
        method: 'PUT',
        body: JSON.stringify(body)
    }),
    
    delete: (endpoint) => api.request(endpoint, {
        method: 'DELETE'
    })
};
