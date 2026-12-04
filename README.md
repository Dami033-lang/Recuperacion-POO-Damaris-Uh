# Sistema de Control de Gastos Personales

---

##  Objetivo del proyecto
Desarrollar una aplicación de consola en Java aplicando correctamente los conceptos fundamentales de la Programación Orientada a Objetos (clases, objetos, atributos, constructores, encapsulamiento, métodos accesores *getters*, métodos mutadores *setters* y métodos de acción) para resolver una situación cotidiana mediante el registro y administración de gastos personales.

---

##  Descripción del programa
El **Sistema de Control de Gastos Personales** permite al usuario administrar sus finanzas diarias a través de un menú interactivo en consola. El código está organizado en paquetes (`Modelo`, `Servicios`, `Interfaz` y `Principal`) para mantener una estructura limpia y modular.

### Opciones disponibles en el menú:
1. **Registrar gasto:** Guarda un nuevo gasto con descripción, categoría, monto y fecha.
2. **Mostrar todos los gastos:** Lista en pantalla todos los gastos registrados hasta el momento.
3. **Buscar gasto:** Localiza un gasto específico mediante su descripción.
4. **Modificar gasto:** Actualiza los datos (descripción, categoría, monto y fecha) de un gasto existente.
5. **Eliminar gasto:** Elimina un gasto de la lista según su descripción.
6. **Calcular total de gastos:** Suma los montos de todos los gastos almacenados y muestra el total acumulado.
7. **Consultar gastos por categoría:** Filtra y muestra únicamente los gastos pertenecientes a una categoría específica.
8. **Salir:** Finaliza la ejecución del sistema.

---

## Requisitos para ejecutarlo
* **Java Development Kit (JDK)** versión 17 o superior instalado en el equipo.
* Un entorno de desarrollo integrado (IDE) compatible con Java y Gradle, como **Visual Studio Code**, **NetBeans**, **IntelliJ IDEA** o **Eclipse** (o bien una terminal con acceso a `javac` / `gradlew`).

---

##  Pasos para iniciar el programa

### Opción A: Desde un entorno de desarrollo (VS Code, NetBeans, IntelliJ, Eclipse)
1. Descarga o clona este repositorio en tu computadora:
   ```bash
   git clone https://github.com
   ```
2. Abre la carpeta del proyecto **`sistemacontrolgastos`** en tu IDE.
3. Navega hasta la ruta `app/src/main/java/sistemacontrolgastos/Principal/` y abre el archivo **`Principal.java`**.
4. Haz clic en **Run** (Ejecutar) sobre el método `main` para iniciar el menú en la consola.

