import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MENÚ BIBLIOTECA =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar libros disponibles");
            System.out.println("6. Mostrar usuarios");
            System.out.println("7. Mostrar historial");
            System.out.println("0. Salir");
            System.out.print(" Opción: ");
            try {
                int opcion = Integer.parseInt(sc.nextLine());
                if (opcion == 0) {
                    System.out.println("Saliendo...");
                    break;
                }
                switch (opcion) {
                    case 1 -> biblioteca.registrarLibro();
                    case 2 -> biblioteca.registrarUsuario();
                    case 3 -> biblioteca.prestarLibro();
                    case 4 -> biblioteca.devolverLibro();
                    case 5 -> biblioteca.mostrarLibrosDisponibles();
                    case 6 -> biblioteca.mostrarUsuarios();
                    case 7 -> biblioteca.mostrarHistorialPrestamos();
                    default -> System.out.println(" Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Entrada no válida.");
            }
        }
        sc.close();
    }
}