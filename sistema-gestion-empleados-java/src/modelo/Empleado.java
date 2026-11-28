package modelo;

public abstract class Empleado {
    private String nombre;
    private String apellido;
    private String cedula;
    private int cantidadHijos;

    public Empleado(String nombre, String apellido, String cedula, int cantidadHijos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.cantidadHijos = cantidadHijos;
    }

    // cada tipo de empleado calcula su sueldo de forma distinta
    public abstract double calcularSueldo();

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public int getCantidadHijos() {
        return cantidadHijos;
    }
}