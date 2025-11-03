package clinicadental;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DataStore {
    public static final List<Paciente> pacientes = new ArrayList<>();
    public static final List<Cita> citas = new ArrayList<>();
    public static final List<Medico> medicos = new ArrayList<>();
    static final List<Factura> facturas = new ArrayList<>();

    private static int contadorPacientes = 1;
    private static int contadorCitas = 1;
    private static int contadorMedicos = 1;
    private static int contadorFacturas = 1;

    public static Usuario usuarioActual = null;

    private static final List<Runnable> changeListeners = new ArrayList<>();

    public static synchronized void addChangeListener(Runnable r) {
        if (r != null) changeListeners.add(r);
    }

    public static synchronized void notifyChangeListeners() {
        for (Runnable r : new ArrayList<>(changeListeners)) {
            try { r.run(); } catch (Exception ignored) {}
        }
    }

    public static synchronized String generarIdPaciente() {
        return String.format("P-%03d", contadorPacientes++);
    }

    public static synchronized String generarIdCita() {
        return String.format("C-%04d", contadorCitas++);
    }

    public static synchronized int generarIdMedico() {
        return contadorMedicos++;
    }

    public static synchronized String generarIdFactura() {
        return String.format("F-%04d", contadorFacturas++);
    }

    public static void init() {
        if (usuarios.isEmpty()) {
            usuarios.add(new Usuario("admin", "admin", Rol.ADMIN, "Administrador"));
            usuarios.add(new Usuario("empleado", "1234", Rol.EMPLEADO, "Empleado"));
        }

        if (medicos.isEmpty()) {
            String[] odontologia = {
                "Dra. Laura Gómez","Dr. Andrés Torres","Dra. Camila Ruiz","Dr. Felipe Morales","Dra. Natalia Vargas",
                "Dr. Diego Martínez","Dra. Valeria Rojas","Dr. Mauricio Peña","Dra. Alejandra Castro","Dr. Ricardo León"
            };
            String[] ortodoncia = {
                "Dra. Mariana Salazar","Dr. Carlos Herrera","Dra. Isabel Medina","Dr. Samuel Ortiz","Dra. Paula Quintero",
                "Dr. Javier Pineda","Dra. Andrea Molina","Dr. Daniel Silva","Dra. Gabriela Duarte","Dr. Tomás Vega"
            };
            String[] endodoncia = {
                "Dr. Juan Camacho","Dra. Marcela Blanco","Dr. Oscar Prieto","Dra. Andrea López","Dr. Álvaro Serrano",
                "Dra. Elena Márquez","Dr. Gustavo Peña","Dra. Susana Marín","Dr. Hugo Bernal","Dra. Patricia Cárdenas"
            };
            String[] cirugia = {
                "Dra. Luisa Fernández","Dr. Pablo Duarte","Dra. Sonia Ramírez","Dr. Ricardo Salas","Dra. Mónica Ríos",
                "Dr. Esteban Cruz","Dra. Catalina Pardo","Dr. Andrés Beltrán","Dra. Juliana Navarro","Dr. Hernán Gil"
            };
            for (String n : odontologia) {
                medicos.add(new Medico(generarIdMedico(), n, "Odontología general", "300-" + (1000 + medicos.size()), n.replaceAll("\\s","").toLowerCase() + "@clinica.com"));
            }
            for (String n : ortodoncia) {
                medicos.add(new Medico(generarIdMedico(), n, "Ortodoncia", "301-" + (1000 + medicos.size()), n.replaceAll("\\s","").toLowerCase() + "@clinica.com"));
            }
            for (String n : endodoncia) {
                medicos.add(new Medico(generarIdMedico(), n, "Endodoncia", "302-" + (1000 + medicos.size()), n.replaceAll("\\s","").toLowerCase() + "@clinica.com"));
            }
            for (String n : cirugia) {
                medicos.add(new Medico(generarIdMedico(), n, "Cirugía oral", "303-" + (1000 + medicos.size()), n.replaceAll("\\s","").toLowerCase() + "@clinica.com"));
            }
        }

        if (pacientes.isEmpty()) {
            pacientes.add(new Paciente(generarIdPaciente(), "María López", 28, "Sura", "3101001000"));
            pacientes.add(new Paciente(generarIdPaciente(), "Juan Pérez", 35, "Sanitas", "3102002000"));
            pacientes.add(new Paciente(generarIdPaciente(), "Andrés Ruiz", 42, "Colsanitas", "3125550000"));
        }

        if (citas.isEmpty()) {
            Paciente p = pacientes.get(0);
            Medico m = medicos.get(0);
            Cita c = new Cita(generarIdCita(), p, m.getEspecialidad(), m, "Limpieza dental", "2025-11-27", "09:00", true, "Efectivo");
            citas.add(c);
            Factura f = new Factura(generarIdFactura(), m.getId(), c.getId(), 50000.0, "2025-11-27", "Efectivo");
            facturas.add(f);
            c.setFactura(f);
        }
    }

    public static List<Factura> facturasEntre(LocalDate desde, LocalDate hasta) {
        return facturas.stream().filter(f -> {
            try {
                LocalDate d = LocalDate.parse(f.getFecha());
                return (!d.isBefore(desde)) && (!d.isAfter(hasta));
            } catch (Exception e) {
                return false;
            }
        }).collect(Collectors.toList());
    }

    public static final java.util.List<Usuario> usuarios = new ArrayList<>();
}
