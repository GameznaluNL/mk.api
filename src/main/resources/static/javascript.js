const MK_API = 'http://localhost:8081/api/characters';
const fighter1Select = document.getElementById('fighter1');
const fighter2Select = document.getElementById('fighter2');
const fighter1Image = document.getElementById('fighter1Image');
const fighter2Image = document.getElementById('fighter2Image');
const fightButton = document.getElementById('fightButton');
const resultDiv = document.getElementById('result');

// array que almacena los personajes
let personajes = [];


// Carga los personajes desde la API
async function fetchData() {
    try {
        const mkapi = await fetch(MK_API);
        personajes = await mkapi.json();
    } catch (error) {
        console.error('Error al cargar los personajes:', error);
    }
    loadFighters();
}

// Genera el texto para el dropdown: Nombre (Aldea / Habilidad)
function getFighterDisplayInfo(f) {
    const aldeaNombre = f.aldea ? f.aldea.nombre : 'Reino Desconocido';
    const habilidadNombre = f.habilidad ? f.habilidad.nombre : 'Sin Habilidad';

    return `${f.nombre} (${aldeaNombre} / ${habilidadNombre})`;
}

// Crea las opciones y las carga en los selectores
function loadFighters() {
    personajes.forEach(fighter => {
        //  Selector 1 
        const option1 = document.createElement('option');
        option1.value = JSON.stringify(fighter);
        option1.text = getFighterDisplayInfo(fighter); // Usa la función de formato
        fighter1Select.appendChild(option1);

        //  Selector 2 
        const option2 = document.createElement('option');
        option2.value = JSON.stringify(fighter);
        option2.text = getFighterDisplayInfo(fighter); // Usa la función de formato
        fighter2Select.appendChild(option2);
    });

    // Cargar las imágenes iniciales
    const selected1 = JSON.parse(fighter1Select.value);
    fighter1Image.src = `http://localhost:8081/images/${selected1.url_imagen}` || 'placeholder1.jpg';

    const selected2 = JSON.parse(fighter2Select.value);
    fighter2Image.src = `http://localhost:8081/images/${selected2.url_imagen}` || 'placeholder2.jpg';
}


// Actualizar la imagen del Luchador 1 al seleccionar
fighter1Select.addEventListener('change', () => {
    const selected = JSON.parse(fighter1Select.value);
    fighter1Image.src = `http://localhost:8081/images/${selected.url_imagen}` || 'placeholder1.jpg';
});

// Actualizar la imagen del Luchador 2 al seleccionar
fighter2Select.addEventListener('change', () => {
    const selected = JSON.parse(fighter2Select.value);
    fighter2Image.src = `http://localhost:8081/images/${selected.url_imagen}` || 'placeholder2.jpg';
});

// Lógica de Pelea y Empate
fightButton.addEventListener('click', () => {
    const fighter1 = JSON.parse(fighter1Select.value);
    const fighter2 = JSON.parse(fighter2Select.value);

    if (!fighter1 || !fighter2) {
        alert('Seleccioná ambos luchadores.');
        return;
    }

    const id1 = fighter1.id || fighter1.nombre;
    const id2 = fighter2.id || fighter2.nombre;

    if (id1 === id2) {
        resultDiv.textContent = `¡Empate!`;
        resultDiv.classList.remove('hidden');
        return;
    }

    const power1 = fighter1.nivelDePoder || (Math.floor(Math.random() * 1000) + 500);
    const power2 = fighter2.nivelDePoder || (Math.floor(Math.random() * 1000) + 500);

    let winner;

    if (power1 > power2) {
        winner = fighter1.nombre;
    } else if (power2 > power1) {
        winner = fighter2.nombre;
    } else {
        winner = "¡Empate!";
    }

    resultDiv.textContent = `🏆 El ganador es: ${winner}! 🥊`;
    resultDiv.classList.remove('hidden');
});

fetchData();