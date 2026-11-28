package vista;

import controlador.GestorEmpleados;
import modelo.Empleado;
import modelo.EmpleadoPermanente;
import modelo.EmpleadoPorHora;
import modelo.EmpleadoTemporal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaGestionEmpleados extends JFrame {
    private GestorEmpleados gestor = new GestorEmpleados();

    private JTextField txtNombre, txtApellido, txtCedula, txtHijos;
    private JTextField txtExtra1, txtExtra2;
    private JLabel lblExtra1, lblExtra2;
    private JComboBox<String> cmbTipo;
    private JButton btnGuardar, btnLimpiar, btnEliminar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VentanaGestionEmpleados() {
        setTitle("Sistema de Gestión de Empleados");
        setSize(850, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel panelCampos = new JPanel(new GridLayout(4, 4, 6, 6));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtCedula = new JTextField();
        txtHijos = new JTextField();
        cmbTipo = new JComboBox<>(new String[]{"Por Hora", "Temporal", "Planta Permanente"});

        lblExtra1 = new JLabel("Horas trabajadas:");
        txtExtra1 = new JTextField();
        lblExtra2 = new JLabel("");
        txtExtra2 = new JTextField();
        txtExtra2.setVisible(false);

        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Apellido:"));
        panelCampos.add(txtApellido);

        panelCampos.add(new JLabel("Cédula:"));
        panelCampos.add(txtCedula);
        panelCampos.add(new JLabel("Cantidad de hijos:"));
        panelCampos.add(txtHijos);

        panelCampos.add(new JLabel("Tipo:"));
        panelCampos.add(cmbTipo);
        panelCampos.add(lblExtra1);
        panelCampos.add(txtExtra1);

        panelCampos.add(lblExtra2);
        panelCampos.add(txtExtra2);
        panelCampos.add(new JLabel(""));
        panelCampos.add(new JLabel(""));

        add(panelCampos, BorderLayout.NORTH);

        String[] cols = {"Tipo", "Nombre", "Apellido", "Cédula", "Hijos", "Extra", "Sueldo (Bs.)"};
        modeloTabla = new DefaultTableModel(cols, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        btnEliminar = new JButton("Eliminar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        actualizarCamposTipo();
        eventos();
    }

    // ajusta las etiquetas según el tipo seleccionado en el combo
    private void actualizarCamposTipo() {
        String tipo = (String) cmbTipo.getSelectedItem();
        txtExtra1.setText("");
        txtExtra2.setText("");

        if ("Por Hora".equals(tipo)) {
            lblExtra1.setText("Horas trabajadas:");
            lblExtra2.setText("");
            txtExtra2.setVisible(false);
        } else if ("Temporal".equals(tipo)) {
            lblExtra1.setText("Fecha ingreso:");
            lblExtra2.setText("Fecha fin contrato:");
            txtExtra2.setVisible(true);
        } else {
            lblExtra1.setText("Antigüedad (años):");
            lblExtra2.setText("");
            txtExtra2.setVisible(false);
        }
        revalidate();
        repaint();
    }

    private void eventos() {
        cmbTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarCamposTipo();
            }
        });

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int resp = JOptionPane.showConfirmDialog(
                        VentanaGestionEmpleados.this,
                        "¿Desea guardar la información?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );
                if (resp != JOptionPane.YES_OPTION) {
                    return;
                }

                try {
                    String nom = txtNombre.getText().trim();
                    String ape = txtApellido.getText().trim();
                   String ced = txtCedula.getText().trim().toUpperCase();
// agrega el prefijo v- si aún no lo tiene AGREGADO
if (!ced.startsWith("V-")) {
    if (ced.startsWith("V")) {
        ced = "V-" + ced.substring(1).trim();
    } else {
        ced = "V-" + ced;
    }
}
                    int hijos = Integer.parseInt(txtHijos.getText().trim());
                    String tipo = (String) cmbTipo.getSelectedItem();
                    Empleado nuevo;

                    if ("Por Hora".equals(tipo)) {
                        int horas = Integer.parseInt(txtExtra1.getText().trim());
                        nuevo = new EmpleadoPorHora(nom, ape, ced, hijos, horas);
                    } else if ("Temporal".equals(tipo)) {
                        String ing = txtExtra1.getText().trim();
                        String fin = txtExtra2.getText().trim();
                        nuevo = new EmpleadoTemporal(nom, ape, ced, hijos, ing, fin);
                    } else {
                        int ant = Integer.parseInt(txtExtra1.getText().trim());
                        nuevo = new EmpleadoPermanente(nom, ape, ced, hijos, ant);
                    }

                    gestor.guardar(nuevo);
                    refrescarTabla();
                    limpiarCampos();
                    JOptionPane.showMessageDialog(VentanaGestionEmpleados.this, "Datos almacenados correctamente.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaGestionEmpleados.this, "Revisa los datos ingresados.");
                }
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int resp = JOptionPane.showConfirmDialog(
                        VentanaGestionEmpleados.this,
                        "¿Está seguro de limpiar los datos?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );
                if (resp == JOptionPane.YES_OPTION) {
                    limpiarCampos();
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    gestor.eliminar(fila);
                    refrescarTabla();
                }
            }
        });
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtHijos.setText("");
        cmbTipo.setSelectedIndex(0);
        actualizarCamposTipo();
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        Empleado[] arr = gestor.getLista();
        int cant = gestor.getTotal();

        for (int i = 0; i < cant; i++) {
            Empleado emp = arr[i];
            String tipo = "";
            String extra = "";

            if (emp instanceof EmpleadoPorHora) {
                tipo = "Por Hora";
                extra = "Horas: " + ((EmpleadoPorHora) emp).getHorasTrabajadas();
            } else if (emp instanceof EmpleadoTemporal) {
                tipo = "Temporal";
                EmpleadoTemporal t = (EmpleadoTemporal) emp;
                extra = t.getFechaIngreso() + " - " + t.getFechaFinContrato();
            } else if (emp instanceof EmpleadoPermanente) {
                tipo = "Planta Permanente";
                extra = "Antigüedad: " + ((EmpleadoPermanente) emp).getAntiguedad() + " años";
            }

            modeloTabla.addRow(new Object[]{
                    tipo,
                    emp.getNombre(),
                    emp.getApellido(),
                    emp.getCedula(),
                    emp.getCantidadHijos(),
                    extra,
                    emp.calcularSueldo()
            });
        }
    }

    public static void main(String[] args) {
        new VentanaGestionEmpleados().setVisible(true);
    }
}