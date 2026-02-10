import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        // Datos semilla para pruebas rápidas (Pruebas del sistema)
        biblioteca.registrarLibro("Java Avanzado", "123", 2);
        biblioteca.registrarUsuario("Daniela", "U01");

        while (opcion != 5) {
            System.out.println("\n=== MENU BIBLIOTECA FASE II ===");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Registrar Usuario");
            System.out.println("3. Realizar Préstamo");
            System.out.println("4. Reporte General");
            System.out.println("5. Salir");
            System.out.print("Seleccione: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.print("Titulo: "); String t = scanner.nextLine();
                        System.out.print("ISBN: "); String i = scanner.nextLine();
                        System.out.print("Cantidad: "); int c = Integer.parseInt(scanner.nextLine());
                        biblioteca.registrarLibro(t, i, c);
                        break;
                    case 2:
                        System.out.print("Nombre: "); String n = scanner.nextLine();
                        System.out.print("ID: "); String id = scanner.nextLine();
                        biblioteca.registrarUsuario(n, id);
                        break;
                    case 3:
                        System.out.print("ISBN Libro: "); String isbnP = scanner.nextLine();
                        System.out.print("ID Usuario: "); String idP = scanner.nextLine();
                        biblioteca.realizarPrestamo(isbnP, idP);
                        break;
                    case 4:
                        biblioteca.mostrarEstado();
                        break;
                    case 5:
                        System.out.println("Cerrando sistema...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error de entrada: Ingrese un número válido.");
            }
        }
        scanner.close();
    }
}