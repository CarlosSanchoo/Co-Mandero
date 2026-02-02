import Versions from './components/Versions'
import electronLogo from './assets/electron.svg'
import './styles.css'
import Home from "./Home";
import Distribucion from './Distribucion';
import { Link } from 'react-router-dom';
import { useEffect, useState } from 'react';




function App() {

const ipcHandle = () => window.electron.ipcRenderer.send('ping')


const [usuarios, setUsuarios] = useState([]);


const obtenerMesas = () => {
  fetch("/api/usuarios")
  .then(res => res.json())
  .then (data => setUsuarios(data))
  .catch(err => console.log("Ha habido un error al recibir usuarios", err));
};

useEffect ( () => {
 obtenerMesas();
}, []);


  return (
    <main className="inicio">
        <div>
          <h1 className="tituloInicio">Escoge un usuario</h1>
        </div>      
        <button style={{cursor: "pointer"}} onClick={obtenerMesas}>
          <p>Refrescar</p>
        </button>
        

        <div className="usuariosContainer">
          {usuarios.map((usuario,index) =>(
            <Link to="/Home">
              <div key={index} className="mapeoUsuarios">
                  <p className="nombreUsuarios">{usuario.nombre}</p>
              </div>
            </Link>
          ))}
        </div>

    </main>
  )
}

export default App
