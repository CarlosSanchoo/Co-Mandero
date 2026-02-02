import { useEffect, useState } from 'react'
import './styles.css'
import patbob from './assets/pat-bob.png'
import ajustes from './assets/settings-img.png'
import { data, Link } from 'react-router-dom'

function Distribucion() {

  const [mesas,setMesas] = useState([]);
  const [panelAjustes, setPanelAjustes] = useState(false);
  const [cerrarAjustes, setCerrarAjustes] = useState(false);
  const [panelAñadir, setPanelAñadir] = useState(false);
  const [panelAñadirFam, setPanelAñadirFam] = useState(false);
  const [nombre, setNombre] = useState("");
  const [precio, setPrecio] = useState ("");
  const [nombreFamProd, setNombreFamProd] = useState("");
  const [nombreFam, setNombreFam] = useState("");
  const [nombreFamPadre, setNombreFamPadre] = useState("");
  const [familias, setFamilias] = useState([]);

  const toggleAjustes = () =>{
    setPanelAjustes(!panelAjustes);
    setCerrarAjustes(!cerrarAjustes);
  }
  const togglePanelAñadir = () =>{
    setPanelAñadir(!panelAñadir);
    setNombre("");
    setPrecio("");
  }
    const togglePanelAñadirFam = () =>{
    setPanelAñadirFam(!panelAñadirFam);
  }
  const handleSubmitProducto = async(e) =>{
    const precioFloat = parseFloat(precio);
    e.preventDefault();   
    const regexPrecio = /^\d+(\.\d{1,2})?$/;

    if (!nombre.trim() || !precio.trim()){
      alert("Rellene todos los campos!");
      return;
    }
    else if (!regexPrecio.test(precio)){
      alert ("El precio debe ser un numero entero o decimal con punto");
      setPrecio('');
      return;
    }
    else if (precioFloat<=0){
      alert("El precio debe ser mayor a 0!");
      setPrecio('');
      return;
    }

    try{
      const res = await fetch("/api/insertarProducto",{
        method: 'POST',
        headers:{
          'Content-Type':'application/json'
        },
        body:JSON.stringify({nombre, precio: precioFloat, nombreFamilia: nombreFamProd})
      })
      console.log(res);
      if (!res.ok) throw new Error("Error al insertar producto");
      alert("Producto añadido correctamente!")
      setNombre("");
      setPrecio("");
      setNombreFamProd("");
      setPanelAñadir(false);
    }
    catch (error){
      console.log(error);
      alert("Ha habido un error al enviar el producto");
      setNombre("");
      setPrecio("");
      setNombreFamProd("");
    }

  }

  const handleSubmitFamilia = async(e) =>{
    e.preventDefault();
    const res = await fetch("/api/crearFamilia", {
      method:'POST',
      headers:{
        'Content-Type' : 'application/json'
      },
      body: JSON.stringify({
        nombreFamilia: nombreFam, 
        nombreFamiliaPadre: nombreFamPadre
      })
    });
    if (!res.ok){
      alert("Error al crear Familia" + nombreFam + nombreFamPadre);
      return;
    }
    else{
      alert("Familia creada correctamente");
      setNombreFam("");
      setNombreFamPadre("");
      setPanelAñadirFam(false);
      fetchFamilias();
    }
  }

const fetchFamilias = () => {
      fetch("/api/familias")
    .then(res => res.json())
    .then(data => {
      console.log("Familias recibidas: ",data); 
      setFamilias(data);
    });
}

  useEffect(() => {
    fetch("/api/mesas")
    .then(res => res.json())
    .then(data => setMesas(data));

    fetchFamilias();
  },[])
  


  return (
    <main className="distribucion-global">
      <Link to = "/home">
      <button>
        Volver
      </button>
      </Link>
        <div className='terraza-titulo'>
          <h1>TERRAZA HELADERIA LOS GEMELOS</h1>
        </div>
        <div className="terraza1-container">
          {mesas.filter(mesa => mesa.terraza === 1).map((mesa, index) => (
            <div key = {index} className="mesas">
              <p className="texto-mesas">{mesa.id_Mesa}</p>
            </div>
          ))}
        </div>

        <div className="terraza2-container">
          {mesas.filter(mesa => mesa.terraza === 2).map((mesa, index) => (
            <div key = {index} className='mesas'>
              <p className='texto-mesas'>{mesa.id_Mesa}</p>
            </div>
          ))}
        </div>
        <div className='separador'></div>
        <div>
          <img src = {patbob} className='foto-pat-bob'>
          </img>
        </div>
        <div className='vitrina-container'>
          {mesas.filter(mesa => mesa.terraza === 3).map((mesa, index) => (
            <div key = {index} className='vitrina'>
              {mesa.id_Mesa === 100 && <p>Vitrina Carlos</p>}
              {mesa.id_Mesa === 101 && <p>Vitrina Jordi</p>}
              {mesa.id_Mesa === 102 && <p>Vitrina Madre</p>}
              {mesa.id_Mesa === 103 && <p>Vitrina Padre</p>}
            </div>
          ))}
        </div>
        <div className='historial-container'>
          <header className='titulo-historial'>Historial de comandas de más reciente a más antigua</header>
        </div>
        <div className='ajustes-container' onClick={toggleAjustes}>
          <header className='ajustes-titulo'>Ajustes</header>
          <img src={ajustes} alt = 'foto ajustes' className='foto-ajustes'></img>
        </div>
        {panelAjustes && 
        <div className='panelAjustes-container'>
          <div className='minimizar-container' onClick={toggleAjustes}>
            <div className='minimizar-menos'></div>
          </div>
          <div className='añadirProducto-container' onClick={togglePanelAñadir}>
            <p className='añadirProducto-texto' >Añadir Producto</p>
          </div>
          
          <div className='añadirProducto-container' onClick={togglePanelAñadirFam}>
            <p className='añadirProducto-texto'>Añadir Familia</p>
          </div>
        </div>
        }
        {
          panelAñadir && 
          <div className='panelAñadir-container'>
            <header>
              Añadiendo Producto
            </header>
            <form className='formulario' onSubmit={handleSubmitProducto}>
              <div className='campoFormularioAñadir'>
                <label>Nombre: </label>
                <input style={{width:"250px"}}
                placeholder='Nombre'
                value = {nombre}
                onChange= {(e) => setNombre(e.target.value)}
                ></input>
              </div>
              <div className='campoFormularioAñadir'>
                <label>Precio: </label>
                <input 
                style={{width: "50px"}}
                placeholder='Precio'
                value = {precio}
                onChange= {(e) =>{
                  const val = e.target.value;
                  if (val ==='' || /^\d*\.?\d{0,2}$/.test(val)){
                    setPrecio(val);
                  }
                }}
                ></input>
                <label style={{marginLeft:"2px"}}>€ (con punto)</label>
                <div style={{display: 'flex'}}>
                <label style={{display:"block", marginTop:"10px"}}>Familia:</label>
                
                  <select
                  style={{height: '20px', width: '120px', marginLeft: '8px', marginTop: '9px'}}
                  value={nombreFamProd}
                  onChange={e => setNombreFamProd(e.target.value)}
                  >
                    <option value="">-- Ninguna --</option>
                    {
                      familias.filter(f=>f.nombreFamilia).map((familia, index) =>(
                        <option key={index} value={familia.nombreFamilia}>
                          {familia.nombreFamilia}</option>
                      ))
                    }
                  </select>
                </div>
              </div>
              <div className='botones-añadir-producto'>
                <button className='boton-añadir-producto'>Añadir</button>
                <button type="button" onClick={togglePanelAñadir} className='boton-añadir-producto'>Cancelar</button>
              </div>
            
            </form>
          </div>
        }

        {
          panelAñadirFam &&
          <div className='panelAñadir-container'>
            <header> Añadir Familia</header>
            <form className='formulario' onSubmit={handleSubmitFamilia}>
              <div className='campoFormularioAñadir'>
                <label> Nombre Familia: </label>
                <input
                  type='text'
                  value={nombreFam}
                  onChange={e => setNombreFam(e.target.value)}
                >
                </input>
              </div>
              <div className='campoFormularioAñadir'>
                <label> Familia Padre: </label>
                <select
                value={nombreFamPadre}
                onChange={e => setNombreFamPadre(e.target.value)}
                >
                  <option value="">-- Ninguna --</option>
                  {
                    familias.filter(f=>f.nombreFamilia).map((familia, index) =>(
                      <option key={index} value={familia.nombreFamilia}>
                        {familia.nombreFamilia}</option>
                    ))
                  }
                </select>
              </div>
              <div className='botones-añadir-producto'>
                <button className='boton-añadir-producto'>Añadir</button>
                <button type="button" onClick={togglePanelAñadirFam} className='boton-añadir-producto'>Cancelar</button>
              </div>
            </form>
          </div>
        }

    </main>
     
  )
}

export default Distribucion
