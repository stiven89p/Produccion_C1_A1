import java.util.ArrayList;
import java.util.Scanner;

public class Administrativo extends Persona {
    private String cargo;
    private String area;

    public static ArrayList<Administrativo> listaAdministrativos = new ArrayList<>();

    public Administrativo(String nombre, String documento, String fechaNacimiento, String cargo, String area) {
        super(nombre, documento, fechaNacimiento);
        this.cargo = cargo;
        this.area = area;
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public void calcularNota() {
        System.out.println(getNombre() + " está calculando la nota.");
    }

    public static Administrativo crearAdministrativo(Scanner leer) {
        System.out.println("Ingrese datos del administrativo:");
        System.out.print("Nombre: ");
        String nombre = leer.nextLine();
        System.out.print("Documento: ");
        String documento = leer.nextLine();
        System.out.print("Fecha de nacimiento: ");
        String fechaNacimiento = leer.nextLine();
        System.out.print("Cargo: ");
        String cargo = leer.nextLine();
        System.out.print("Área: ");
        String area = leer.nextLine();
        return new Administrativo(nombre, documento, fechaNacimiento, cargo, area);
    }

    @Override
    public String toString() {
        return "Administrativo{" +
                "nombre='" + getNombre() + '\'' +
                ", documento='" + getDocumento() + '\'' +
                ", fechaNacimiento='" + getFechaNacimiento() + '\'' +
                ", cargo='" + cargo + '\'' +
                ", area='" + area + '\'' +
                '}';
    }
}