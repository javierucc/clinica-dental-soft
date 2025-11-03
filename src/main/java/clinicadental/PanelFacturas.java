package clinicadental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelFacturas extends JPanel {

    public PanelFacturas() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel enc = new JPanel(new BorderLayout());
        enc.setBackground(new Color(0,153,153));
        enc.setPreferredSize(new Dimension(0,80));
        JLabel titulo = new JLabel("Facturas", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        enc.add(titulo, BorderLayout.CENTER);
        add(enc, BorderLayout.NORTH);

        String[] cols = {"Factura ID","Cita ID","Paciente","Médico ID","Fecha","Total","Método"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            @Override 
            public boolean isCellEditable(int r,int c){ return false; } };

        for (Factura f : DataStore.facturas) {
            String paciente = DataStore.citas.stream().filter(c->c.getId().equals(f.getCitaId())).findFirst().map(c->c.getPaciente().getNombre()).orElse("");
            modelo.addRow(new Object[]{ f.getId(), f.getCitaId(), paciente, f.getMedicoId(), f.getFecha(), String.format("%.2f", f.getTotal()), f.getMetodoPago() });
        }

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }
}
