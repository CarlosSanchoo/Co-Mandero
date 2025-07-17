import { useEffect, useState } from 'react'

function Home() {
  const [mensaje, setMensaje] = useState("");
  const [count, setCount] = useState(0)
  
  useEffect ( () => {
    fetch("/api/mensaje")
    .then (res => res.text())
    .then (data => setMensaje(data));
  }, []); 
  useEffect(() => {
  console.log("Home montado");
}, []);

  return (
    <h1>
        Hola, mensaje: {mensaje}
    </h1>
  
     
  )
}

export default Home
