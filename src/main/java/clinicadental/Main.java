package clinicadental;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.put("control", new Color(240, 248, 248));
            UIManager.put("nimbusSelectionBackground", new Color(0, 153, 153));
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            System.out.println("No se pudo aplicar Nimbus: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            Login login = new Login();
            login.setVisible(true);
            login.setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);
        });
    }
}
