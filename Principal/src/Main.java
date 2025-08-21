import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Menú Estudiante");
            System.out.println("2. Menú Profesor");
            System.out.println("3. Menú Administrativo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {
                case 1:
                    menuEstudiante(leer);
                    break;
                case 2:
                    menuProfesor(leer);
                    break;
                case 3:
                    menuAdministrativo(leer);
                    break;
                case 4:
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        leer.close();
    }

    public static void menuEstudiante(Scanner leer) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Estudiante ---");
            System.out.println("1. Crear Estudiante");
            System.out.println("2. Mostrar Estudiantes");
            System.out.println("3. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {
                case 1:
                    Estudiante estudiante = Estudiante.crearEstudiante(leer);
                    Estudiante.listaEstudiantes.add(estudiante);
                    System.out.println("\nEstudiante creado:");
                    System.out.println(estudiante);
                    break;
                case 2:
                    System.out.println("\n--- Lista de Estudiantes ---");
                    for (Estudiante e : Estudiante.listaEstudiantes) {
                        System.out.println(e);
                    }
                    break;
                case 3:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public static void menuProfesor(Scanner leer) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Profesor ---");
            System.out.println("1. Crear Profesor");
            System.out.println("2. Mostrar Profesores");
            System.out.println("3. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {
                case 1:
                    Profesor profesor = Profesor.crearProfesor(leer);
                    Profesor.listaProfesores.add(profesor);
                    System.out.println("\nProfesor creado:");
                    System.out.println(profesor);
                    break;
                case 2:
                    System.out.println("\n--- Lista de Profesores ---");
                    for (Profesor p : Profesor.listaProfesores) {
                        System.out.println(p);
                    }
                    break;
                case 3:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public static void menuAdministrativo(Scanner leer) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Administrativo ---");
            System.out.println("1. Crear Administrativo");
            System.out.println("2. Mostrar Administrativos");
            System.out.println("3. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {
                case 1:
                    Administrativo administrativo = Administrativo.crearAdministrativo(leer);
                    Administrativo.listaAdministrativos.add(administrativo);
                    System.out.println("\nAdministrativo creado:");
                    System.out.println(administrativo);
                    break;
                case 2:
                    System.out.println("\n--- Lista de Administrativos ---");
                    for (Administrativo a : Administrativo.listaAdministrativos) {
                        System.out.println(a);
                    }
                    break;
                case 3:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
