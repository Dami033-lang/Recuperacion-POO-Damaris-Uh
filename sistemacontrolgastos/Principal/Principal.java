package sistemacontrolgastos.Principal;

import sistemacontrolgastos.Interfaz.Menu;

// CLASE PRINCIPAL: Punto de entrada donde inicia la ejecución del programa en Java.
public class Principal {

    public static void main(String[] args) {

        // CREACIÓN DE OBJETO: Se instancia un objeto de la clase Menu para acceder a sus métodos.
        Menu menu = new Menu();

        // LLAMADA A MÉTODO: Inicia la ejecución del menú interactivo en consola.
        menu.mostrarMenu();
    }
}
