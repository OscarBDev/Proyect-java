
package proyectojava.vista;

import proyectojava.ArchivoSan_Andresito;

import proyectojava.vista.Principal;

/**
 *
 * @author oscarbdev
 */
public class MainVisual {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                ArchivoSan_Andresito archivoCentro = new ArchivoSan_Andresito("san_andresito.dat");

                Principal ventana = new Principal(archivoCentro);
                ventana.setVisible(true);
            }
        });
    }
}
