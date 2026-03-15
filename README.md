# Pizza-Track (Pilas con Undo/Redo)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Data Structures](https://img.shields.io/badge/Data%20Structures-Stack-blue?style=for-the-badge)
![GitHub](https://img.shields.io/badge/GitHub-Version%20Control-black?style=for-the-badge&logo=github)


## Objetivo
Comprender el concepto de pila y su estructura logica, aplicandolo en un simulador de gestion de pedidos (Undo/Redo) para una pizzeria, implementado en Java.

---

## 🧠 Conceptos aplicados

- Estructura de datos **Pila (Stack)**
- **Listas ligadas**
- Arreglos
- Programación orientada a objetos
- Control de versiones con **Git y GitHub**

---

## ⚙️ Tecnologías Utilizadas (Requisitos)
- JDK Eclipse Temurin (Java 17 o superior recomendado)
- Visual Studio Code
- Git / GitHub


## 🏗️ Arquitectura del Proyecto

El sistema utiliza **dos pilas manuales**:

### Pila Principal (Undo)

Almacena todos los pedidos registrados.

Permite realizar la operación **Deshacer**, eliminando el último pedido registrado.

### Pila Secundaria (Redo)

Guarda temporalmente los pedidos deshechos para permitir la operación **Rehacer**.

---

## 📂 Estructura del Proyecto
- `Pizza.java`: modelo con arreglo fijo de 3 ingredientes.
- `Node.java`: nodo de lista ligada.
- `StackPizza.java`: pila manual con `push`, `pop`, `peek`, `isEmpty`.
- `GestionPedidos.java`: coordinacion de pilas Undo/Redo.
- `Main.java`: menu de consola.

## Instrucciones de ejecucion
Desde la raiz del proyecto:

```bash
javac -d out src\*.java
java -cp out Main
```

---

## 📸 Capturas de consola

## 1️⃣ Registro de Pizza

El usuario ingresa el nombre de la pizza y tres ingredientes.

![Registro](images/registro.png)

---

## 2️⃣ Mostrar Pedido Actual

Se muestra la pizza en el **tope de la pila** usando el método `peek()`.

![Mostrar](images/mostrar.png)

---

## 3️⃣ Deshacer Pedido (Undo)

Se elimina el último pedido con `pop()` y se mueve a la pila secundaria.

![Deshacer](images/deshacer.png)

---

## 4️⃣ Rehacer Pedido (Redo)

Se recupera el pedido desde la pila secundaria.

![Rehacer](images/rehacer.png)

---

## 🎥 Video de sustentación
- Enlace: (https://drive.google.com/file/d/1ybzXbxnTJnBjNmcsXKcw274a3rwrviZ4/view?usp=sharing)

## Repositorio
- Enlace: (https://github.com/Camilo9570/proyectoPizzaTrack)

## Notas
- El historial de rehacer se limpia al registrar un nuevo pedido.
- El ciclo solicitado en el video: Registro -> Deshacer -> Rehacer.

---

## 👨‍💻 Autor

Camilo Correa Loaiza - Estudiante de Ingeniería de Software y datos - IU Digital de Antioquia 2026