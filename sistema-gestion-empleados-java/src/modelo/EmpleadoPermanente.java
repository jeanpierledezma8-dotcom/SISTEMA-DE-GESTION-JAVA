package modelo;

public class EmpleadoPermanente extends Empleado {
    private int antiguedad;

    public EmpleadoPermanente(String nombre, String apellido, String cedula, int cantidadHijos, int antiguedad) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.antiguedad = antiguedad;
    }

    @Override
    public double calcularSueldo() {
        return 20000 + (getCantidadHijos() * 1000) + (antiguedad * 1000);
    }

    public int getAntiguedad() {
        return antiguedad;
    }
}