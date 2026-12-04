
package sistemacontrolgastos.Interfaz;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import sistemacontrolgastos.Modelo.Gasto;
import sistemacontrolgastos.Servicios.GestionGastos;

// CLASE Menu: Gestiona la interfaz de usuario en consola, captura los datos ingresados por teclado y valida la información antes de realizar las operaciones.
public class Menu {

    // ATRIBUTOS PRIVADOS: Objetos encapsulados para leer datos del usuario y administrar los gastos.
    private Scanner teclado = new Scanner(System.in);
    private GestionGastos gestion = new GestionGastos();

    // ATRIBUTO: Define el formato de fecha DD/MM/AAAA y establece una validación estricta para evitar fechas inexistentes.
    private DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    // CONSTRUCTOR: Inicializa el menú instanciando dos objetos de tipo Gasto como datos de ejemplo.
    public Menu() {
        // CREACIÓN DE OBJETOS: Se crean dos gastos de ejemplo utilizando el constructor de la clase Gasto.
        gestion.registrarGasto(new Gasto("Comida", "Alimentacion", 150, "01/12/2026"));
        gestion.registrarGasto(new Gasto("Transporte", "Transporte", 80, "02/12/2026"));
    }

    // MÉTODO: Muestra el menú interactivo en un ciclo repetitivo hasta que el usuario elija la opción de salir.
    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n================================");
            System.out.println("   SISTEMA DE CONTROL DE GASTOS");
            System.out.println("================================");
            System.out.println("1. Registrar gasto");
            System.out.println("2. Mostrar todos los gastos");
            System.out.println("3. Buscar gasto");
            System.out.println("4. Modificar gasto");
            System.out.println("5. Eliminar gasto");
            System.out.println("6. Calcular total de gastos");
            System.out.println("7. Consultar gastos por categoria");
            System.out.println("8. Salir");

            // CAPTURA Y VALIDACIÓN: Solicita la opción del menú y comprueba que sea un número entero entre 1 y 8.
            opcion = leerOpcion();

            // ESTRUCTURA SWITCH: Permite ejecutar el método correspondiente según la opción seleccionada por el usuario.
            switch (opcion) {
                case 1: registrar(); break;
                case 2: gestion.consultarGastos(); break;
                case 3: buscar(); break;
                case 4: modificar(); break;
                case 5: eliminar(); break;
                case 6: gestion.calcularTotal(); break;
                case 7: consultarCategoria(); break;
                case 8: System.out.println("Gracias por utilizar el sistema."); break;
            }
        } while (opcion != 8);
    }

    // MÉTODO PRIVADO: Solicita los datos necesarios para registrar un gasto, valida cada entrada y crea un nuevo objeto Gasto.
    private void registrar() {
        System.out.println("\n--- REGISTRAR GASTO ---");

        // CAPTURA DE DATOS: Solicita la descripción y categoría validando que solamente contengan letras y espacios.
        String descripcion = leerTexto("Descripcion: ");
        String categoria = leerTexto("Categoria: ");

        // VALIDACIÓN: Solicita un monto numérico mayor que cero.
        double monto = leerMonto();

        // VALIDACIÓN: Solicita una fecha válida con el formato DD/MM/AAAA.
        String fecha = leerFecha();

        // CREACIÓN DE OBJETO: Se instancia un nuevo objeto Gasto con los datos capturados y validados.
        Gasto nuevo = new Gasto(descripcion, categoria, monto, fecha);

        // REGISTRO: Envía el objeto a GestionGastos para almacenarlo en la lista.
        gestion.registrarGasto(nuevo);
    }

    // MÉTODO PRIVADO: Solicita la descripción de un gasto y utiliza GestionGastos para localizar y mostrar su información.
    private void buscar() {
        System.out.println("\n--- BUSCAR GASTO ---");

        // CAPTURA DE DATOS: Solicita la descripción del gasto que se desea buscar.
        String descripcion = leerTexto("Descripcion del gasto que buscas: ");

        // BÚSQUEDA: Envía la descripción al método buscarGasto() para localizar el registro.
        gestion.buscarGasto(descripcion);
    }

    // MÉTODO PRIVADO: Permite actualizar la información de un gasto existente mediante la captura y validación de nuevos datos.
    private void modificar() {
        System.out.println("\n--- MODIFICAR GASTO ---");

        // CAPTURA DE DATOS: Solicita la descripción actual para identificar el gasto que se desea modificar.
        String descripcion = leerTexto("Descripcion del gasto que deseas modificar: ");

        // VALIDACIÓN: Solicita la nueva descripción y categoría, permitiendo únicamente letras y espacios.
        String nuevaDescripcion = leerTexto("Nueva descripcion: ");
        String categoria = leerTexto("Nueva categoria: ");

        // VALIDACIÓN: Solicita el nuevo monto y comprueba que sea un número válido mayor que cero.
        double monto = leerMonto();

        // VALIDACIÓN: Solicita la nueva fecha y comprueba que corresponda a una fecha existente.
        String fecha = leerFecha();

        // CREACIÓN DE OBJETO: Se instancia un nuevo objeto Gasto con los datos actualizados.
        Gasto nuevo = new Gasto(nuevaDescripcion, categoria, monto, fecha);

        // MODIFICACIÓN: Envía la descripción original y el nuevo objeto a GestionGastos para actualizar el registro.
        gestion.modificarGasto(descripcion, nuevo);
    }

    // MÉTODO PRIVADO: Solicita la descripción de un gasto y ejecuta su eliminación mediante la clase GestionGastos.
    private void eliminar() {
        System.out.println("\n--- ELIMINAR GASTO ---");

        // CAPTURA DE DATOS: Solicita la descripción del gasto que se desea eliminar.
        String descripcion = leerTexto("Descripcion del gasto que deseas eliminar: ");

        // ELIMINACIÓN: Envía la descripción al método eliminarGasto() para localizar y eliminar el registro.
        gestion.eliminarGasto(descripcion);
    }

    // MÉTODO PRIVADO: Solicita una categoría y muestra únicamente los gastos que coinciden con ella.
    private void consultarCategoria() {
        System.out.println("\n--- CONSULTAR POR CATEGORIA ---");

        // CAPTURA DE DATOS: Solicita el nombre de la categoría que se desea consultar.
        String categoria = leerTexto("Escribe la categoria: ");

        // CONSULTA: Envía la categoría a GestionGastos para filtrar los registros correspondientes.
        gestion.consultarCategoria(categoria);
    }

    // MÉTODO PRIVADO: Valida que la opción ingresada sea un número entero comprendido entre 1 y 8.
    private int leerOpcion() {
        while (true) {
            System.out.print("Selecciona una opcion: ");

            try {
                // CONVERSIÓN: Transforma el texto ingresado por teclado en un número entero.
                int opcion = Integer.parseInt(teclado.nextLine().trim());

                // CONDICIÓN: Comprueba que la opción se encuentre dentro del rango permitido.
                if (opcion >= 1 && opcion <= 8) {
                    return opcion;
                }

                System.out.println("Error: Selecciona una opcion del 1 al 8.");

            } catch (NumberFormatException e) {
                // EXCEPCIÓN: Captura los errores cuando el usuario introduce letras o datos que no son números enteros.
                System.out.println("Error: Debes ingresar un numero entero.");
            }
        }
    }

    // MÉTODO PRIVADO: Valida que los campos de descripción y categoría no estén vacíos y solamente contengan letras y espacios.
    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            // CAPTURA DE DATOS: Lee el texto ingresado y elimina los espacios sobrantes al inicio y al final.
            String texto = teclado.nextLine().trim();

            // CONDICIÓN: Comprueba que el campo no se encuentre vacío.
            if (texto.isEmpty()) {
                System.out.println("Error: El campo no puede estar vacio.");

            // VALIDACIÓN: Comprueba mediante una expresión regular que solamente se ingresen letras y espacios.
            } else if (!texto.matches("[\\p{L}\\p{M} ]+")) {
                System.out.println("Error: Solo se permiten letras y espacios.");

            } else {
                // RETORNO: Devuelve el texto cuando cumple con las condiciones establecidas.
                return texto;
            }
        }
    }

    // MÉTODO PRIVADO: Solicita y valida que el monto ingresado sea numérico, finito y mayor que cero.
    private double leerMonto() {
        while (true) {
            System.out.print("Monto: ");

            try {
                // CONVERSIÓN: Transforma el texto ingresado en un número decimal de tipo double.
                double monto = Double.parseDouble(teclado.nextLine().trim());

                // CONDICIÓN: Comprueba que el monto sea válido y positivo.
                if (!Double.isFinite(monto) || monto <= 0) {
                    System.out.println("Error: El monto debe ser mayor a cero.");
                } else {
                    // RETORNO: Devuelve el monto cuando cumple con la validación.
                    return monto;
                }

            } catch (NumberFormatException e) {
                // EXCEPCIÓN: Captura los errores cuando se ingresan letras o valores que no pueden convertirse en números.
                System.out.println("Error: Debes ingresar una cantidad numerica valida.");
            }
        }
    }

    // MÉTODO PRIVADO: Valida que la fecha ingresada cumpla el formato DD/MM/AAAA y corresponda a una fecha existente.
    private String leerFecha() {
        while (true) {
            System.out.print("Fecha (DD/MM/AAAA): ");

            // CAPTURA DE DATOS: Lee la fecha ingresada por el usuario.
            String fecha = teclado.nextLine().trim();

            try {
                // VALIDACIÓN: Comprueba que la fecha tenga el formato establecido y que exista en el calendario.
                LocalDate.parse(fecha, formatoFecha);

                // RETORNO: Devuelve la fecha cuando cumple con las condiciones establecidas.
                return fecha;

            } catch (DateTimeParseException e) {
                // EXCEPCIÓN: Captura los errores cuando la fecha tiene un formato incorrecto o no existe.
                System.out.println("Error: Fecha incorrecta. Utiliza DD/MM/AAAA.");
            }
        }
    }
}
