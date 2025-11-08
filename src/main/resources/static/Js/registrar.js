const placaVehiculo = document.getElementById('placaVehiculo');
const ubicacion = document.getElementById('ubicacion');

const alfaNumerico =(e) =>{
    const key = e.key;
    const regex = /^[a-zA-ZÁÉÍÓÚáéíóúñÑ0-9\s]+$/;
    const allowedKeys = ["Backspace", "Tab", "ArrowLeft", "ArrowRight", "Delete"];
    if (!regex.test(key) && !allowedKeys.includes(key)) {
        alert("Solo campos alfa nùmericos Ejemplo: A45, A78")
        e.preventDefault();
    }
}
placaVehiculo.addEventListener('keydown', alfaNumerico)

ubicacion.addEventListener('keydown',alfaNumerico)