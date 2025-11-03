package clinicadental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelPacientes extends JPanel {

    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JTextField tfNombre, tfEdad, tfEps, tfTel;
    private final JButton btnAgregar, btnEliminar;

    public PanelPacientes() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 153, 153));
        JLabel titulo = new JLabel("Gestión de Pacientes", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.add(titulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        String[] cols = {"ID", "Nombre", "Edad", "EPS", "Teléfono"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de Pacientes"));
        add(scroll, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        tfNombre = new JTextField();
        tfEdad = new JTextField();
        tfEps = new JTextField();
        tfTel = new JTextField();

        btnAgregar = new JButton("Registrar Paciente");
        btnAgregar.setBackground(new Color(0, 153, 153));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnEliminar = new JButton("Eliminar Paciente");
        btnEliminar.setBackground(new Color(200, 50, 50));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(tfNombre, gbc);
        gbc.gridx = 2; gbc.gridy = 0;
        formPanel.add(new JLabel("Edad:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0;
        formPanel.add(tfEdad, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("EPS:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(tfEps, gbc);
        gbc.gridx = 2; gbc.gridy = 1;
        formPanel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1;
        formPanel.add(tfTel, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        formPanel.add(btnAgregar, gbc);
        gbc.gridx = 2; gbc.gridy = 2; gbc.gridwidth = 2;
        formPanel.add(btnEliminar, gbc);

        add(formPanel, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> registrarPaciente());
        btnEliminar.addActionListener(e -> eliminarPaciente());

        if (DataStore.usuarioActual == null || DataStore.usuarioActual.getRol() != Rol.ADMIN) {
            btnEliminar.setEnabled(false);
            btnEliminar.setToolTipText("Solo disponible para el administrador");
        }

        cargarPacientes();
    }

    private void registrarPaciente() {
        String nombre = tfNombre.getText().trim();
        String edadTxt = tfEdad.getText().trim();
        String eps = tfEps.getText().trim();
        String tel = tfTel.getText().trim();

        if (nombre.isEmpty() || edadTxt.isEmpty() || eps.isEmpty() || tel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int edad;
        try {
            edad = Integer.parseInt(edadTxt);
            if (edad <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Edad inválida. Ingrese un número mayor que cero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String id = DataStore.generarIdPaciente();
        Paciente p = new Paciente(id, nombre, edad, eps, tel);
        DataStore.pacientes.add(p);
        cargarPacientes();

        tfNombre.setText(""); tfEdad.setText(""); tfEps.setText(""); tfTel.setText("");
        JOptionPane.showMessageDialog(this, "Paciente registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarPaciente() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente para eliminar.", "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) modelo.getValueAt(fila, 0);
        int conf = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar al paciente " + id + "?\nSe eliminarán también sus citas asociadas.", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        DataStore.citas.removeIf(c -> c.getPaciente() != null && id.equals(c.getPaciente().getId()));
        DataStore.pacientes.removeIf(p -> id.equals(p.getId()));
        cargarPacientes();
        JOptionPane.showMessageDialog(this, "Paciente eliminado correctamente.", "Eliminado", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cargarPacientes() {
        modelo.setRowCount(0);
        List<Paciente> lista = DataStore.pacientes;
        for (Paciente p : lista) {
            modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getEdad(), p.getEps(), p.getTelefono()});
        }
    }
}
