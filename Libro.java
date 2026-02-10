/**
 * Clase que representa un libro en el inventario.
 * Gestiona su propio stock (Encapsulamiento).
 */
public class Libro {
    private String titulo;
    private String isbn;
    private int cantidadTotal;
    private int cantidadPrestada;

    public Libro(String titulo, String isbn, int cantidadTotal) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.cantidadTotal = cantidadTotal;
        this.cantidadPrestada = 0;
    }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }

    /**
     * Calcula los disponibles en tiempo real.
     * @return Cantidad física disponible para préstamo.
     */
    public int getDisponibles() {
        return cantidadTotal - cantidadPrestada;
    }

    /**
     * Intenta prestar el libro si hay stock.
     * @return true si la operación fue exitosa.
     */
    public boolean prestar() {
        if (getDisponibles() > 0) {
            cantidadPrestada++;
            return true;
        }
        return false;
    }

    public void devolver() {
        if (cantidadPrestada > 0) cantidadPrestada--;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + " | Título: " + titulo + 
               " | Stock: " + getDisponibles() + "/" + cantidadTotal;
    }
}