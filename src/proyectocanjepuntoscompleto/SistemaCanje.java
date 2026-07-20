package proyectocanjepuntoscompleto;

import javax.swing.SwingUtilities;

public class SistemaCanje {

    public static void main(String[] args) {
       
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}