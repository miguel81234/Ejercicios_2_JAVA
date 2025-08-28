import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Biblioteca {
    private ArrayList<Libro> libros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<String[]> prestamos = new ArrayList<>(); // [idUsuario, codLibro, fechaInicio, fechaLimite]
    private Scanner sc = new Scanner(System.in);

    public void registrarLibro() {
        libros.add(new Libro());
        System.out.println("Ok: Libro registrado.");
    }

    public void registrarUsuario() {
        usuarios.add(new Usuario());
        System.out.println("Ok: Usuario registrado.");
    }

    public void prestarLibro() {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Código: ");
        String cod = sc.nextLine();
        Usuario u = buscarUsuario(id);
        Libro l = buscarLibro(cod);
        if (u != null && l != null && l.isDisponible() && u.getCantidadPrestamos() < 3) {
            System.out.print("Días de préstamo: ");
            int dias = Integer.parseInt(sc.nextLine());
            u.agregarPrestamo(l);
            prestamos.add(new String[]{id, cod, LocalDate.now().toString(), 
                                      LocalDate.now().plusDays(dias).toString()});
            System.out.println("Ok: Libro prestado.");
        } else {
            System.out.println("No: Error en préstamo.");
        }
    }

    public void devolverLibro() {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Código: ");
        String cod = sc.nextLine();
        Usuario u = buscarUsuario(id);
        Libro l = buscarLibro(cod);
        int idx = buscarPrestamo(id, cod);
        if (u != null && l != null && idx != -1) {
            String[] p = prestamos.get(idx);
            LocalDate limite = LocalDate.parse(p[3]);
            long multa = LocalDate.now().isAfter(limite) ? 
                        ChronoUnit.DAYS.between(limite, LocalDate.now()) * 500 : 0;
            u.devolverLibro(l);
            prestamos.remove(idx);
            System.out.println("Ok: Devuelto. Multa: $" + multa);
        } else {
            System.out.println("No: Error en devolución.");
        }
    }

    public void mostrarLibrosDisponibles() {
        for (Libro l : libros) {
            if (l.isDisponible()) l.mostrarDatos();
        }
    }

    public void mostrarUsuarios() {
        for (Usuario u : usuarios) u.mostrarDatos();
    }

    public void mostrarHistorialPrestamos() {
        for (String[] p : prestamos) {
            System.out.println("U: " + p[0] + " | L: " + p[1] + " | I: " + p[2] + " | F: " + p[3]);
        }
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) {
            if (u.getIdUsuario().equals(id)) return u;
        }
        return null;
    }

    private Libro buscarLibro(String cod) {
        for (Libro l : libros) {
            if (l.getCodigo().equals(cod)) return l;
        }
        return null;
    }

    private int buscarPrestamo(String id, String cod) {
        for (int i = 0; i < prestamos.size(); i++) {
            String[] p = prestamos.get(i);
            if (p[0].equals(id) && p[1].equals(cod)) return i;
        }
        return -1;
    }
}