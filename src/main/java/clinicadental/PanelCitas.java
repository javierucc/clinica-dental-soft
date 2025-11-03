package clinicadental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class PanelCitas extends JPanel {

    private final DefaultTableModel modelo;
    private final JTable tabla;

    private final JComboBox<Paciente> cbPacientes;
    private final JComboBox<String> cbTipo;
    private final JComboBox<String> cbEspecialidad;
    private final JComboBox<Medico> cbMedicos;
    private final JTextField tfFecha;
    private final JComboBox<String> cbHora;

    public PanelCitas() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel enc = new JPanel(new BorderLayout());
        enc.setBackground(new Color(0,153,153));
        enc.setPreferredSize(new Dimension(0,80));
        JLabel titulo = new JLabel("Citas", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        enc.add(titulo, BorderLayout.CENTER);
        add(enc, BorderLayout.NORTH);

        JPanel formTop = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        formTop.setBackground(Color.WHITE);

        cbPacientes = new JComboBox<>();
        cbTipo = new JComboBox<>(new String[] {"Consulta general","Revisión","Limpieza dental","Empaste","Extracción","Ortodoncia","Endodoncia"});
        cbEspecialidad = new JComboBox<>();
        cbMedicos = new JComboBox<>();
        cbTipo.setSelectedIndex(0);

        formTop.add(new JLabel("Paciente:")); formTop.add(cbPacientes);
        formTop.add(new JLabel("Tipo:")); formTop.add(cbTipo);
        formTop.add(new JLabel("Especialidad:")); formTop.add(cbEspecialidad);
        formTop.add(new JLabel("Médico:")); formTop.add(cbMedicos);

        add(formTop, BorderLayout.NORTH);

        JPanel formBottom = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        formBottom.setBackground(Color.WHITE);

        tfFecha = new JTextField(LocalDate.now().toString(),10);
        cbHora = new JComboBox<>();
        for (int h=8; h<=17; h++) { cbHora.addItem(String.format("%02d:00",h)); cbHora.addItem(String.format("%02d:30",h)); }
        cbHora.addItem("18:00");

        formBottom.add(new JLabel("Fecha (YYYY-MM-DD):")); formBottom.add(tfFecha);
        formBottom.add(new JLabel("Hora:")); formBottom.add(cbHora);

        JButton btnAgendar = new JButton("Agendar cita");
        btnAgendar.setBackground(new Color(0,153,153));
        btnAgendar.setForeground(Color.WHITE);

        JButton btnReprogramar = new JButton("Reprogramar fecha/hora");
        btnReprogramar.setBackground(new Color(255,200,0));
        btnReprogramar.setForeground(Color.BLACK);

        JButton btnEliminar = new JButton("Eliminar cita");
        btnEliminar.setBackground(new Color(220,60,60));
        btnEliminar.setForeground(Color.WHITE);

        JButton btnFinalizar = new JButton("Finalizar cita");
        btnFinalizar.setBackground(new Color(0,120,120));
        btnFinalizar.setForeground(Color.WHITE);

        formBottom.add(btnAgendar); formBottom.add(btnReprogramar); formBottom.add(btnEliminar); formBottom.add(btnFinalizar);

        add(formBottom, BorderLayout.CENTER);

        String[] cols = {"ID","Paciente","Especialidad","Médico","Tipo","Fecha","Hora","Realizada","Método","Factura"};
        modelo = new DefaultTableModel(cols,0) {
            @Override public boolean isCellEditable(int r,int c){ return false; }
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.SOUTH);

        cargarListas();
        actualizarEspecialidadesPorTipo((String) cbTipo.getSelectedItem());
        cargarTabla();

        cbTipo.addActionListener(e -> actualizarEspecialidadesPorTipo((String) cbTipo.getSelectedItem()));
        cbEspecialidad.addActionListener(e -> filtrarMedicosPorEspecialidad());

        btnAgendar.addActionListener(e -> agendar());
        btnReprogramar.addActionListener(e -> reprogramarFechaHora());
        btnEliminar.addActionListener(e -> eliminar());
        btnFinalizar.addActionListener(e -> finalizarSeleccionada());

        this.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0 && this.isShowing()) {
                SwingUtilities.invokeLater(() -> { cargarListas(); cargarTabla(); });
            }
        });
    }

    private void cargarListas() {
        cbPacientes.removeAllItems();
        for (Paciente p : DataStore.pacientes) cbPacientes.addItem(p);
        actualizarEspecialidadesPorTipo((String) cbTipo.getSelectedItem());
    }

    private void actualizarEspecialidadesPorTipo(String tipo) {
        cbEspecialidad.removeAllItems();
        if (tipo == null) return;
        switch (tipo) {
            case "Limpieza dental":
                cbEspecialidad.addItem("Odontología general");
                break;
            case "Ortodoncia":
                cbEspecialidad.addItem("Ortodoncia");
                break;
            case "Endodoncia":
                cbEspecialidad.addItem("Endodoncia");
                break;
            case "Extracción":
                cbEspecialidad.addItem("Cirugía oral");
                cbEspecialidad.addItem("Odontología general");
                break;
            case "Revisión":
                cbEspecialidad.addItem("Odontología general");
                cbEspecialidad.addItem("Ortodoncia");
                break;
            case "Empaste":
                cbEspecialidad.addItem("Odontología general");
                cbEspecialidad.addItem("Endodoncia");
                break;
            default:
                cbEspecialidad.addItem("Odontología general");
        }
        filtrarMedicosPorEspecialidad();
    }

    private void filtrarMedicosPorEspecialidad() {
        String esp = (String) cbEspecialidad.getSelectedItem();
        cbMedicos.removeAllItems();
        if (esp == null) return;
        for (Medico m : DataStore.medicos) {
            if (m.getEspecialidad().equals(esp)) cbMedicos.addItem(m);
        }
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Cita c : DataStore.citas) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getPaciente().getNombre(),
                    c.getEspecialidad(),
                    c.getMedico() != null ? c.getMedico().getNombre() : "",
                    c.getTipo(),
                    c.getFecha(),
                    c.getHora(),
                    c.isRealizada() ? "Sí" : "No",
                    c.getMetodoPago() != null ? c.getMetodoPago() : "",
                    c.getFactura() != null ? c.getFactura().getId() : ""
            });
        }
    }

    private void agendar() {
        Paciente p = (Paciente) cbPacientes.getSelectedItem();
        String tipo = (String) cbTipo.getSelectedItem();
        String esp = (String) cbEspecialidad.getSelectedItem();
        Medico m = (Medico) cbMedicos.getSelectedItem();
        String fecha = tfFecha.getText().trim();
        String hora = (String) cbHora.getSelectedItem();

        if (p==null || tipo==null || esp==null || m==null || fecha.isEmpty() || hora==null) {
            JOptionPane.showMessageDialog(this, "Complete paciente, tipo, especialidad, médico, fecha y hora.");
            return;
        }

        try { LocalDate.parse(fecha); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this, "Fecha inválida (YYYY-MM-DD)."); return; }

        if (LocalDate.parse(fecha).isBefore(LocalDate.now())) { JOptionPane.showMessageDialog(this, "No se pueden agendar citas en el pasado."); return; }

        boolean dup = DataStore.citas.stream().anyMatch(c -> c.getFecha().equals(fecha) && c.getHora().equals(hora)
                && c.getMedico() != null && m != null && c.getMedico().getId() == m.getId());
        if (dup) { JOptionPane.showMessageDialog(this, "Ya existe una cita para ese médico en esa fecha y hora."); return; }

        String id = DataStore.generarIdCita();
        Cita c = new Cita(id, p, esp, m, tipo, fecha, hora, false, null);
        DataStore.citas.add(c);
        cargarTabla();
        JOptionPane.showMessageDialog(this, "Cita agendada: " + id);
    }

    private void reprogramarFechaHora() {
        int r = tabla.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita para reprogramar.");
            return;
        }

        String cid = (String) modelo.getValueAt(r, 0);
        Cita sel = DataStore.citas.stream().filter(c -> c.getId().equals(cid)).findFirst().orElse(null);
        if (sel == null) return;

        if (sel.isRealizada()) {
            JOptionPane.showMessageDialog(this, "No se puede reprogramar una cita ya finalizada.");
            return;
        }

        String nuevaFecha = tfFecha.getText().trim();
        String nuevaHora = (String) cbHora.getSelectedItem();

        if (nuevaFecha.isEmpty() || nuevaHora == null) {
            JOptionPane.showMessageDialog(this, "Complete la nueva fecha y hora en el formulario.");
            return;
        }

        try { LocalDate.parse(nuevaFecha); } catch (DateTimeParseException ex) { JOptionPane.showMessageDialog(this, "Fecha inválida (YYYY-MM-DD)."); return; }

        if (LocalDate.parse(nuevaFecha).isBefore(LocalDate.now())) {
            JOptionPane.showMessageDialog(this, "No se pueden poner fechas en el pasado.");
            return;
        }

        Medico medicoActual = sel.getMedico();
        
        boolean conflicto = DataStore.citas.stream()
                .filter(c -> !c.getId().equals(sel.getId()))
                .anyMatch(c -> c.getMedico() != null && medicoActual != null
                        && c.getMedico().getId() == medicoActual.getId()
                        && c.getFecha().equals(nuevaFecha)
                        && c.getHora().equals(nuevaHora));
        if (conflicto) {
            JOptionPane.showMessageDialog(this, "Conflicto: ya existe otra cita para ese médico en la nueva fecha y hora.");
            return;
        }

        Factura facturaExistente = sel.getFactura();
        boolean realizada = sel.isRealizada();
        String metodoPago = sel.getMetodoPago();
        Paciente paciente = sel.getPaciente();
        String tipo = sel.getTipo();
        String especialidad = sel.getEspecialidad();
        Medico medico = sel.getMedico();
        String id = sel.getId();

        DataStore.citas.removeIf(c -> c.getId().equals(id));
        Cita nueva = new Cita(id, paciente, especialidad, medico, tipo, nuevaFecha, nuevaHora, realizada, metodoPago);
        nueva.setFactura(facturaExistente);
        DataStore.citas.add(nueva);

        DataStore.notifyChangeListeners();

        cargarTabla();
        JOptionPane.showMessageDialog(this, "Cita reprogramada a " + nuevaFecha + " " + nuevaHora + ".");
    }

    private void eliminar() {
        int r = tabla.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this, "Seleccione una cita para eliminar."); return; }
        String cid = (String) modelo.getValueAt(r,0);
        Cita sel = DataStore.citas.stream().filter(c->c.getId().equals(cid)).findFirst().orElse(null);
        if (sel == null) return;
        if (sel.isRealizada()) { JOptionPane.showMessageDialog(this, "No se puede eliminar una cita finalizada."); return; }
        int conf = JOptionPane.showConfirmDialog(this, "¿Eliminar cita " + cid + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;
        DataStore.citas.removeIf(c -> c.getId().equals(cid));
        // eliminar factura asociada si existía
        DataStore.facturas.removeIf(f -> f.getCitaId().equals(cid));
        DataStore.notifyChangeListeners();
        cargarTabla();
        JOptionPane.showMessageDialog(this, "Cita eliminada.");
    }

    private double precioPorTipo(String tipo) {
        return switch (tipo) {
            case "Limpieza dental" -> 50000.0;
            case "Ortodoncia" -> 120000.0;
            case "Endodoncia" -> 150000.0;
            case "Extracción" -> 80000.0;
            case "Revisión" -> 30000.0;
            case "Consulta general" -> 40000.0;
            case "Empaste" -> 70000.0;
            default -> 50000.0;
        };
    }

    private void finalizarSeleccionada() {
        int r = tabla.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this, "Seleccione una cita para finalizar."); return; }
        String cid = (String) modelo.getValueAt(r, 0);
        Cita sel = DataStore.citas.stream().filter(c -> c.getId().equals(cid)).findFirst().orElse(null);
        if (sel == null) return;
        if (sel.isRealizada()) { JOptionPane.showMessageDialog(this, "La cita ya está finalizada."); return; }

        String[] opciones = {"Efectivo","Tarjeta"};
        String metodo = (String) JOptionPane.showInputDialog(this, "Seleccione método de pago:", "Método", JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (metodo == null || metodo.isEmpty()) { JOptionPane.showMessageDialog(this, "Operación cancelada."); return; }

        sel.setRealizada(true);
        sel.setMetodoPago(metodo);

        String fid = DataStore.generarIdFactura();
        double total = precioPorTipo(sel.getTipo());
        Factura f = new Factura(fid, sel.getMedico() != null ? sel.getMedico().getId() : -1, sel.getId(), total, sel.getFecha(), metodo);
        DataStore.facturas.add(f);
        sel.setFactura(f);

        DataStore.notifyChangeListeners();

        cargarTabla();
        JOptionPane.showMessageDialog(this, "Cita finalizada. Factura: " + fid);
    }
}
