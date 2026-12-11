import axios from "axios";
import Cookie from "js-cookie";
const apiClient = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
    Accept: "application/json",
  },
  timeout: 10000,
  withCredentials: true, // Include cookies in requests
});

apiClient.interceptors.request.use(
  async (config) => {
    const jwtToken = localStorage.getItem("jwtToken");
    if (jwtToken) {
      config.headers.Authorization = `Bearer ${jwtToken}`;
    }
  const safeMethods = ["GET","HEAD","OPTIONS"];
  if(!safeMethods.includes(config.method.toUpperCase())){
    let csrfToken = Cookie.get("XSRF-TOKEN");
    if(!csrfToken){
      await axios.get(`${import.meta.env.VITE_API_BASE_URL}/csrf-token`,{withCredentials:true});
      csrfToken = Cookie.get("XSRF-TOKEN");
      if(!csrfToken){
        throw new Error("CSRF token not found");
      }
    }
    config.headers["X-XSRF-TOKEN"] = csrfToken;
  }
    return config;
  },

  //only fetch CSRF token for non-safe methods(POST,PUT,DELETE)
  
  (error) => Promise.reject(error)
);

export default apiClient;