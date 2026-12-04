package sistemacontrolgastos.Modelo;

// CLASE Gasto: Representa el modelo o plantilla de un gasto personal dentro del sistema.
// Define las características (atributos) y acciones (métodos) que tendrá cada gasto registrado.
public class Gasto {

    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO): Almacenan los datos individuales de cada gasto.
    // Se declaran como 'private' para proteger la información y evitar que otras clases 
    // modifiquen estos valores directamente sin validación.
    private String descripcion;
    private String categoria;
    private double monto;
    private String fecha;

    // CONSTRUCTOR: Método especial que se ejecuta automáticamente al crear un nuevo objeto Gasto.
    // Sirve para inicializar los cuatro atributos con los valores recibidos como parámetros.
    public Gasto(String descripcion, String categoria, double monto, String fecha) {
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.monto = monto;
        this.fecha = fecha;
    }

    // MÉTODOS ACCESORES (GETTERS): Permiten consultar y obtener el valor de los atributos privados
    // desde otras clases de manera segura, respetando el encapsulamiento.
    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getMonto() {
        return monto;
    }

    public String getFecha() {
        return fecha;
    }

    // MÉTODOS MUTADORES (SETTERS): Permiten actualizar o modificar el valor de los atributos privados
    // después de que el objeto ya fue creado, por ejemplo, al editar un gasto existente.
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    // MÉTODO DE ACCIÓN: Muestra en la consola todos los datos formateados del objeto Gasto actual.
    public void mostrarInformacion() {
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Categoria: " + categoria);
        System.out.println("Monto: $" + monto);
        System.out.println("Fecha: " + fecha);
        System.out.println("-------------------------");
    }
}
