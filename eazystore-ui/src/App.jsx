import "./App.css";
import Footer from "./components/footer/Footer";
import Header from "./components/Header";
import Home from "./components/Home";
import { Outlet } from "react-router-dom";
import { useNavigation } from "react-router-dom";

function App() {
  const navigation = useNavigation;
  return (
    <>
      <Header />
      {navigation.state === "Loading" ? (
        <div className="flex item-center justify-center min-h-[852px]">
          <span className="text-4xl font-primary text-primary dark:text-light">
            ...Loading
          </span>
        </div>
      ) : (
        <Outlet />
      )}
      <Footer />
    </>
  );
}

export default App;
