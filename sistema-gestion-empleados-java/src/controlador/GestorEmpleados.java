package controlador;

import modelo.Empleado;

public class GestorEmpleados {
    private Empleado[] lista = new Empleado[100];
    private int total = 0;

    public void guardar(Empleado emp) {
        if (total < lista.length) {
            lista[total] = emp;
            total++;
        }
    }

    // corre los elementos hacia la izquierda para no dejar espacios vacíos
    public void eliminar(int pos) {
        if (pos < 0 || pos >= total) {
            return;
        }
        for (int i = pos; i < total - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[total - 1] = null;
        total--;
    }

    public Empleado[] getLista() {
        return lista;
    }

    public int getTotal() {
        return total;
    }
}