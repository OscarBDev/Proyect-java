
package proyectojava;

/**
 *
 * @author oscarbdev
 */
import java.util.Scanner;

public class Educador extends Empleado {
    private String sala;
    private String turno;
    private String horario;

    public Educador() {
        super();
        sala = "";
        turno = "";
        horario = "";
    }
    public void leer() {
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Sala: ");
        sala = sc.nextLine();
        System.out.print("Turno: ");
        turno = sc.nextLine();
        System.out.print("Horario: ");
        horario = sc.nextLine();
    }
    public void mostrar() {
        System.out.println("****Educador del la Aula****");
        super.mostrar();
        System.out.println("Sala: " + sala);
        System.out.println("Turno: " + turno);
        System.out.println("Horario: " + horario);
    }
}

