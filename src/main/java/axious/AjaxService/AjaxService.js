const api = axios.create({
  baseURL: 'http://localhost:8080', // Removed /api
  headers: { 'Content-Type': 'application/json' }
});

const AjaxService = {
  login: async (username, password) => {
    try {
      // Use the path that worked in your backend
      const response = await api.post('/auth/login', { username, password });
      
      // Store the credentials for Bob/Jen/Carlos
      localStorage.setItem('auth_creds', btoa(`${username}:${password}`));
      localStorage.setItem('username', username);
      
      return response.data;
    } catch (error) {
      throw error;
    }
  }
};