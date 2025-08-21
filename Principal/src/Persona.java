public abstract class Persona {
    private String nombre;
    private String documento;
    private String fechaNacimiento;

    public Persona(String nombre, String documento, String fechaNacimiento) {
        this.nombre = nombre;
        this.documento = documento;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public void caminar() {
        System.out.println(nombre + " está caminando.");
    }

    public void comunicar() {
        System.out.println(nombre + " está comunicando.");
    }
}