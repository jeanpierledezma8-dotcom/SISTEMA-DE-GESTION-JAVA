package modelo;

public class EmpleadoTemporal extends Empleado {
    private String fechaIngreso;
    private String fechaFinContrato;

    public EmpleadoTemporal(String nombre, String apellido, String cedula, int cantidadHijos, String fechaIngreso, String fechaFinContrato) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.fechaIngreso = fechaIngreso;
        this.fechaFinContrato = fechaFinContrato;
    }

    @Override
    public double calcularSueldo() {
        return 18000 + (getCantidadHijos() * 1000);
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public String getFechaFinContrato() {
        return fechaFinContrato;
    }
}