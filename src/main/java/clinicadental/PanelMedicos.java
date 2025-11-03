package clinicadental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelMedicos extends JPanel {

    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JComboBox<String> filtro;

    public PanelMedicos() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel enc = new JPanel(new BorderLayout());
        enc.setBackground(new Color(0,153,153));
        enc.setPreferredSize(new Dimension(0,80));
        JLabel titulo = new JLabel("Médicos", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        enc.add(titulo, BorderLayout.CENTER);
        add(enc, BorderLayout.NORTH);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        top.add(new JLabel("Especialidad:"));
        filtro = new JComboBox<>(new String[] {"Todas", "Odontología general", "Ortodoncia", "Endodoncia", "Cirugía oral"});
        top.add(filtro);

        JButton btnAgregar = new JButton("Agregar médico");
        btnAgregar.setBackground(new Color(0,153,153));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);
        btnAgregar.addActionListener(e -> abrirDialogAgregar());
        top.add(btnAgregar);

        if (DataStore.usuarioActual == null || DataStore.usuarioActual.getRol() != Rol.ADMIN) {
            btnAgregar.setVisible(false);
        }

        add(top, BorderLayout.SOUTH);

        String[] cols = {"ID", "Nombre completo", "Especialidad", "Teléfono", "Correo"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override 
            public boolean isCellEditable(int row, int column) { return false; } };
        
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setSelectionBackground(new Color(0,153,153));
        tabla.setSelectionForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        cargarTabla("Todas");

        filtro.addActionListener(e -> cargarTabla((String) filtro.getSelectedItem()));
    }

    private void cargarTabla(String especialidad) {
        modelo.setRowCount(0);
        List<Medico> lista = DataStore.medicos;
        for (Medico m : lista) {
            if ("Todas".equals(especialidad) || m.getEspecialidad().equals(especialidad)) {
                modelo.addRow(new Object[]{ m.getId(), m.getNombre(), m.getEspecialidad(), m.getTelefono(), m.getCorreo() });
            }
        }
    }

    private void abrirDialogAgregar() {
        JTextField tfNombre = new JTextField();
        JComboBox<String> cbEsp = new JComboBox<>(new String[] {"Odontología general","Ortodoncia","Endodoncia","Cirugía oral"});
        JTextField tfTel = new JTextField();
        JTextField tfCorreo = new JTextField();

        Object[] msg = {
            "Nombre completo:", tfNombre,
            "Especialidad:", cbEsp,
            "Teléfono:", tfTel,
            "Correo:", tfCorreo
        };
        int res = JOptionPane.showConfirmDialog(this, msg, "Agregar nuevo médico", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            String nombre = tfNombre.getText().trim();
            String esp = (String) cbEsp.getSelectedItem();
            String tel = tfTel.getText().trim();
            String correo = tfCorreo.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio");
                return;
            }
            int id = DataStore.generarIdMedico();
            Medico m = new Medico(id, nombre, esp, tel, correo);
            DataStore.medicos.add(m);
            cargarTabla((String) filtro.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Médico agregado con ID: " + id);
        }
    }
}

