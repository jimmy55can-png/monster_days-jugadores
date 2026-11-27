/**
 * Cliente web del modulo de jugadores de monster_days.
 * Consume la API REST /api/jugadores (crear, listar, editar, eliminar y ranking).
 * Las validaciones las realiza el servidor; aqui solo se muestran sus mensajes.
 */

const API = "/api/jugadores";
const CAMPOS = ["nombreUsuario", "correo", "fechaNacimiento", "nivelActual", "puntajeTotal"];

// Id del jugador que se esta editando (null cuando se esta registrando uno nuevo)
let idEnEdicion = null;

const formulario = document.getElementById("formJugador");
const contenedorMensaje = document.getElementById("mensaje");

/** Escapa texto para mostrarlo de forma segura en HTML (evita inyeccion de caracteres especiales). */
function esc(valor) {
    const div = document.createElement("div");
    div.textContent = valor === null || valor === undefined ? "" : String(valor);
    return div.innerHTML;
}

/** Convierte el texto de un campo numerico; si no es entero lo deja como texto para que el servidor lo rechace. */
function convertirNumero(valor) {
    const texto = valor.trim();
    if (texto === "") {
        return null;
    }
    return /^-?\d+$/.test(texto) ? Number(texto) : texto;
}

/** Muestra un mensaje general (tipo "ok" o "fallo"). */
function mostrarMensaje(texto, tipo) {
    contenedorMensaje.textContent = texto;
    contenedorMensaje.className = tipo;
}

/** Limpia los errores de cada campo y el mensaje general. */
function limpiarErrores() {
    CAMPOS.forEach((campo) => {
        document.getElementById("error-" + campo).textContent = "";
        document.getElementById(campo).classList.remove("invalido");
    });
    mostrarMensaje("", "");
}

/** Muestra los errores devueltos por el servidor. */
function mostrarErrores(datos) {
    if (datos && datos.error) {
        mostrarMensaje(datos.error, "fallo");
        return;
    }
    CAMPOS.forEach((campo) => {
        if (datos && datos[campo]) {
            document.getElementById("error-" + campo).textContent = datos[campo];
            document.getElementById(campo).classList.add("invalido");
        }
    });
    mostrarMensaje("Revise los campos marcados en rojo.", "fallo");
}

/** Deja el formulario en modo "registrar". */
function reiniciarFormulario() {
    formulario.reset();
    document.getElementById("nivelActual").value = "1";
    document.getElementById("puntajeTotal").value = "0";
    idEnEdicion = null;
    document.getElementById("tituloFormulario").textContent = "Registrar jugador";
    document.getElementById("btnGuardar").textContent = "Guardar";
}

/** Consulta la lista de jugadores y la dibuja en la tabla. */
async function cargarJugadores() {
    const respuesta = await fetch(API);
    const jugadores = await respuesta.json();
    const cuerpo = document.getElementById("tablaJugadores");
    cuerpo.innerHTML = jugadores.map((j) => `
        <tr>
            <td>${esc(j.idJugador)}</td>
            <td>${esc(j.nombreUsuario)}</td>
            <td>${esc(j.correo)}</td>
            <td>${esc(j.fechaNacimiento)}</td>
            <td>${esc(j.nivelActual)}</td>
            <td>${esc(j.puntajeTotal)}</td>
            <td>${esc(j.fechaRegistro)}</td>
            <td>
                <button data-accion="editar" data-id="${esc(j.idJugador)}">Editar</button>
                <button data-accion="eliminar" data-id="${esc(j.idJugador)}" class="peligro">Eliminar</button>
            </td>
        </tr>`).join("");
}

/** Consulta el ranking y lo dibuja en la tabla. */
async function cargarRanking() {
    const respuesta = await fetch(API + "/ranking");
    const jugadores = await respuesta.json();
    document.getElementById("tablaRanking").innerHTML = jugadores.map((j, i) => `
        <tr>
            <td>${i + 1}</td>
            <td>${esc(j.nombreUsuario)}</td>
            <td>${esc(j.nivelActual)}</td>
            <td>${esc(j.puntajeTotal)}</td>
        </tr>`).join("");
}

/** Recarga las dos tablas. */
async function cargarTodo() {
    try {
        await cargarJugadores();
        await cargarRanking();
    } catch (e) {
        mostrarMensaje("No se pudo conectar con el servidor.", "fallo");
    }
}

/** Envia el formulario: POST si es nuevo, PUT si se esta editando. */
formulario.addEventListener("submit", async (evento) => {
    evento.preventDefault();
    limpiarErrores();

    const cuerpo = {
        nombreUsuario: document.getElementById("nombreUsuario").value,
        correo: document.getElementById("correo").value,
        fechaNacimiento: document.getElementById("fechaNacimiento").value || null,
        nivelActual: convertirNumero(document.getElementById("nivelActual").value),
        puntajeTotal: convertirNumero(document.getElementById("puntajeTotal").value)
    };

    const url = idEnEdicion === null ? API : API + "/" + idEnEdicion;
    const metodo = idEnEdicion === null ? "POST" : "PUT";

    try {
        const respuesta = await fetch(url, {
            method: metodo,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(cuerpo)
        });
        const datos = await respuesta.json().catch(() => null);

        if (respuesta.ok) {
            mostrarMensaje(metodo === "POST" ? "Jugador registrado correctamente." : "Jugador actualizado correctamente.", "ok");
            reiniciarFormulario();
            await cargarTodo();
        } else {
            mostrarErrores(datos);
        }
    } catch (e) {
        mostrarMensaje("No se pudo conectar con el servidor.", "fallo");
    }
});

/** Botones Editar y Eliminar de la tabla (delegacion de eventos). */
document.getElementById("tablaJugadores").addEventListener("click", async (evento) => {
    const boton = evento.target.closest("button");
    if (!boton) {
        return;
    }
    const id = boton.dataset.id;

    if (boton.dataset.accion === "editar") {
        const respuesta = await fetch(API + "/" + id);
        const j = await respuesta.json();
        limpiarErrores();
        document.getElementById("nombreUsuario").value = j.nombreUsuario;
        document.getElementById("correo").value = j.correo;
        document.getElementById("fechaNacimiento").value = j.fechaNacimiento || "";
        document.getElementById("nivelActual").value = j.nivelActual;
        document.getElementById("puntajeTotal").value = j.puntajeTotal;
        idEnEdicion = j.idJugador;
        document.getElementById("tituloFormulario").textContent = "Editar jugador #" + j.idJugador;
        document.getElementById("btnGuardar").textContent = "Actualizar";
        window.scrollTo({ top: 0, behavior: "smooth" });
    }

    if (boton.dataset.accion === "eliminar" && confirm("¿Eliminar al jugador #" + id + "?")) {
        const respuesta = await fetch(API + "/" + id, { method: "DELETE" });
        if (respuesta.ok) {
            mostrarMensaje("Jugador eliminado correctamente.", "ok");
            await cargarTodo();
        } else {
            mostrarMensaje("No se pudo eliminar el jugador.", "fallo");
        }
    }
});

document.getElementById("btnCancelar").addEventListener("click", () => {
    limpiarErrores();
    reiniciarFormulario();
});

// Carga inicial
cargarTodo();
