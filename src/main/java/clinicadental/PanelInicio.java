package clinicadental;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PanelInicio extends JPanel {

    public PanelInicio() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel encabezado = new JPanel();
        encabezado.setBackground(new Color(0,153,153));
        encabezado.setPreferredSize(new Dimension(0,120));
        encabezado.setLayout(new GridBagLayout());
        JLabel titulo = new JLabel("Bienvenido a Clínica Dental");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setForeground(Color.WHITE);
        encabezado.add(titulo);

        add(encabezado, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.anchor = GridBagConstraints.CENTER;

        String usuario = (DataStore.usuarioActual != null) ? DataStore.usuarioActual.getNombre() : "Invitado";
        JLabel lblBienvenida = new JLabel("Usuario: " + usuario);
        lblBienvenida.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblBienvenida.setForeground(new Color(40,40,40));
        gbc.gridy = 0;
        centro.add(lblBienvenida, gbc);

        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy"));
        JLabel lblFecha = new JLabel("Hoy: " + fecha);
        lblFecha.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblFecha.setForeground(new Color(80,80,80));
        gbc.gridy = 1;
        centro.add(lblFecha, gbc);

        add(centro, BorderLayout.CENTER);
    }
}
