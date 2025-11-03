package clinicadental;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final JPanel panelLateral;
    private final JPanel panelCentral;
    private final CardLayout cardLayout;

    public VentanaPrincipal() {
        setTitle("Clínica Dental - Sistema de Gestión Dental");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel superior = new JPanel(new BorderLayout());
        superior.setBackground(new Color(0,153,153));
        superior.setPreferredSize(new Dimension(0,60));
        JLabel titulo = new JLabel("Clínica Dental - Sistema de Gestión Dental");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(0,12,0,0));
        superior.add(titulo, BorderLayout.WEST);

        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.setBackground(new Color(0,120,120));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.addActionListener(e -> volverLogin());
        superior.add(btnCerrarSesion, BorderLayout.EAST);

        add(superior, BorderLayout.NORTH);

        panelLateral = new JPanel();
        panelLateral.setBackground(new Color(0,153,153));
        panelLateral.setPreferredSize(new Dimension(220,0));
        panelLateral.setLayout(new GridLayout(0,1,0,8));
        panelLateral.setBorder(BorderFactory.createEmptyBorder(12,8,12,8));

        addBotonLateral("Inicio", "inicio");
        addBotonLateral("Médicos", "medicos");
        addBotonLateral("Pacientes", "pacientes");
        addBotonLateral("Citas", "citas");
        addBotonLateral("Facturas", "facturas");
        if (DataStore.usuarioActual != null && DataStore.usuarioActual.getRol() == Rol.ADMIN) addBotonLateral("Ingresos", "reportes");
        add(panelLateral, BorderLayout.WEST);

        cardLayout = new CardLayout();
        panelCentral = new JPanel(cardLayout);

        panelCentral.add(new PanelInicio(), "inicio");
        panelCentral.add(new PanelMedicos(), "medicos");
        panelCentral.add(new PanelPacientes(), "pacientes");
        panelCentral.add(new PanelCitas(), "citas");
        panelCentral.add(new PanelFacturas(), "facturas");
        panelCentral.add(new PanelReportes(), "reportes");

        add(panelCentral, BorderLayout.CENTER);

        if (DataStore.usuarioActual != null && DataStore.usuarioActual.getRol() == Rol.EMPLEADO) {
            for (Component c : panelLateral.getComponents()) {
                if (c instanceof JButton) {
                    JButton b = (JButton) c;
                    if ("Médicos".equals(b.getText()) || "Ingresos".equals(b.getText())) {
                        b.setEnabled(false);
                    }
                }
            }
        }

        cardLayout.show(panelCentral, "inicio");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void addBotonLateral(String texto, String card) {
        JButton b = new JButton(texto);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(new Color(0,153,153));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.addActionListener(e -> cardLayout.show(panelCentral, card));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { b.setBackground(new Color(0,180,180)); }
            public void mouseExited(java.awt.event.MouseEvent evt) { b.setBackground(new Color(0,153,153)); }
        });
        panelLateral.add(b);
    }

    private void volverLogin() {
        DataStore.usuarioActual = null;
        Login login = new Login();
        login.setExtendedState(JFrame.MAXIMIZED_BOTH);
        login.setVisible(true);
        this.dispose();
    }
}
