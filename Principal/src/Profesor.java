import java.util.ArrayList;
import java.util.Scanner;

public class Profesor extends Persona {
    private int salario;
    private String titulos;

    public static ArrayList<Profesor> listaProfesores = new ArrayList<>();

    public Profesor(String nombre, String documento, String fechaNacimiento, int salario, String titulos) {
        super(nombre, documento, fechaNacimiento);
        this.salario = salario;
        this.titulos = titulos;
    }

    public int getSalario() { return salario; }
    public void setSalario(int salario) { this.salario = salario; }

    public String getTitulos() { return titulos; }
    public void setTitulos(String titulos) { this.titulos = titulos; }

    public void dictar() {
        System.out.println(getNombre() + " está dictando clase.");
    }

    public void calificar() {
        System.out.println(getNombre() + " está calificando.");
    }

    public void dormir() {
        System.out.println(getNombre() + " está durmiendo.");
    }

    public static Profesor crearProfesor(Scanner leer) {
        System.out.println("Ingrese datos del profesor:");
        System.out.print("Nombre: ");
        String nombre = leer.nextLine();
        System.out.print("Documento: ");
        String documento = leer.nextLine();
        System.out.print("Fecha de nacimiento: ");
        String fechaNacimiento = leer.nextLine();
        System.out.print("Salario: ");
        int salario = leer.nextInt();
        leer.nextLine(); // Limpiar buffer después de leer int
        System.out.print("Títulos: ");
        String titulos = leer.nextLine();
        return new Profesor(nombre, documento, fechaNacimiento, salario, titulos);
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "nombre='" + getNombre() + '\'' +
                ", documento='" + getDocumento() + '\'' +
                ", fechaNacimiento='" + getFechaNacimiento() + '\'' +
                ", salario=" + salario +
                ", titulos='" + titulos + '\'' +
                '}';
    }
}