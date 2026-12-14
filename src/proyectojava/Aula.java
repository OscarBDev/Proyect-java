
package proyectojava;

import java.util.Scanner;

// importamos 
import java.io.Serializable;

/**
 *
 * @author oscarbdev
 */
public class Aula implements Serializable{
    
    private Educador p;
    private Nino[] n;
    private int cantNinos;
    private String codigo;

    public Aula() {
        p = null;
        n = new Nino[50];
        cantNinos = 0;
        codigo = "";
    }

    public void setP(Educador p) {
        this.p = p;
    }
    

    public void leer() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Codigo del aula: ");
        codigo = sc.nextLine();
        
//        System.out.println("-- Educador del aula --");
//        p = new Educador();
//        p.leer();
        
        do {
            System.out.print("Cantidad de ninos en el aula [0-50]: ");
            while (!sc.hasNextInt()) {
                System.out.print("Numero invalido, intenta de nuevo: ");
                sc.next();
            }
            cantNinos = sc.nextInt();
            sc.nextLine();
        } while (cantNinos < 0 || cantNinos > 50);
        for (int i = 0; i < cantNinos; i++) {
            System.out.println("-- Nino " + (i + 1) + " del aula --");
            n[i] = new Nino();
            n[i].leer();
        }
    }

    public void mostrar() {
        System.out.println("Codigo del aula: " + codigo);
        if (p != null) {
            System.out.println("-- Educador del aula --");
            p.mostrar();
        }
        System.out.println("Cantidad de ninos: " + cantNinos);
        if (cantNinos != 0) {
            for (int i = 0; i < cantNinos; i++) {
                System.out.println("-- Nino " + (i + 1) + " del aula --");
                n[i].mostrar();
            }
        }
    }
}

