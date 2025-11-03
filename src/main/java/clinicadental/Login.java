package clinicadental;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private final JTextField campoUsuario;
    private final JPasswordField campoContrasena;
    private final JLabel mensajeError;

    public Login() {
        setTitle("Clínica Dental - Inicio de sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        DataStore.init(); 
        setLayout(new BorderLayout());

        
        JPanel panelIzq = new JPanel();
        panelIzq.setBackground(new Color(0,153,153));
        panelIzq.setPreferredSize(new Dimension(420,0));
        panelIzq.setLayout(new GridBagLayout());
        JLabel titulo = new JLabel("<html><center>Clínica<br>Dental</center></html>");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titulo.setForeground(Color.WHITE);
        panelIzq.add(titulo);

       
        JPanel panelDer = new JPanel(new GridBagLayout());
        panelDer.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        campoUsuario = new JTextField(15);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        campoContrasena = new JPasswordField(15);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(new Color(0,153,153));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);

        mensajeError = new JLabel("", SwingConstants.CENTER);
        mensajeError.setForeground(Color.RED);

        gbc.gridx = 0; gbc.gridy = 0;
        panelDer.add(lblUser, gbc);
        gbc.gridy = 1;
        panelDer.add(campoUsuario, gbc);
        gbc.gridy = 2;
        panelDer.add(lblPass, gbc);
        gbc.gridy = 3;
        panelDer.add(campoContrasena, gbc);
        gbc.gridy = 4;
        panelDer.add(btnEntrar, gbc);
        gbc.gridy = 5;
        panelDer.add(mensajeError, gbc);

        btnEntrar.addActionListener(e -> autenticar());

        add(panelIzq, BorderLayout.WEST);
        add(panelDer, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void autenticar() {
        String user = campoUsuario.getText().trim();
        String pass = new String(campoContrasena.getPassword());

        for (Usuario u : DataStore.usuarios) {
            if (u.getUsername().equals(user) && u.getPassword().equals(pass)) {
                DataStore.usuarioActual = u;
                VentanaPrincipal vp = new VentanaPrincipal();
                vp.setExtendedState(JFrame.MAXIMIZED_BOTH);
                vp.setVisible(true);
                this.dispose();
                return;
            }
        }
        mensajeError.setText("Usuario o contraseña incorrectos");
    }
}
