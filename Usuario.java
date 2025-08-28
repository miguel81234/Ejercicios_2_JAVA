import java.util.Scanner;

public class Usuario {
    private String nombre, idUsuario;
    private String[] prestados = new String[3];
    private int cantidadPrestamos;
    private Scanner sc = new Scanner(System.in);

    public Usuario() {
        System.out.print("N: ");
        this.nombre = sc.nextLine();
        System.out.print("I: ");
        this.idUsuario = sc.nextLine();
    }

    public Usuario(String nombre, String idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
    }

    public void mostrarDatos() {
        System.out.println("N: " + nombre + " I: " + idUsuario);
        System.out.print("P: ");
        for (String p : prestados) {
            if (p != null) System.out.print(p + " ");
        }
        System.out.println();
    }

    public void agregarPrestamo(Libro libro) {
        if (cantidadPrestamos < 3) {
            prestados[cantidadPrestamos++] = libro.getCodigo();
            libro.marcarPrestado();
        }
    }

    public void devolverLibro(Libro libro) {
        for (int i = 0; i < cantidadPrestamos; i++) {
            if (prestados[i] != null && prestados[i].equals(libro.getCodigo())) {
                prestados[i] = null;
                cantidadPrestamos--;
                libro.marcarDisponible();
                break;
            }
        }
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public int getCantidadPrestamos() {
        return cantidadPrestamos;
    }
}