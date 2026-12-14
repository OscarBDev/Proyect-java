
package proyectojava;

import java.io.Serializable;
import java.util.Scanner;

/**
 *
 * @author oscarbdev
 */
public class Requisito implements Serializable{
    private int edadMinima;
    private int edadMaxima;
    private String colorFolder;
    private String[] documentos;
    private int cantDoc;

    public Requisito() {
        edadMinima = 0;
        edadMaxima = 0;
        colorFolder = "";
        documentos = new String[50];
        cantDoc = 0;
    }

    public void leer() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Edad minima: ");
        while (!sc.hasNextInt()) {
            System.out.print("Numero invalido, intenta de nuevo: ");
            sc.next();
        }
        edadMinima = sc.nextInt();
        sc.nextLine();
        System.out.print("Edad maxima: ");
        while (!sc.hasNextInt()) {
            System.out.print("Numero invalido, intenta de nuevo: ");
            sc.next();
        }
        edadMaxima = sc.nextInt();
        sc.nextLine();
        System.out.print("Color de folder: ");
        colorFolder = sc.nextLine();
        do {
            System.out.print("Cantidad de documentos [0-50]: ");
            while (!sc.hasNextInt()) {
                System.out.print("Numero invalido, intenta de nuevo: ");
                sc.next();
            }
            cantDoc = sc.nextInt();
            sc.nextLine();
        } while (cantDoc < 0 || cantDoc > 50);
        for (int i = 0; i < cantDoc; i++) {
            System.out.print("Documento " + (i + 1) + ": ");
            documentos[i] = sc.nextLine();
        }
    }

    public void mostrar() {
        System.out.println("Edad minima: " + edadMinima);
        System.out.println("Edad maxima: " + edadMaxima);
        System.out.println("Color de folder: " + colorFolder);
        System.out.println("Cantidad de documentos: " + cantDoc);
        for (int i = 0; i < cantDoc; i++) {
            System.out.println("  - " + documentos[i]);
        }
    }
}
