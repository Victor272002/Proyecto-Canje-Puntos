package proyectocanjepuntoscompleto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Ventana2 extends JDialog {

    public Ventana2(JFrame padre, String[] rutaCiclo, GrafoOfertas grafo, double balanceInicial) {
        super(padre, "Informe de Arbitraje Detectado", true);
        
       
        setSize(820, 420);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(15, 15));
        
        
        JPanel panelAlerta = new JPanel();
        panelAlerta.setBackground(new Color(39, 174, 96)); 
        panelAlerta.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
        JLabel lblAlerta = new JLabel("¡OPORTUNIDAD DE ARBITRAJE FINANCIERO DETECTADA!");
        lblAlerta.setForeground(Color.WHITE);
        lblAlerta.setFont(new Font("Arial", Font.BOLD, 13));
        panelAlerta.add(lblAlerta);
        add(panelAlerta, BorderLayout.NORTH);

       
        String[] columnas = {"Operación / Paso", "Punto Transaccionado", "Factor Tasa", "Saldo Resultante"};
        
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable tablaPasos = new JTable(modeloTabla);
        tablaPasos.setRowHeight(26); 
        tablaPasos.setFont(new Font("Arial", Font.PLAIN, 12));
        
        double saldoActual = balanceInicial;
        
    
        modeloTabla.addRow(new Object[]{
            "  [+] Depósito Inicial", 
            rutaCiclo[0], 
            "Monto Base", 
            String.format("%,.2f", balanceInicial)
        });

       
        for (int i = 0; i < rutaCiclo.length - 1; i++) {
            String origen = rutaCiclo[i];
            String destino = rutaCiclo[i + 1];
            
            double tasaArco = 1.0;
            for (Arco arco : grafo.getArcosDe(origen)) {
                if (arco.getDestino().equals(destino)) {
                    tasaArco = arco.getTasaCambio();
                    break;
                }
            }
            
            saldoActual = saldoActual * tasaArco;
            
           
            modeloTabla.addRow(new Object[]{
                "  -> Canje de " + origen + " a " + destino, 
                destino, 
                String.format("x%.2f", tasaArco), 
                String.format("%,.2f", saldoActual)
            });
        }

       
        tablaPasos.getColumnModel().getColumn(0).setPreferredWidth(320);
        tablaPasos.getColumnModel().getColumn(1).setPreferredWidth(160);
        tablaPasos.getColumnModel().getColumn(2).setPreferredWidth(120);
        tablaPasos.getColumnModel().getColumn(3).setPreferredWidth(140);

        JScrollPane scrollTabla = new JScrollPane(tablaPasos);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollTabla, BorderLayout.CENTER);


        double gananciaNeta = saldoActual - balanceInicial;
        double porcentajeROI = (gananciaNeta / balanceInicial) * 100;

        JPanel panelInfe = new JPanel(new BorderLayout());
        panelInfe.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));

        String tipoPunto = rutaCiclo[0]; 
        String textoResumen = String.format(
            "<html><body style='font-family:Arial; font-size:11px;'>"
            + "<b>Circuito Ejecutado:</b> %s<br>"
            + "<b>Saldo Inicial:</b> %,.2f %s &nbsp;|&nbsp; <b>Saldo Final:</b> %,.2f %s<br>"
            + "<font color='#27ae60' size='4'><b>RENDIMIENTO NETO: +%,.2f %s (+%.2f%% ROI)</b></font>"
            + "</body></html>",
            String.join(" → ", rutaCiclo), 
            balanceInicial, tipoPunto, 
            saldoActual, tipoPunto, 
            gananciaNeta, tipoPunto, porcentajeROI
        );
        
        JLabel lblResumen = new JLabel(textoResumen);
        panelInfe.add(lblResumen, BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar Planilla");
        btnCerrar.addActionListener(e -> dispose());
        
        JPanel pBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pBoton.add(btnCerrar);
        panelInfe.add(pBoton, BorderLayout.EAST);

        add(panelInfe, BorderLayout.SOUTH);
    }
}