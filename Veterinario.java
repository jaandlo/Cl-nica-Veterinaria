public class Veterinario extends Persona {
    private String licencia;
    private String especialidad;
    public Veterinario(String licencia, String especialidad, String nombre, String apellido, String telefono, String email) {
        super(nombre, apellido, telefono, email);
        this.licencia = licencia;
        this.especialidad = especialidad;
    }
    public String getLicencia() { return licencia; }
    public String getEspecialidad() { return especialidad; }
}