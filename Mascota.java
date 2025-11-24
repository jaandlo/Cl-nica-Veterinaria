//Sistema diseñado para gestionar las operaciones de una clínica veterinaria, permitiendo la
//reserva de citas médicas, consulta de servicios y administración de historiales de mascotas.
//Desarrollado bajo los principios de la Programación Orientada a Objetos (POO), priorizando
//la modularidad, reutilización y claridad del código.

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String historialMedico;

    public Mascota(String nombre, String especie, String raza, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.historialMedico = "";
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    public String getHistorialMedico() {
        return historialMedico;
    }

    public void agregarHistorialMedico(String entrada) {
        this.historialMedico += entrada + "\n";
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", edad=" + edad +
                '}';
    }
}