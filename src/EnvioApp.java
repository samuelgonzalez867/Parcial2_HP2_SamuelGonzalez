// EnvioApp.java
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class EnvioApp extends JFrame {

    private EmpresaEnvios empresa;
    private JTextField tfCodigo, tfCliente, tfPeso, tfDistancia, tfRetirarCodigo;
    private JComboBox<String> cbTipo;
    private DefaultTableModel tableModel;

    public EnvioApp() {
        empresa = new EmpresaEnvios();
        initUI();
    }

    private void initUI() {
        setTitle("Gestión de Envíos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(8,8));
        main.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(main);

        // Formulario de agregar
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,4,4,4);
        gbc.anchor = GridBagConstraints.WEST;

        tfCodigo = new JTextField(12);
        tfCliente = new JTextField(12);
        tfPeso = new JTextField(6);
        tfDistancia = new JTextField(6);
        cbTipo = new JComboBox<>(new String[] {"Terrestre", "Aéreo", "Marítimo"});

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Código:"), gbc);
        gbc.gridx = 1; form.add(tfCodigo, gbc);
        gbc.gridx = 2; form.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 3; form.add(cbTipo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1; form.add(tfCliente, gbc);
        gbc.gridx = 2; form.add(new JLabel("Peso (kg):"), gbc);
        gbc.gridx = 3; form.add(tfPeso, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(new JLabel("Distancia (km):"), gbc);
        gbc.gridx = 1; form.add(tfDistancia, gbc);

        JButton btnAgregar = new JButton("Agregar Envío");
        btnAgregar.addActionListener(this::onAgregar);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4; gbc.anchor = GridBagConstraints.CENTER;
        form.add(btnAgregar, gbc);

        main.add(form, BorderLayout.NORTH);

        // Tabla de envíos
        tableModel = new DefaultTableModel(new Object[]{"Código","Cliente","Tipo","Peso (kg)","Dist (km)","Tarifa"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        main.add(scroll, BorderLayout.CENTER);

        // Panel de acciones: retirar y listar refrescar
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tfRetirarCodigo = new JTextField(10);
        JButton btnRetirar = new JButton("Retirar por Código");
        btnRetirar.addActionListener(e -> {
            String cod = tfRetirarCodigo.getText().trim();
            if (cod.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa un código para retirar.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean ok = empresa.retirarEnvioPorCodigo(cod);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Envío retirado.", "OK", JOptionPane.INFORMATION_MESSAGE);
                refrescarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró envío con ese código.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        JButton btnListar = new JButton("Listar / Refrescar");
        btnListar.addActionListener(e -> refrescarTabla());

        actions.add(new JLabel("Código a retirar:"));
        actions.add(tfRetirarCodigo);
        actions.add(btnRetirar);
        actions.add(btnListar);

        main.add(actions, BorderLayout.SOUTH);
    }

    private void onAgregar(ActionEvent ev) {
        String codigo = tfCodigo.getText().trim();
        String cliente = tfCliente.getText().trim();
        String tipo = (String) cbTipo.getSelectedItem();
        String sPeso = tfPeso.getText().trim();
        String sDist = tfDistancia.getText().trim();

        if (codigo.isEmpty() || cliente.isEmpty() || sPeso.isEmpty() || sDist.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double peso, distancia;
        try {
            peso = Double.parseDouble(sPeso);
            distancia = Double.parseDouble(sDist);
            if (peso < 0 || distancia < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Peso y distancia deben ser números positivos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Verificar código duplicado
        if (empresa.buscarPorCodigo(codigo) != null) {
            JOptionPane.showMessageDialog(this, "Ya existe un envío con ese código.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Envio envio;
        switch (tipo) {
            case "Terrestre":
                envio = new EnvioTerrestre(codigo, cliente, peso, distancia);
                break;
            case "Aéreo":
                envio = new EnvioAereo(codigo, cliente, peso, distancia);
                break;
            case "Marítimo":
            default:
                envio = new EnvioMaritimo(codigo, cliente, peso, distancia);
                break;
        }

        empresa.agregarEnvio(envio);
        JOptionPane.showMessageDialog(this, "Envío agregado.", "OK", JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
        refrescarTabla();
    }

    private void limpiarCampos() {
        tfCodigo.setText("");
        tfCliente.setText("");
        tfPeso.setText("");
        tfDistancia.setText("");
    }

    private void refrescarTabla() {
        List<Envio> lista = empresa.listarEnvios();
        tableModel.setRowCount(0);
        for (Envio e : lista) {
            tableModel.addRow(new Object[]{
                    e.getCodigo(),
                    e.getCliente(),
                    e.getTipo(),
                    String.format("%.2f", e.getPesoKg()),
                    String.format("%.2f", e.getDistanciaKm()),
                    String.format("$%.0f", e.calcularTarifa())
            });
        }
    }

    public static void main(String[] args) {
        // Ejecutar en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            EnvioApp app = new EnvioApp();
            app.setVisible(true);
        });
    }
}
