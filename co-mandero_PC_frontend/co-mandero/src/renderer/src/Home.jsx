import { useEffect, useState } from 'react'
import Distribucion from './Distribucion';
import { Link } from 'react-router-dom';

function Home() {
  const [mensaje, setMensaje] = useState("");
  const [count, setCount] = useState(0);
  const [nombre, setNombre] = useState("");
  
  useEffect ( () => {
    fetch("/api/mensaje")
    .then (res => res.text())
    .then (data => setMensaje(data));
  }, []); 
  useEffect(() => {
  console.log("Home montado");
}, []);

const handleSubmit = (e) =>{
  e.preventDefault();
  fetch("api/envioNombre", {
    method : 'POST',
    headers : {
      'Content-Type':'application/json'
    },
    body : JSON.stringify({nombre: nombre})
  })
  .then(res => {
    if (!res.ok) throw new Error('Error en el servidor');
  })
  .then(data => {
    console.log("Formulario enviado", data)
  })  
}

  return (
    <div>
      <Link to ="/">
      <button>
        Volver
      </button>
      </Link>
    <h1>
        Hola, mensaje: {mensaje}
    </h1>
    <div>
    <form>
      <label>
        Pon tu nombre
        <input
          type = "text"
          value = {nombre}
          onChange={(e) => setNombre(e.target.value)}
        />
      </label>
      <button onClick={handleSubmit}>
        Enviar
      </button>
    </form>

    <Link to = "/distribucion">
      <button>
        Ir a Terraza
      </button>
    </Link>

    </div>
  </div>
     
  )
}

export default Home
