/**
 * Clase abstracta que representa a una persona genérica en el sistema.
 * Aplica el concepto de Abstracción y Encapsulamiento.
 */
public abstract class Persona {
    // Atributos protegidos para permitir acceso en clases hijas (Herencia)
    protected String nombre;
    protected String id;

    public Persona(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    // Getters para encapsulamiento
    public String getNombre() { return nombre; }
    public String getId() { return id; }

    /**
     * Método abstracto que obliga a las clases hijas a definir su comportamiento.
     * Demostración de Polimorfismo.
     */
    public abstract void mostrarRol();

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre;
    }
}