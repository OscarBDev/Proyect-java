
package proyectojava;

import java.io.Serializable;
import java.util.Scanner;

/**
 *
 * @author oscarbdev
 */
public class Inscripcion implements Serializable{
    private String fecha;
    private boolean estado;
    private Requisito[] requisitos;
    private int nroRequisitos;
    private Nino nino;

    public Inscripcion() {
        fecha = "";
        estado = false;
        requisitos = new Requisito[10];
        nroRequisitos = 0;
        nino = null;
    }

    public void setNino(Nino nino) {
        this.nino = nino;
    }

    public void leer() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Fecha de inscripcion: ");
        fecha = sc.nextLine();
        System.out.print("Estado activo (s/n): ");
        String resp = sc.nextLine().trim().toLowerCase();
        estado = resp.equals("s") || resp.equals("si") || resp.equals("true");
        do {
            System.out.print("Cantidad de requisitos [0-10]: ");
            while (!sc.hasNextInt()) {
                System.out.print("Numero invalido, intenta de nuevo: ");
                sc.next();
            }
            nroRequisitos = sc.nextInt();
            sc.nextLine();
        } while (nroRequisitos < 0 || nroRequisitos > 10);
        for (int i = 0; i < nroRequisitos; i++) {
            System.out.println("-- Requisito " + (i + 1) + " --");
            requisitos[i] = new Requisito();
            requisitos[i].leer();
        }
        if (nino != null) {
            System.out.println("-- Nino inscrito --");
            nino.leer();
        }
    }

    public void mostrar() {
        System.out.println("Fecha: " + fecha);
        System.out.println("Estado: " + estado);
        if (nroRequisitos != 0) {
            for (int i = 0; i < nroRequisitos; i++) {
                System.out.println("-- Requisito " + (i + 1) + " --");
                requisitos[i].mostrar();
            }
        }
        if (nino != null) {
            System.out.println("-- Nino inscrito --");
            nino.mostrar();
        }
    }
}
