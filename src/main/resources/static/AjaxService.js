const api = axios.create({
  baseURL: 'http://localhost:8080',
  headers: { 'Content-Type': 'application/json' }
});

const AjaxService = {
  login: async (username, password) => {
    try {
      const response = await api.post('/auth/login', { username, password });
      
      localStorage.setItem('auth_creds', btoa(`${username}:${password}`));
      localStorage.setItem('username', username);
      
      return response.data;
    } catch (error) {
      throw error;
    }
  }
};