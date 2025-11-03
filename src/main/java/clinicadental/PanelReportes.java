package clinicadental;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class PanelReportes extends JPanel {

    private final JComboBox<String> cbPeriodo;
    private final JSpinner spinnerDesde;
    private final JSpinner spinnerHasta;
    private final JButton btnGenerar;
    private final JLabel lblTotal;
    private final JLabel lblCount;

    public PanelReportes() {
        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JLabel titulo = new JLabel(" Reporte de Ingresos", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(0,102,102));
        add(titulo, BorderLayout.NORTH);

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT,8,8));
        cbPeriodo = new JComboBox<>(new String[] {
                "Hoy", "Últimos 7 días", "Últimos 30 días", "Trimestre actual", "Personalizado"
        });
        controles.add(new JLabel("Periodo:"));
        controles.add(cbPeriodo);

        spinnerDesde = new JSpinner(new SpinnerDateModel());
        spinnerDesde.setEditor(new JSpinner.DateEditor(spinnerDesde, "yyyy-MM-dd"));
        spinnerHasta = new JSpinner(new SpinnerDateModel());
        spinnerHasta.setEditor(new JSpinner.DateEditor(spinnerHasta, "yyyy-MM-dd"));

        controles.add(new JLabel("Desde:"));
        controles.add(spinnerDesde);
        controles.add(new JLabel("Hasta:"));
        controles.add(spinnerHasta);

        btnGenerar = new JButton("Generar");
        btnGenerar.setBackground(new Color(0,153,153));
        btnGenerar.setForeground(Color.WHITE);
        controles.add(btnGenerar);

        add(controles, BorderLayout.CENTER);

        JPanel salida = new JPanel(new GridLayout(2,1,6,6));
        lblTotal = new JLabel("Total: $ 0.00");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblCount = new JLabel("Número de citas finalizadas: 0");
        lblCount.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        salida.add(lblTotal);
        salida.add(lblCount);
        add(salida, BorderLayout.SOUTH);

        spinnerDesde.setEnabled(false);
        spinnerHasta.setEnabled(false);

        cbPeriodo.addActionListener(e -> actualizarFechasYGenerar());

        btnGenerar.addActionListener(e -> generarReporte());
        
        DataStore.addChangeListener(() -> SwingUtilities.invokeLater(this::generarReporte));

        inicializarHoy();
    }

    private void inicializarHoy() {
        LocalDate hoy = LocalDate.now();
        Date hoyDate = Date.from(hoy.atStartOfDay(ZoneId.systemDefault()).toInstant());
        spinnerDesde.setValue(hoyDate);
        spinnerHasta.setValue(hoyDate);
        cbPeriodo.setSelectedItem("Hoy");
        generarReporte();
    }

    private void actualizarFechasYGenerar() {
        String sel = (String) cbPeriodo.getSelectedItem();
        if (sel == null) sel = "Hoy";

        LocalDate hoy = LocalDate.now();
        LocalDate desde = hoy;
        LocalDate hasta = hoy;

        spinnerDesde.setEnabled(false);
        spinnerHasta.setEnabled(false);

        switch (sel) {
            case "Hoy":
                desde = hoy;
                hasta = hoy;
                break;
            case "Últimos 7 días":
                desde = hoy.minusDays(6);
                break;
            case "Últimos 30 días":
                desde = hoy.minusDays(29);
                break;
            case "Trimestre actual":
                int mes = hoy.getMonthValue();
                int primerMes = ((mes-1)/3)*3 + 1;
                desde = LocalDate.of(hoy.getYear(), primerMes, 1);
                break;
            case "Personalizado":
                spinnerDesde.setEnabled(true);
                spinnerHasta.setEnabled(true);
                return;
        }

        Date dDesde = Date.from(desde.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date dHasta = Date.from(hasta.atStartOfDay(ZoneId.systemDefault()).toInstant());
        spinnerDesde.setValue(dDesde);
        spinnerHasta.setValue(dHasta);

        generarReporte();
    }

    private void generarReporte() {
        try {
            Date d1 = (Date) spinnerDesde.getValue();
            Date d2 = (Date) spinnerHasta.getValue();

            LocalDate desde = d1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate hasta = d2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            if (hasta.isBefore(desde)) {
                JOptionPane.showMessageDialog(this, "La fecha 'Hasta' no puede ser anterior a 'Desde'.");
                return;
            }

            double total = 0;
            int count = 0;
            for (Factura f : DataStore.facturasEntre(desde, hasta)) {
                total += f.getTotal();
                count++;
            }

            DecimalFormat df = new DecimalFormat("#,##0.00");
            lblTotal.setText("Total: $ " + df.format(total));
            lblCount.setText("Número de citas finalizadas: " + count);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
