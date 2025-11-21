package proyectodeaulav5;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.net.URLEncoder;
import java.util.List;
import java.awt.Desktop;

public class Swing extends JFrame {

    private CardLayout cards = new CardLayout();
    private JPanel mainPanel = new JPanel(cards);
    private JComboBox<String> roleSelector;
    private SolicitudesPanel solicitudesPanel;
    private PuntosPanel puntosPanel;
    private VideosPanel videosPanel;
    private JLabel lblUser;
    private static String currentRole = "Ciudadano";

    public Swing() {
        super("Sistema de Reciclaje - Interfaz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {

        SistemaReciclaje.inicializarPuntos();

        solicitudesPanel = new SolicitudesPanel();
        puntosPanel = new PuntosPanel();
        videosPanel = new VideosPanel();

        mainPanel.add(solicitudesPanel, "SOLICITUDES");
        mainPanel.add(puntosPanel, "PUNTOS");
        mainPanel.add(videosPanel, "VIDEOS");

        JPanel topBar = new JPanel(new BorderLayout());

        JPanel leftButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnSolicitudes = new JButton("Solicitudes");
        btnSolicitudes.addActionListener(e -> {
            refreshAll();
            cards.show(mainPanel, "SOLICITUDES");
        });

        JButton btnPuntos = new JButton("Puntos de reciclaje");
        btnPuntos.addActionListener(e -> {
            refreshAll();
            cards.show(mainPanel, "PUNTOS");
        });

        JButton btnVideos = new JButton("Contenido educativo");
        btnVideos.addActionListener(e -> {
            refreshAll();
            cards.show(mainPanel, "VIDEOS");
        });

        leftButtons.add(btnSolicitudes);
        leftButtons.add(btnPuntos);
        leftButtons.add(btnVideos);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        roleSelector = new JComboBox<>(new String[]{"Ciudadano", "Reciclador", "Acopio"});
        roleSelector.addActionListener(e -> {
            currentRole = (String) roleSelector.getSelectedItem();
            refreshAll();
        });

        rightPanel.add(new JLabel("Rol:"));
        rightPanel.add(roleSelector);

        lblUser = new JLabel("Rol: Ciudadano");
        rightPanel.add(lblUser);

        topBar.add(leftButtons, BorderLayout.WEST);
        topBar.add(rightPanel, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        cards.show(mainPanel, "SOLICITUDES");
    }

    private void refreshAll() {
        lblUser.setText("Rol: " + currentRole);
        solicitudesPanel.refresh();
        puntosPanel.refresh();
        videosPanel.refresh();
    }

    public static String getCurrentRole() {
        return currentRole;
    }


    class SolicitudesPanel extends JPanel {

        private DefaultTableModel model;
        private JTable table;
        private JTextField inputDescripcion;
        private JButton crearBtn;
        private JButton aceptarBtn;
        private JButton procesarBtn;

        public SolicitudesPanel() {

            setLayout(new BorderLayout());

            model = new DefaultTableModel(
                    new String[]{"#", "Descripción", "Aceptada", "Procesada"}, 0) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; }
            };

            table = new JTable(model);
            JScrollPane sp = new JScrollPane(table);

            JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
            inputDescripcion = new JTextField(40);
            crearBtn = new JButton("Crear Solicitud");
            crearBtn.addActionListener(e -> crearSolicitud());

            form.add(new JLabel("Descripción:"));
            form.add(inputDescripcion);
            form.add(crearBtn);

            JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));

            aceptarBtn = new JButton("Aceptar Solicitud");
            aceptarBtn.addActionListener(e -> aceptarSolicitud());

            procesarBtn = new JButton("Procesar (Acopio)");
            procesarBtn.addActionListener(e -> procesarSolicitud());

            actions.add(aceptarBtn);
            actions.add(procesarBtn);

            add(actions, BorderLayout.NORTH);
            add(sp, BorderLayout.CENTER);
            add(form, BorderLayout.SOUTH);
        }

        public void refresh() {

            model.setRowCount(0);
            List<Solicitud> solicitudes = SistemaReciclaje.solicitudes;

            for (int i = 0; i < solicitudes.size(); i++) {
                Solicitud s = solicitudes.get(i);
                model.addRow(new Object[]{
                        i + 1,
                        s.descripcion,
                        s.atendida ? "Sí" : "No",
                        s.procesada ? "Sí" : "No"
                });
            }

            String rol = Swing.getCurrentRole();
            boolean isCiudadano = rol.equals("Ciudadano");
            boolean isReciclador = rol.equals("Reciclador");
            boolean isAcopio = rol.equals("Acopio");

            inputDescripcion.setEnabled(isCiudadano);
            crearBtn.setEnabled(isCiudadano);
            aceptarBtn.setEnabled(isReciclador);
            procesarBtn.setEnabled(isAcopio);
        }

        private void crearSolicitud() {

            String desc = inputDescripcion.getText().trim();
            if (desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La descripción no puede estar vacía.");
                return;
            }

            SistemaReciclaje.solicitudes.add(new Solicitud(desc));
            inputDescripcion.setText("");
            refresh();

            JOptionPane.showMessageDialog(this, "Solicitud creada correctamente.");
        }

        private void aceptarSolicitud() {

            int sel = table.getSelectedRow();
            if (sel == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una solicitud.");
                return;
            }

            Solicitud s = SistemaReciclaje.solicitudes.get(sel);

            if (s.atendida) {
                JOptionPane.showMessageDialog(this, "Esa solicitud ya está aceptada.");
                return;
            }

            s.atendida = true;
            refresh();

            JOptionPane.showMessageDialog(this, "Solicitud aceptada por el reciclador.");
        }

        private void procesarSolicitud() {

            int sel = table.getSelectedRow();
            if (sel == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una solicitud.");
                return;
            }

            Solicitud s = SistemaReciclaje.solicitudes.get(sel);

            if (!s.atendida) {
                JOptionPane.showMessageDialog(this, "Debes procesar solo solicitudes aceptadas.");
                return;
            }

            if (s.procesada) {
                JOptionPane.showMessageDialog(this, "Esa solicitud ya está procesada.");
                return;
            }

            s.procesada = true;
            refresh();

            JOptionPane.showMessageDialog(this, "Solicitud procesada por Acopio.");
        }
    }

    class PuntosPanel extends JPanel {

        private DefaultTableModel model;
        private JTable table;
        private JButton abrirMapaBtn;

        public PuntosPanel() {

            setLayout(new BorderLayout());

            model = new DefaultTableModel(
                    new String[]{"#", "Nombre", "Dirección", "Horario"}, 0) {
                @Override public boolean isCellEditable(int row, int col) { return false; }
            };

            table = new JTable(model);
            add(new JScrollPane(table), BorderLayout.CENTER);

            JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));

            abrirMapaBtn = new JButton("Abrir en Google Maps");
            abrirMapaBtn.addActionListener(e -> abrirEnMaps());

            bottom.add(abrirMapaBtn);
            add(bottom, BorderLayout.SOUTH);
        }

        public void refresh() {

            model.setRowCount(0);

            for (int i = 0; i < SistemaReciclaje.puntosReciclaje.size(); i++) {
                PuntoReciclaje p = SistemaReciclaje.puntosReciclaje.get(i);
                model.addRow(new Object[]{i + 1, p.nombre, p.direccion, p.horario});
            }
        }

        private void abrirEnMaps() {

            int sel = table.getSelectedRow();

            if (sel == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un punto.");
                return;
            }

            PuntoReciclaje p = SistemaReciclaje.puntosReciclaje.get(sel);

            try {
                String q = URLEncoder.encode(p.direccion, "UTF-8");
                URI uri = new URI("https://www.google.com/maps/search/?api=1&query=" + q);
                Desktop.getDesktop().browse(uri);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo abrir el navegador: " + ex.getMessage());
            }
        }
    }

    class VideosPanel extends JPanel {

        private DefaultListModel<String> listModel;
        private JList<String> list;
        private JButton abrirBtn;

        public VideosPanel() {

            setLayout(new BorderLayout());

            listModel = new DefaultListModel<>();
            list = new JList<>(listModel);

            add(new JScrollPane(list), BorderLayout.CENTER);

            abrirBtn = new JButton("Abrir video seleccionado");
            abrirBtn.addActionListener(e -> abrirVideo());

            add(abrirBtn, BorderLayout.SOUTH);
        }

        public void refresh() {

            listModel.clear();

            String[] videos = {
                "https://www.youtube.com/watch?v=CpowqjbDD60",
                "https://www.youtube.com/watch?v=IF91EOMKmLI",
                "https://www.youtube.com/watch?v=BcITBo9KPRI"
            };

            for (String v : videos)
                listModel.addElement(v);
        }

        private void abrirVideo() {

            String sel = list.getSelectedValue();

            if (sel == null) {
                JOptionPane.showMessageDialog(this, "Selecciona un video.");
                return;
            }

            try {
                Desktop.getDesktop().browse(new URI(sel));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo abrir el navegador: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Swing app = new Swing();
            app.refreshAll();
            app.setVisible(true);
        });
    }
}
