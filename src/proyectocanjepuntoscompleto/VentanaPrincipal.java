package proyectocanjepuntoscompleto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private GrafoOfertas sistema;
    
    private JTextField txtNuevoVertice, txtTasaCambio, txtBalanceInicial;
    private JComboBox<String> cbOrigen, cbDestino, cbInicioAlgoritmo;
    private JTable tablaEstructura;
    private DefaultTableModel modeloTabla;
    private JButton btnAgregarVertice, btnEliminarVertice, btnAgregarOferta, btnEliminarOferta, btnSimular, btnCargarArbitraje, btnCargarEquilibrado;

    private final Color COLOR_FONDO = new Color(243, 244, 246);       
    private final Color COLOR_TARJETA = new Color(255, 255, 255);     
    private final Color COLOR_TEXTO_TITULO = new Color(17, 24, 39);   
    private final Color COLOR_TEXTO_CUERPO = new Color(55, 65, 81);   
    private final Color COLOR_ACCION = new Color(79, 70, 229);        
    private final Color COLOR_BOTON_EXITO = new Color(16, 185, 129);  
    private final Color COLOR_BOTON_PELIGRO = new Color(239, 68, 68); 
    private final Color COLOR_BORDE_SUAVE = new Color(229, 231, 235); 

    public VentanaPrincipal() {
        sistema = new GrafoOfertas();
        
        setTitle("UNEG - Simulador de Arbitraje de Puntos");
        setSize(1150, 680); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(14, 14)); 
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(14, 24, 14, 24));

        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(COLOR_FONDO);
        panelHeader.setBorder(new EmptyBorder(4, 0, 0, 0)); 
        
        JLabel lblTitulo = new JLabel("Simulador de Arbitraje de Puntos");
        lblTitulo.setForeground(COLOR_TEXTO_TITULO);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        panelHeader.add(lblTitulo, BorderLayout.NORTH);
        add(panelHeader, BorderLayout.NORTH);

        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.setBackground(COLOR_FONDO);
        panelIzquierdo.setPreferredSize(new Dimension(440, 0));

        // Gestionar Monedas
        JPanel cVertice = new JPanel(new BorderLayout(12, 12));
        cVertice.setBackground(COLOR_TARJETA);
        txtNuevoVertice = crearFieldEstilizado();
        btnAgregarVertice = crearBotonEstilizado("Registrar", COLOR_ACCION);
        btnEliminarVertice = crearBotonEstilizado("Eliminar", COLOR_BOTON_PELIGRO);
        
        JPanel panelBotonesVertice = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        panelBotonesVertice.setBackground(COLOR_TARJETA);
        panelBotonesVertice.add(btnEliminarVertice);
        panelBotonesVertice.add(btnAgregarVertice);
        
        cVertice.add(crearLabelEstilizado("Identificador del Punto:"), BorderLayout.NORTH);
        cVertice.add(txtNuevoVertice, BorderLayout.CENTER);
        cVertice.add(panelBotonesVertice, BorderLayout.EAST);
        
        panelIzquierdo.add(crearTarjeta("1. NUEVA MONEDA / PUNTO", cVertice));
        panelIzquierdo.add(Box.createVerticalStrut(6)); 

        //  Configurar Tasa de Canje
        JPanel cOferta = new JPanel(new GridBagLayout());
        cOferta.setBackground(COLOR_TARJETA);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0); 
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbOrigen = crearComboEstilizado();
        cbDestino = crearComboEstilizado();
        txtTasaCambio = crearFieldEstilizado();
        
        btnAgregarOferta = crearBotonEstilizado("Vincular", COLOR_ACCION);
        btnEliminarOferta = crearBotonEstilizado("Eliminar", COLOR_BOTON_PELIGRO);
        
        JPanel panelBotonesOferta = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        panelBotonesOferta.setBackground(COLOR_TARJETA);
        panelBotonesOferta.add(btnEliminarOferta);
        panelBotonesOferta.add(btnAgregarOferta);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.35; cOferta.add(crearLabelEstilizado("Punto de Origen:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.65; cOferta.add(cbOrigen, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.35; cOferta.add(crearLabelEstilizado("Punto de Destino:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.65; cOferta.add(cbDestino, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.35; cOferta.add(crearLabelEstilizado("Tasa Multiplicadora:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.65; cOferta.add(txtTasaCambio, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.65; 
        gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.LINE_END;
        cOferta.add(panelBotonesOferta, gbc);

        panelIzquierdo.add(crearTarjeta("2. CONFIGURAR TASA DE CANJE", cOferta));
        panelIzquierdo.add(Box.createVerticalStrut(6)); 

        // Simulación Finanzas
        JPanel cSimulacion = new JPanel(new GridBagLayout());
        cSimulacion.setBackground(COLOR_TARJETA);
        GridBagConstraints gbcSim = new GridBagConstraints();
        gbcSim.insets = new Insets(5, 0, 5, 0);
        gbcSim.fill = GridBagConstraints.HORIZONTAL;

        cbInicioAlgoritmo = crearComboEstilizado();
        txtBalanceInicial = crearFieldEstilizado();
        btnSimular = crearBotonEstilizado("Calcular Arbitraje", COLOR_BOTON_EXITO);

        gbcSim.gridx = 0; gbcSim.gridy = 0; gbcSim.weightx = 0.35; cSimulacion.add(crearLabelEstilizado("Moneda Base:"), gbcSim);
        gbcSim.gridx = 1; gbcSim.gridy = 0; gbcSim.weightx = 0.65; cSimulacion.add(cbInicioAlgoritmo, gbcSim);
        
        gbcSim.gridx = 0; gbcSim.gridy = 1; gbcSim.weightx = 0.35; cSimulacion.add(crearLabelEstilizado("Balance Inicial:"), gbcSim);
        gbcSim.gridx = 1; gbcSim.gridy = 1; gbcSim.weightx = 0.65; cSimulacion.add(txtBalanceInicial, gbcSim);
        
        gbcSim.gridx = 1; gbcSim.gridy = 2; gbcSim.weightx = 0.65;
        gbcSim.fill = GridBagConstraints.NONE; gbcSim.anchor = GridBagConstraints.LINE_END;
        cSimulacion.add(btnSimular, gbcSim);

        panelIzquierdo.add(crearTarjeta("3. EJECUTAR ANÁLISIS FINANCIERO", cSimulacion));
        panelIzquierdo.add(Box.createVerticalStrut(6)); 

        JPanel cEscenarios = new JPanel(new GridLayout(1, 2, 12, 12));
        cEscenarios.setBackground(COLOR_TARJETA);
        btnCargarArbitraje = crearBotonEstilizado("Modo Arbitraje", new Color(109, 40, 217)); 
        btnCargarEquilibrado = crearBotonEstilizado("Modo Stable", new Color(75, 85, 99));    
        cEscenarios.add(btnCargarArbitraje);
        cEscenarios.add(btnCargarEquilibrado);
        
        panelIzquierdo.add(crearTarjeta("ENTORNOS PREDEFINIDOS", cEscenarios));

        add(panelIzquierdo, BorderLayout.WEST);

        String[] columnas = {"Producto Base", "Caminos de Canje Disponibles (Tasa)"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEstructura = new JTable(modeloTabla);
        tablaEstructura.setEnabled(false);
        tablaEstructura.setRowHeight(36); 
        tablaEstructura.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaEstructura.setForeground(COLOR_TEXTO_CUERPO);
        tablaEstructura.setGridColor(COLOR_BORDE_SUAVE);
        tablaEstructura.setShowVerticalLines(false); 
        
        JTableHeader header = tablaEstructura.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(COLOR_FONDO);
        header.setForeground(new Color(107, 114, 128));
        header.setBorder(new LineBorder(COLOR_BORDE_SUAVE, 1));

        JScrollPane scrollTabla = new JScrollPane(tablaEstructura);
        scrollTabla.getViewport().setBackground(COLOR_TARJETA);
        scrollTabla.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_SUAVE, 1, true),
            new EmptyBorder(8, 8, 8, 8)
        ));
        
        add(scrollTabla, BorderLayout.CENTER);

        configurarListeners();
        cargarEscenarioPorDefecto(true);
    }

    private JPanel crearTarjeta(String tituloSeccion, JPanel contenedorInterno) {
        JPanel panelTarjeta = new JPanel(new BorderLayout());
        panelTarjeta.setBackground(COLOR_TARJETA);
        panelTarjeta.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_SUAVE, 1, true),
            new EmptyBorder(6, 14, 6, 14)
        ));
        
        JLabel lblTitulo = new JLabel(tituloSeccion);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 11)); 
        lblTitulo.setForeground(new Color(99, 102, 241)); 
        lblTitulo.setBorder(new EmptyBorder(0, 0, 5, 0)); 
        
        panelTarjeta.add(lblTitulo, BorderLayout.NORTH);
        panelTarjeta.add(contenedorInterno, BorderLayout.CENTER);
        
        return panelTarjeta; 
    }

    private JTextField crearFieldEstilizado() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBackground(COLOR_TARJETA);
        tf.setForeground(COLOR_TEXTO_TITULO);
        tf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_SUAVE, 1, true),
            new EmptyBorder(2, 8, 2, 8) 
        ));
        return tf;
    }

    private JComboBox<String> crearComboEstilizado() {
        JComboBox<String> cb = new JComboBox<>();
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cb.setBackground(COLOR_TARJETA);
        cb.setForeground(COLOR_TEXTO_CUERPO);
        return cb;
    }

    private JButton crearBotonEstilizado(String texto, Color colorFondo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(7, 16, 7, 16));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JLabel crearLabelEstilizado(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13)); 
        lbl.setForeground(COLOR_TEXTO_CUERPO);
        return lbl;
    }

    private void configurarListeners() {
        btnAgregarVertice.addActionListener(e -> {
            String input = txtNuevoVertice.getText();
            if (!esTextoValido(input)) {
                JOptionPane.showMessageDialog(null, "[ERROR] Nombre inválido. Use solo letras, números o '_'.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String nodo = input.trim();
            if (sistema.contieneVertice(nodo)) {
                JOptionPane.showMessageDialog(null, "[AVISO] El punto ya existe en el sistema.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            sistema.agregarVertice(nodo);
            txtNuevoVertice.setText("");
            actualizarComponentesVisuales();
            JOptionPane.showMessageDialog(null, "¡Vértice '" + nodo + "' registrado con éxito!");
        });

        btnEliminarVertice.addActionListener(e -> {
            String textoEscrito = txtNuevoVertice.getText().trim();
            String nodoAEliminar = "";

            if (!textoEscrito.isEmpty()) {
                if (sistema.contieneVertice(textoEscrito)) {
                    nodoAEliminar = textoEscrito;
                } else {
                    JOptionPane.showMessageDialog(null, 
                        "[ERROR] La moneda '" + textoEscrito + "' no existe en el sistema.\nRevisa si está bien escrita.", 
                        "Moneda No Encontrada", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                if (cbInicioAlgoritmo.getSelectedItem() != null) {
                    nodoAEliminar = (String) cbInicioAlgoritmo.getSelectedItem();
                } else {
                    JOptionPane.showMessageDialog(null, "[ERROR] No hay ninguna moneda ingresada o seleccionada para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(
                VentanaPrincipal.this, 
                "¿Seguro que deseas eliminar la moneda '" + nodoAEliminar + "'?\nEsto la borrará por completo junto con TODAS sus ofertas salientes y entrantes.",
                "Confirmar Eliminación de Moneda", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                sistema.eliminarVertice(nodoAEliminar);
                txtNuevoVertice.setText(""); 
                actualizarComponentesVisuales();
                JOptionPane.showMessageDialog(null, "¡La moneda '" + nodoAEliminar + "' ha sido eliminada por completo!");
            }
        });

        btnAgregarOferta.addActionListener(e -> {
            if (cbOrigen.getSelectedItem() == null || cbDestino.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "[ERROR] Debe registrar vértices primero.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String origen = (String) cbOrigen.getSelectedItem();
            String destino = (String) cbDestino.getSelectedItem();
            String entradaTasa = txtTasaCambio.getText();
            
            if (origen.equalsIgnoreCase(destino)) {
                JOptionPane.showMessageDialog(null, "[ERROR] El punto de origen y destino no pueden ser iguales.", "Error de Lógica", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!esNumeroValido(entradaTasa)) {
                JOptionPane.showMessageDialog(null, "[ERROR] La tasa debe ser un número decimal o entero positivo.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double tasa = Double.parseDouble(entradaTasa.trim());
            if (tasa <= 0) {
                JOptionPane.showMessageDialog(null, "[ERROR] La tasa de cambio debe ser mayor a cero.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            sistema.addOferta(origen, destino, tasa); 
            txtTasaCambio.setText("");
            actualizarComponentesVisuales();
            JOptionPane.showMessageDialog(null, "¡Oferta añadida/actualizada correctamente!");
        });

        btnEliminarOferta.addActionListener(e -> {
            if (cbOrigen.getSelectedItem() == null || cbDestino.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "[ERROR] No hay suficientes vértices seleccionados.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String origen = (String) cbOrigen.getSelectedItem();
            String destino = (String) cbDestino.getSelectedItem();
            
            int confirmacion = JOptionPane.showConfirmDialog(
                VentanaPrincipal.this, 
                "¿Estás seguro de que deseas quitar la tasa de canje desde '" + origen + "' hacia '" + destino + "'?",
                "Confirmar Eliminación de Oferta", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                sistema.eliminarOferta(origen, destino);
                actualizarComponentesVisuales();
                JOptionPane.showMessageDialog(null, "¡Oferta desvinculada con éxito!");
            }
        });

        btnSimular.addActionListener(e -> {
            if (cbInicioAlgoritmo.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "[ERROR] No hay un punto base seleccionado.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String nodoInicio = (String) cbInicioAlgoritmo.getSelectedItem();
            String entradaBalance = txtBalanceInicial.getText();
            
            if (!esNumeroValido(entradaBalance)) {
                JOptionPane.showMessageDialog(null, "[ERROR] La cantidad de puntos debe ser un valor numérico válido.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double balance = Double.parseDouble(entradaBalance.trim());
            if (balance <= 0) {
                JOptionPane.showMessageDialog(null, "[ERROR] El balance inicial debe ser mayor a cero.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String[] rutaCiclo = AlgoritmoArbitraje.detectarCiclo(sistema, nodoInicio);

            if (rutaCiclo != null) {
                Ventana2 reporteDialog = new Ventana2(VentanaPrincipal.this, rutaCiclo, sistema, balance);
                reporteDialog.setVisible(true); 
            } else {
                JOptionPane.showMessageDialog(
                    VentanaPrincipal.this, 
                    "No existen oportunidades de arbitraje para la moneda base indicada.", 
                    "Mercado Equilibrado", 
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        btnCargarArbitraje.addActionListener(e -> boxCargarEscenario(true));
        btnCargarEquilibrado.addActionListener(e -> boxCargarEscenario(false));
    }

    private void boxCargarEscenario(boolean conArbitraje) {
        cargarEscenarioPorDefecto(conArbitraje);
        String msg = conArbitraje ? 
            "Escenario cargado: 'Con Arbitraje'\n\nTasas registradas con bucle de beneficio." : 
            "Escenario cargado: 'Mercado Estable'\n\nTasas equilibradas sin ventajas.";
        JOptionPane.showMessageDialog(VentanaPrincipal.this, msg, "Configuración", JOptionPane.INFORMATION_MESSAGE);
    }

    private void actualizarComponentesVisuales() {
        cbOrigen.removeAllItems();
        cbDestino.removeAllItems();
        cbInicioAlgoritmo.removeAllItems();
        modeloTabla.setRowCount(0);
        
        String[] verticesActivos = sistema.getVertices();
        for (String v : verticesActivos) {
            cbOrigen.addItem(v);
            cbDestino.addItem(v);
            cbInicioAlgoritmo.addItem(v);
            
            StringBuilder sbConexiones = new StringBuilder();
            Arco[] arcos = sistema.getArcosDe(v);
            if (arcos.length == 0) {
                sbConexiones.append("Ninguna (Producto Final)");
            } else {
                for (Arco arco : arcos) {
                    sbConexiones.append("[").append(arco.getDestino()).append(" (x").append(arco.getTasaCambio()).append(")] ");
                }
            }
            modeloTabla.addRow(new Object[]{v, sbConexiones.toString()});
        }
    }

    private void cargarEscenarioPorDefecto(boolean conArbitraje) {
        sistema.limpiarGrafo();
        if (conArbitraje) {
            sistema.agregarOferta("Puntos_Vuelo", "Puntos_Hotel", 1.2);
            sistema.agregarOferta("Puntos_Hotel", "Puntos_Tienda", 0.9);
            sistema.agregarOferta("Puntos_Tienda", "Puntos_Vuelo", 1.1);
        } else {
            sistema.agregarOferta("Puntos_Vuelo", "Puntos_Hotel", 1.0);
            sistema.agregarOferta("Puntos_Hotel", "Puntos_Tienda", 0.9);
            sistema.agregarOferta("Puntos_Tienda", "Puntos_Vuelo", 1.0);
        }
        actualizarComponentesVisuales();
    }

    private boolean esTextoValido(String texto) {
        if (texto == null || texto.trim().isEmpty()) return false;
        
        texto = texto.trim();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_' && c != ' ') {
                return false;
            }
        }
        return true;
    }

   
    private boolean esNumeroValido(String numero) {
        if (numero == null || numero.trim().isEmpty()) return false;
        
        numero = numero.trim();
        int puntosDecimales = 0;
        
        for (int i = 0; i < numero.length(); i++) {
            char c = numero.charAt(i);
            if (c == '.' || c == ',') {
                puntosDecimales++;
                if (puntosDecimales > 1) return false;
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
