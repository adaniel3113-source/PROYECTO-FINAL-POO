/**
 * Clase que hereda de Persona. Representa al cliente final.
 * Implementa la lógica de control de préstamos.
 */
public class Usuario extends Persona {
    private int prestamosActivos;
    // Constante para regla de negocio
    private static final int LIMITE_PRESTAMOS = 2;

    public Usuario(String nombre, String id) {
        super(nombre, id); // Llamada al constructor padre
        this.prestamosActivos = 0;
    }

    /**
     * Valida si el usuario puede aceptar más libros.
     * @return true si tiene menos de 2 libros.
     */
    public boolean puedePedirLibro() {
        return prestamosActivos < LIMITE_PRESTAMOS;
    }

    public void incrementarPrestamos() {
        this.prestamosActivos++;
    }

    public void decrementarPrestamos() {
        if (this.prestamosActivos > 0) this.prestamosActivos--;
    }

    // Implementación del método abstracto (Polimorfismo)
    @Override
    public void mostrarRol() {
        System.out.print("[ROL: USUARIO ESTÁNDAR] ");
    }

    @Override
    public String toString() {
        return super.toString() + " | Préstamos Activos: " + prestamosActivos;
    }
}