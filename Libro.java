import java.util.Scanner;

public class Libro {
    private String titulo, autor, codigo;
    private boolean disponible;
    private Scanner sc = new Scanner(System.in);

    public Libro() {
        System.out.print("T: ");
        this.titulo = sc.nextLine();
        System.out.print("A: ");
        this.autor = sc.nextLine();
        System.out.print("C: ");
        this.codigo = sc.nextLine();
        this.disponible = true;
    }

    public void mostrarDatos() {
        System.out.println(titulo + "|" + autor + "|" + codigo + "|" + (disponible ? "S" : "N"));
    }

    public void marcarPrestado() {
        disponible = false;
    }

    public void marcarDisponible() {
        disponible = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isDisponible() {
        return disponible;
    }
}