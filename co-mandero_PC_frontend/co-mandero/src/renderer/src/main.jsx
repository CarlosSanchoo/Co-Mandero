import './assets/main.css'

import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import App from './App'
import Home from './Home'
import Distribucion from './Distribucion';

createRoot(document.getElementById('root')).render(
  
    <StrictMode>
        <BrowserRouter>
      <Routes>
        <Route path="/" element={<App />} />
        <Route path="/home" element={<Home />} />
        <Route path='/distribucion' element={<Distribucion/>}/>
      </Routes>
    </BrowserRouter>
  </StrictMode>,
  
)