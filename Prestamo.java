import java.time.LocalDate;

/**
 * Clase de asociación que vincula un Libro con un Usuario.
 * Representa la transacción en el tiempo.
 */
public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaPrestamo;

    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now(); // Fecha actual del sistema
    }

    @Override
    public String toString() {
        return "Fecha: " + fechaPrestamo + " | " + usuario.getNombre() + 
               " se llevó '" + libro.getTitulo() + "'";
    }
}