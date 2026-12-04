package sistemacontrolgastos.Servicios;

import java.util.ArrayList;
import sistemacontrolgastos.Modelo.Gasto;

// CLASE GestionGastos: Administra las operaciones lógicas del sistema (registrar, buscar, modificar, eliminar y calcular).
public class GestionGastos {

    // ATRIBUTO PRIVADO: Lista dinámica (ArrayList) encapsulada que almacena todos los objetos de tipo Gasto.
    private ArrayList<Gasto> gastos = new ArrayList<>();

    // MÉTODO: Recibe un objeto de tipo Gasto y lo agrega a la lista de gastos registrados.
    public void registrarGasto(Gasto gasto) {
        gastos.add(gasto);
        System.out.println("Gasto registrado correctamente.");
    }

    // MÉTODO: Recorre la lista de objetos Gasto y llama al método mostrarInformacion() de cada uno.
    public void consultarGastos() {
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos registrados.");
            return;
        }
        for (Gasto gasto : gastos) {
            gasto.mostrarInformacion();
        }
    }

    // MÉTODO: Busca un gasto comparando su descripción mediante el método accesor getDescripcion().
    public void buscarGasto(String descripcion) {
        for (Gasto gasto : gastos) {
            if (gasto.getDescripcion().equalsIgnoreCase(descripcion)) {
                System.out.println("\nGasto encontrado:");
                gasto.mostrarInformacion();
                return;
            }
        }
        System.out.println("Gasto no encontrado.");
    }

    // MÉTODO: Localiza un gasto existente y actualiza sus atributos utilizando los métodos mutadores (setters).
    public void modificarGasto(String descripcion, Gasto nuevo) {
        for (Gasto gasto : gastos) {
            if (gasto.getDescripcion().equalsIgnoreCase(descripcion)) {
                gasto.setDescripcion(nuevo.getDescripcion());
                gasto.setCategoria(nuevo.getCategoria());
                gasto.setMonto(nuevo.getMonto());
                gasto.setFecha(nuevo.getFecha());
                System.out.println("Gasto modificado correctamente.");
                return;
            }
        }
        System.out.println("Gasto no encontrado.");
    }

    // MÉTODO: Busca un gasto por su descripción y lo elimina de la lista si existe.
    public void eliminarGasto(String descripcion) {
        for (int i = 0; i < gastos.size(); i++) {
            if (gastos.get(i).getDescripcion().equalsIgnoreCase(descripcion)) {
                gastos.remove(i);
                System.out.println("Gasto eliminado correctamente.");
                return;
            }
        }
        System.out.println("Gasto no encontrado.");
    }

    // MÉTODO: Suma el monto de todos los objetos Gasto almacenados usando getMonto() y muestra el total.
    public void calcularTotal() {
        double total = 0;
        for (Gasto gasto : gastos) {
            total += gasto.getMonto();
        }
        System.out.println("Total de gastos: $" + total);
    }

    // MÉTODO: Filtra y muestra únicamente los gastos que coinciden con la categoría indicada usando getCategoria().
    public void consultarCategoria(String categoria) {
        boolean encontrado = false;
        for (Gasto gasto : gastos) {
            if (gasto.getCategoria().equalsIgnoreCase(categoria)) {
                gasto.mostrarInformacion();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay gastos en esa categoria.");
        }
    }
}
