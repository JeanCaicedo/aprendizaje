# Aprendizaje

Ejercicios y apuntes de mis primeros pasos programando, desde 2023. Antes estaban en repositorios sueltos y los junté aquí. Casi todos vienen de cursos o de clases, así que muestran lo que fui practicando. Mis proyectos están en [mi portafolio](https://jeancaicedo.github.io/).

| Carpeta | Qué hay | De dónde sale |
| --- | --- | --- |
| [`html-css/login-yard-sale`](html-css/login-yard-sale) | Tres pantallas de acceso con Grid y Flexbox | Curso de CSS de Platzi |
| [`javascript/contador`](javascript/contador) | Contador con botones | Autoestudio |
| [`javascript/calculadora`](javascript/calculadora) | Calculadora de dos operandos | Autoestudio |
| [`javascript/personajes-rick-and-morty`](javascript/personajes-rick-and-morty) | Tarjetas con datos de una API pública | Curso de APIs de Platzi |
| [`node/primer-proyecto`](node/primer-proyecto) | `package.json` y scripts de npm | Bootcamp |
| [`node/curso-fazt`](node/curso-fazt) | Módulos, globales y temporizadores | Curso de Node de Fazt |
| [`typescript/interfaces`](typescript/interfaces) | Interfaces, opcionales y solo lectura | Curso de TypeScript |
| [`java/recibos-de-agua`](java/recibos-de-agua) | Recibos en un `ArrayList` con diálogos de Swing | Estructura de Datos |
| [`bases-de-datos`](bases-de-datos) | [SQL](bases-de-datos/sql.md), [normalización](bases-de-datos/normalizacion.md) y dos diagramas | Curso de Dalto y práctica propia |
| [`docker`](docker) | Primeros comandos | Bootcamp |

## Cómo ejecutarlos

**HTML, CSS y JavaScript:** abre el `.html` en el navegador.

**Node:**

```bash
node node/curso-fazt/index.js
cd node/primer-proyecto && npm start
```

**TypeScript:**

```bash
npx -p typescript tsc typescript/interfaces/funciones.ts
node typescript/interfaces/funciones.js
```

**Java** (JDK 8 o superior):

```bash
cd java/recibos-de-agua
javac -encoding UTF-8 -d . ReciboAgua.java pryreciboagua.java
java pryreciboagua.pryreciboagua
```
