import java.util.ArrayList;
import java.util.List;

/**
 * Clase controladora del sistema (Fachada).
 * Gestiona las colecciones y aplica las reglas de negocio.
 */
public class Biblioteca {
    private List<Libro> catalogoLibros;
    // USO DE POLIMORFISMO: La lista guarda 'Persona', no solo 'Usuario'
    private List<Persona> registroPersonas; 
    private List<Prestamo> historialPrestamos;

    public Biblioteca() {
        this.catalogoLibros = new ArrayList<>();
        this.registroPersonas = new ArrayList<>();
        this.historialPrestamos = new ArrayList<>();
    }

    // --- MÉTODOS DE REGISTRO ---
    public void registrarLibro(String titulo, String isbn, int cantidad) {
        catalogoLibros.add(new Libro(titulo, isbn, cantidad));
        System.out.println(">> Libro registrado en catálogo.");
    }

    public void registrarUsuario(String nombre, String id) {
        // Se crea como Usuario, pero se guarda en lista de Personas (Polimorfismo implícito)
        registroPersonas.add(new Usuario(nombre, id));
        System.out.println(">> Usuario registrado en sistema.");
    }

    // --- BÚSQUEDAS (Uso de bucles y estructuras de control) ---
    public Libro buscarLibro(String isbn) {
        for (Libro l : catalogoLibros) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) return l;
        }
        return null;
    }

    public Persona buscarPersona(String id) {
        for (Persona p : registroPersonas) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    // --- LÓGICA CORE (Aquí se cumple el criterio de Conversión de Objetos) ---
    public void realizarPrestamo(String isbn, String idUsuario) {
        Libro libro = buscarLibro(isbn);
        Persona persona = buscarPersona(idUsuario);

        // 1. Validar existencia
        if (libro == null || persona == null) {
            System.out.println("Error: Datos no encontrados.");
            return;
        }

        // 2. CONVERSIÓN DE OBJETOS (CASTING) - Requisito de Rúbrica
        // Verificamos si la 'Persona' es realmente una instancia de 'Usuario'
        if (persona instanceof Usuario) {
            Usuario usuario = (Usuario) persona; // <--- AQUÍ OCURRE EL CASTING EXPLICITO

            // 3. Validaciones de negocio
            if (!usuario.puedePedirLibro()) {
                System.out.println("ALERTA: El usuario ha alcanzado su límite de préstamos.");
                return;
            }
            if (libro.getDisponibles() <= 0) {
                System.out.println("ALERTA: No hay stock disponible del libro.");
                return;
            }

            // 4. Ejecutar transacción
            if (libro.prestar()) {
                usuario.incrementarPrestamos();
                historialPrestamos.add(new Prestamo(libro, usuario));
                System.out.println("ÉXITO: Préstamo generado correctamente.");
            }
        } else {
            System.out.println("Error: Esta persona no tiene permisos de Usuario.");
        }
    }

    public void mostrarEstado() {
        System.out.println("\n--- ESTADO DEL SISTEMA ---");
        System.out.println("Inventario de Libros:");
        for (Libro l : catalogoLibros) System.out.println("  * " + l);

        System.out.println("\nPadron de Personas:");
        for (Persona p : registroPersonas) {
            // Polimorfismo: Java decide qué 'toString' usar y ejecuta mostrarRol()
            p.mostrarRol(); 
            System.out.println(p.toString());
        }

        System.out.println("\nHistorial de Préstamos:");
        for (Prestamo prestamo : historialPrestamos) {
            System.out.println("  -> " + prestamo);
        }
        System.out.println("--------------------------\n");
    }
}