package Presentacion;

import modelo.Medicamento;
import negocio.MedicamentoException;
import negocio.MedicamentoNegocio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

// Esta es la ventana principal del sistema
public class MainFrame extends JFrame {

    // Con este objeto se usan los métodos para guardar, buscar, actualizar y eliminar
    private final MedicamentoNegocio negocio = new MedicamentoNegocio();

    // Estos son los campos donde se escriben los datos del medicamento
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<String> cbxCategoria;
    private JTextField txtCantidad;
    private JTextField txtPrecio;
    private JTextField txtFechaVencimiento;

    // Estos componentes se usan en la pestaña donde aparece la lista
    private JTextField txtBuscarCodigo;
    private JTable tblMedicamentos;
    private DefaultTableModel modeloTabla;
    private JTabbedPane pestanas;

    // Aquí se inicia la ventana y se crean todas sus partes
    public MainFrame() {
        configurarVentana();
        crearMenu();
        crearInterfaz();
        configurarCierre();
    }

    // Aquí se configura el tamaño, el título y la posición de la ventana
    private void configurarVentana() {
        setTitle("Sistema de Inventario de Farmacia");
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
    }

    // Aquí se crea el menú de Archivo y Herramientas
    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");

        itemSalir.addActionListener(e -> confirmarSalida());

        menuArchivo.add(itemSalir);

        JMenu menuHerramientas = new JMenu("Herramientas");
        JMenuItem itemListar = new JMenuItem("Listar");
        JMenuItem itemLimpiar = new JMenuItem("Limpiar");

        itemListar.addActionListener(e -> {
            pestanas.setSelectedIndex(1);
            cargarTabla();
        });

        itemLimpiar.addActionListener(e -> limpiarCampos());

        menuHerramientas.add(itemListar);
        menuHerramientas.add(itemLimpiar);

        barraMenu.add(menuArchivo);
        barraMenu.add(menuHerramientas);

        setJMenuBar(barraMenu);
    }

    // Aquí se agregan la barra de botones y las dos pestañas
    private void crearInterfaz() {
        add(crearBarraHerramientas(), BorderLayout.NORTH);

        pestanas = new JTabbedPane();

        pestanas.addTab("Registro", crearPanelRegistro());
        pestanas.addTab("Lista", crearPanelLista());

        add(pestanas, BorderLayout.CENTER);
    }

    // Aquí se crean los botones principales que aparecen en la parte de arriba
    private JToolBar crearBarraHerramientas() {
        JToolBar barra = new JToolBar();

        barra.setFloatable(false);

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnGuardar = new JButton("Guardar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");

        btnNuevo.addActionListener(e -> {
            limpiarCampos();
            pestanas.setSelectedIndex(0);
            txtCodigo.requestFocus();
        });

        btnGuardar.addActionListener(e -> guardarMedicamento());

        btnBuscar.addActionListener(e -> buscarMedicamentoDesdeRegistro());

        btnActualizar.addActionListener(e -> actualizarMedicamento());

        btnEliminar.addActionListener(e -> eliminarMedicamento());

        barra.add(btnNuevo);
        barra.add(btnGuardar);
        barra.add(btnBuscar);
        barra.add(btnActualizar);
        barra.add(btnEliminar);

        return barra;
    }

    // Aquí se crea el formulario donde se ingresan los datos del medicamento
    private JPanel crearPanelRegistro() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JPanel formulario = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtCodigo = new JTextField(20);
        txtNombre = new JTextField(20);

        cbxCategoria = new JComboBox<>(new String[]{
                "Seleccione...",
                "Analgésico",
                "Antibiótico",
                "Antiinflamatorio",
                "Antialérgico",
                "Otro"
        });

        txtCantidad = new JTextField(20);
        txtPrecio = new JTextField(20);
        txtFechaVencimiento = new JTextField(20);

        agregarCampo(
                formulario,
                gbc,
                0,
                "Código:",
                txtCodigo
        );

        agregarCampo(
                formulario,
                gbc,
                1,
                "Nombre:",
                txtNombre
        );

        agregarCampo(
                formulario,
                gbc,
                2,
                "Categoría:",
                cbxCategoria
        );

        agregarCampo(
                formulario,
                gbc,
                3,
                "Cantidad:",
                txtCantidad
        );

        agregarCampo(
                formulario,
                gbc,
                4,
                "Precio:",
                txtPrecio
        );

        agregarCampo(
                formulario,
                gbc,
                5,
                "Fecha de vencimiento:",
                txtFechaVencimiento
        );

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> guardarMedicamento());

        btnActualizar.addActionListener(e -> actualizarMedicamento());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnLimpiar);

        panelPrincipal.add(formulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        return panelPrincipal;
    }

    // Este método ayuda a colocar ordenadamente cada campo dentro del formulario
    private void agregarCampo(
            JPanel panel,
            GridBagConstraints gbc,
            int fila,
            String etiqueta,
            Component componente
    ) {
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;

        panel.add(new JLabel(etiqueta), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(componente, gbc);
    }

    // Aquí se crea la pestaña que muestra los medicamentos en una tabla
    private JPanel crearPanelLista() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel panelBusqueda = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        txtBuscarCodigo = new JTextField(15);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar todos");

        btnBuscar.addActionListener(e -> buscarMedicamentoDesdeLista());

        btnListar.addActionListener(e -> cargarTabla());

        panelBusqueda.add(new JLabel("Código:"));
        panelBusqueda.add(txtBuscarCodigo);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnListar);

        modeloTabla = new DefaultTableModel(
                new Object[]{
                        "Código",
                        "Nombre",
                        "Categoría",
                        "Cantidad",
                        "Precio",
                        "Fecha de vencimiento"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblMedicamentos = new JTable(modeloTabla);

        tblMedicamentos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tblMedicamentos.setAutoCreateRowSorter(true);

        tblMedicamentos
                .getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        cargarSeleccionEnFormulario();
                    }
                });

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton btnActualizar =
                new JButton("Actualizar seleccionado");

        JButton btnEliminar =
                new JButton("Eliminar seleccionado");

        btnActualizar.addActionListener(
                e -> prepararActualizacionDesdeTabla()
        );

        btnEliminar.addActionListener(
                e -> eliminarMedicamentoSeleccionado()
        );

        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        panel.add(panelBusqueda, BorderLayout.NORTH);

        panel.add(
                new JScrollPane(tblMedicamentos),
                BorderLayout.CENTER
        );

        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }
    // Aquí se toman los datos escritos y se crea un objeto Medicamento
    private Medicamento leerFormulario()
            throws MedicamentoException {

        try {
            String categoria;

            if (cbxCategoria.getSelectedIndex() == 0) {
                categoria = "";
            } else {
                categoria =
                        cbxCategoria.getSelectedItem().toString();
            }

            return new Medicamento(
                    txtCodigo.getText().trim(),
                    txtNombre.getText().trim(),
                    categoria,
                    Integer.parseInt(
                            txtCantidad.getText().trim()
                    ),
                    Double.parseDouble(
                            txtPrecio.getText().trim()
                    ),
                    txtFechaVencimiento.getText().trim()
            );

        } catch (NumberFormatException e) {

            throw new MedicamentoException(
                    "Cantidad y precio deben ser valores numéricos."
            );
        }
    }

    // Aquí se envían los datos a la capa de negocio para guardar el medicamento
    private void guardarMedicamento() {
        try {
            Medicamento medicamento = leerFormulario();

            negocio.agregar(medicamento);

            mostrarInformacion(
                    "Medicamento guardado correctamente."
            );

            limpiarCampos();

            cargarTabla();

        } catch (MedicamentoException e) {

            mostrarError(e.getMessage());
        }
    }

    // Aquí se guardan los cambios realizados a un medicamento existente
    private void actualizarMedicamento() {
        try {
            Medicamento medicamento = leerFormulario();

            negocio.actualizar(medicamento);

            mostrarInformacion(
                    "Medicamento actualizado correctamente."
            );

            limpiarCampos();

            cargarTabla();

        } catch (MedicamentoException e) {

            mostrarError(e.getMessage());
        }
    }

    // Aquí se pide el código para buscar un medicamento y mostrar sus datos
    private void buscarMedicamentoDesdeRegistro() {
        String codigo = JOptionPane.showInputDialog(
                this,
                "Ingrese el código del medicamento:"
        );

        if (codigo == null) {
            return;
        }

        buscarYCargarFormulario(codigo);
    }

    // Aquí se busca el medicamento usando el código escrito en la pestaña Lista
    private void buscarMedicamentoDesdeLista() {
        try {
            String codigo =
                    txtBuscarCodigo.getText().trim();

            Medicamento medicamento =
                    negocio.buscar(codigo);

            modeloTabla.setRowCount(0);

            if (medicamento == null) {

                mostrarInformacion(
                        "No se encontró un medicamento con ese código."
                );

                return;
            }

            agregarMedicamentoATabla(medicamento);

        } catch (MedicamentoException e) {

            mostrarError(e.getMessage());
        }
    }

    // Aquí se busca un medicamento y se cargan sus datos en el formulario
    private void buscarYCargarFormulario(String codigo) {
        try {
            Medicamento medicamento =
                    negocio.buscar(codigo.trim());

            if (medicamento == null) {

                mostrarInformacion(
                        "No se encontró un medicamento con ese código."
                );

                return;
            }

            llenarFormulario(medicamento);

            pestanas.setSelectedIndex(0);

        } catch (MedicamentoException e) {

            mostrarError(e.getMessage());
        }
    }

    // Aquí se obtienen todos los medicamentos y se muestran en la tabla
    private void cargarTabla() {
        try {
            List<Medicamento> medicamentos =
                    negocio.listar();

            modeloTabla.setRowCount(0);

            for (Medicamento medicamento : medicamentos) {

                agregarMedicamentoATabla(medicamento);
            }

        } catch (MedicamentoException e) {

            mostrarError(e.getMessage());
        }
    }

    // Aquí se coloca un medicamento dentro de una nueva fila de la tabla
    private void agregarMedicamentoATabla(
            Medicamento medicamento
    ) {
        modeloTabla.addRow(new Object[]{
                medicamento.getCodigo(),
                medicamento.getNombre(),
                medicamento.getCategoria(),
                medicamento.getCantidad(),
                medicamento.getPrecio(),
                medicamento.getFechaVencimiento()
        });
    }

    // Aquí se obtiene el código del medicamento seleccionado en la tabla
    private void cargarSeleccionEnFormulario() {
        int filaVista =
                tblMedicamentos.getSelectedRow();

        if (filaVista < 0) {
            return;
        }

        int filaModelo =
                tblMedicamentos.convertRowIndexToModel(
                        filaVista
                );

        txtBuscarCodigo.setText(
                modeloTabla
                        .getValueAt(filaModelo, 0)
                        .toString()
        );
    }

    // Aquí se envían los datos de la fila seleccionada al formulario para modificarlos
    private void prepararActualizacionDesdeTabla() {
        int filaVista =
                tblMedicamentos.getSelectedRow();

        if (filaVista < 0) {

            mostrarInformacion(
                    "Seleccione un medicamento de la tabla."
            );

            return;
        }

        int filaModelo =
                tblMedicamentos.convertRowIndexToModel(
                        filaVista
                );

        String codigo =
                modeloTabla
                        .getValueAt(filaModelo, 0)
                        .toString();

        buscarYCargarFormulario(codigo);
    }

    // Aquí se obtiene el código del medicamento que se desea eliminar
    private void eliminarMedicamento() {
        String codigo =
                txtCodigo.getText().trim();

        if (codigo.isEmpty() && txtBuscarCodigo != null) {

            codigo =
                    txtBuscarCodigo.getText().trim();
        }

        eliminarPorCodigo(codigo);
    }

    // Aquí se elimina el medicamento que está seleccionado en la tabla
    private void eliminarMedicamentoSeleccionado() {
        int filaVista =
                tblMedicamentos.getSelectedRow();

        if (filaVista < 0) {

            mostrarInformacion(
                    "Seleccione un medicamento de la tabla."
            );

            return;
        }

        int filaModelo =
                tblMedicamentos.convertRowIndexToModel(
                        filaVista
                );

        String codigo =
                modeloTabla
                        .getValueAt(filaModelo, 0)
                        .toString();

        eliminarPorCodigo(codigo);
    }

    // Aquí se pregunta si realmente se desea eliminar el medicamento
    private void eliminarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {

            mostrarError(
                    "Debe indicar el código del medicamento."
            );

            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar el medicamento "
                        + codigo + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            negocio.eliminar(codigo.trim());

            mostrarInformacion(
                    "Medicamento eliminado correctamente."
            );

            limpiarCampos();

            cargarTabla();

        } catch (MedicamentoException e) {

            mostrarError(e.getMessage());
        }
    }

    // Aquí se colocan los datos encontrados dentro de los campos del formulario
    private void llenarFormulario(
            Medicamento medicamento
    ) {
        txtCodigo.setText(
                medicamento.getCodigo()
        );

        txtNombre.setText(
                medicamento.getNombre()
        );

        cbxCategoria.setSelectedItem(
                medicamento.getCategoria()
        );

        txtCantidad.setText(
                String.valueOf(
                        medicamento.getCantidad()
                )
        );

        txtPrecio.setText(
                String.valueOf(
                        medicamento.getPrecio()
                )
        );

        txtFechaVencimiento.setText(
                medicamento.getFechaVencimiento()
        );
    }

    // Aquí se borran los datos escritos para dejar el formulario vacío
    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        cbxCategoria.setSelectedIndex(0);
        txtCantidad.setText("");
        txtPrecio.setText("");
        txtFechaVencimiento.setText("");

        if (txtBuscarCodigo != null) {
            txtBuscarCodigo.setText("");
        }

        if (tblMedicamentos != null) {
            tblMedicamentos.clearSelection();
        }
    }

    // Aquí se controla el cierre de la ventana para pedir una confirmación
    private void configurarCierre() {
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                confirmarSalida();
            }
        });
    }

    // Aquí se pregunta al usuario si realmente desea cerrar el sistema
    private void confirmarSalida() {
        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea salir?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    // Aquí se muestran los mensajes cuando una acción se realiza correctamente
    private void mostrarInformacion(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Información",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Aquí se muestran los errores que pueden ocurrir durante una operación
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // Desde aquí se inicia el programa y se muestra la ventana principal
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager
                                .getSystemLookAndFeelClassName()
                );

            } catch (Exception ignored) {
            }

            MainFrame ventana = new MainFrame();

            ventana.setVisible(true);
        });
    }
}