![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 LlanquihueTourApp – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Elizabeth Pettersen
- **Sección:** 004A
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema
**LlanquihueTourApp** es un sistema en Java para **Llanquihue Tour**, una agencia de turismo de la Región de Los Lagos. El proyecto se desarrolla de forma incremental, semana a semana. Este corresponde a la semana 6.

- **Semana 5:** gestión de personas (empleados, guías y clientes) cargadas desde un archivo CSV, con validaciones, colecciones, búsquedas y filtros por consola.
- **Semana 6:** jerarquía de clases para los servicios turísticos de la agencia.

---

## 🎯 Objetivo de la semana 6
Aplicar **herencia simple** para modelar los servicios turísticos de la agencia. Una superclase reúne los atributos comunes (nombre y duración) y tres subclases la extienden con atributos propios, usando `super(...)` en el constructor y sobrescribiendo `toString()`. Así se reutiliza el código común y el sistema queda preparado para agregar nuevos tipos de servicio.

### Clases creadas en la semana 6

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `ServicioTuristico` | Superclase: `nombre` y `duracionHoras` |
| `model` | `RutaGastronomica` | Hereda de `ServicioTuristico`; agrega `numeroDeParadas` |
| `model` | `PaseoLacustre` | Hereda de `ServicioTuristico`; agrega `tipoEmbarcacion` |
| `model` | `ExcursionCultural` | Hereda de `ServicioTuristico`; agrega `lugarHistorico` |
| `data` | `GestorServicios` | Crea dos objetos de cada subclase como instancias de prueba |
| `ui` | `Main` | Llama a `GestorServicios` y muestra los servicios por consola con `toString()` |

---

## 🧱 Estructura general del proyecto

```plaintext
📁 data/
└── personas.csv                 # Datos de entrada de la semana 5 (UTF-8, separado por ;)
📁 src/cl/agencia/turismo/
├── app/        # Main de la semana 5 (menú de personas)
├── data/       # GestorServicios (semana 6), GestorPersonas y LectorCSV (semana 5)
├── model/      # Persona, Empleado, GuiaTuristico, Cliente, Direccion (semana 5)
│               # ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural (semana 6)
├── ui/         # Main de la semana 6 (servicios turísticos)
└── util/       # Validador (semana 5)
```

### Clases de la semana 5

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `Persona` | Clase base: rut, nombre, apellido, teléfono, email y `Direccion` |
| `model` | `Empleado`, `GuiaTuristico`, `Cliente` | Heredan de `Persona` con sus atributos propios |
| `model` | `Direccion` | Se usa por composición dentro de `Persona` |
| `data` | `LectorCSV` | Lee el CSV y crea los objetos, guardando los errores de las líneas inválidas |
| `data` | `GestorPersonas` | `ArrayList` de personas, con búsquedas y filtros |
| `util` | `Validador` | Validaciones reutilizables (correo y rut) |
| `app` | `Main` | Menú por consola de la semana 5 |

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/epettersenv-commits/Llanquihue-Tour-App-V3
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que `src` esté marcada como *Sources Root*.

4. **Semana 6:** ejecuta `Main.java` del paquete `cl.agencia.turismo.ui`. Muestra por consola los seis servicios turísticos de prueba.

5. **Semana 5:** ejecuta `Main.java` del paquete `cl.agencia.turismo.app`. Requiere la carpeta `data` con `personas.csv` en la raíz del proyecto.

También se puede ejecutar desde la terminal, en la raíz del proyecto:

---

**Repositorio GitHub:** https://github.com/epettersenv-commits/Llanquihue-Tour-App-V3
**Fecha de entrega:** 30/11/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I | Actividad Formativa Semana 6
