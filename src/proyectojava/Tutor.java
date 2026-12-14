
package proyectojava;

/**
 *
 * @author oscarbdev
 */
import java.io.Serializable;
import java.util.Scanner;

public class Tutor extends Persona implements Serializable{
    private int ru;
    private int cant_ninos;
    private Nino[] n;

    public Tutor() {
        super();
        ru = 0;
        cant_ninos = 0;
        n = new Nino[10];
    }
    public void leer() {
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("RU: ");
        while (!sc.hasNextInt()) {
            System.out.print("Numero invalido, intenta de nuevo: ");
            sc.next();
        }
        ru = sc.nextInt();
        sc.nextLine();
        do {
            System.out.print("Cantidad de ninos [0-10]: ");
            while (!sc.hasNextInt()) {
                System.out.print("Numero invalido, intenta de nuevo: ");
                sc.next();
            }
            cant_ninos = sc.nextInt();
            sc.nextLine();
        } while (cant_ninos < 0 || cant_ninos > 10);
        for (int i = 0; i < cant_ninos; i++) {
            System.out.println("-- Nino " + (i + 1) + " del tutor --");
            n[i] = new Nino();
            n[i].leer();
        }
    }
    public void mostrar() {
        System.out.println("***Datos del tutor del niño****");
        super.mostrar();
        System.out.println("RU: " + ru);
        System.out.println("Cantidad de ninos: " + cant_ninos);
        if (cant_ninos != 0) {
            for (int i = 0; i < cant_ninos; i++) {
                System.out.println("-- Nino " + (i + 1) + " del tutor --");
                n[i].mostrar();
            }
        }
    }
}
