import java.util.ArrayList;
import java.util.Scanner;

public class Estudiante extends Persona {
    private String codigo;
    private double nota;

    public static ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();

    public Estudiante(String nombre, String documento, String fechaNacimiento, String codigo, double nota) {
        super(nombre, documento, fechaNacimiento);
        this.codigo = codigo;
        this.nota = nota;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public void dormir() {
        System.out.println(getNombre() + " está durmiendo.");
    }

    public void estudiar() {
        System.out.println(getNombre() + " está estudiando.");
    }

    public static Estudiante crearEstudiante(Scanner leer) {
        System.out.println("Ingrese datos del estudiante:");
        System.out.print("Nombre: ");
        String nombre = leer.nextLine();
        System.out.print("Documento: ");
        String documento = leer.nextLine();
        System.out.print("Fecha de nacimiento: ");
        String fechaNacimiento = leer.nextLine();
        System.out.print("Código: ");
        String codigo = leer.nextLine();
        System.out.print("Nota: ");
        double nota = leer.nextDouble();
        leer.nextLine(); // Limpiar buffer después de leer double
        return new Estudiante(nombre, documento, fechaNacimiento, codigo, nota);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + getNombre() + '\'' +
                ", documento='" + getDocumento() + '\'' +
                ", fechaNacimiento='" + getFechaNacimiento() + '\'' +
                ", codigo='" + codigo + '\'' +
                ", nota=" + nota +
                '}';
    }
}