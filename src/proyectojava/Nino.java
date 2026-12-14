
package proyectojava;

/**
 *
 * @author oscarbdev
 */
import java.io.Serializable;
import java.util.Scanner;

public class Nino extends Persona implements Serializable{
    private String fechaNacimiento;
    private String edad;
    private String turno;

    public Nino() {
        super();
        fechaNacimiento = "";
        edad = "";
        turno = "";
    }
    public void leer() {
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Fecha de nacimiento: ");
        fechaNacimiento = sc.nextLine();
        System.out.print("Edad: ");
        edad = sc.nextLine();
        System.out.print("Turno: ");
        turno = sc.nextLine();
    }
    public void mostrar() {
        System.out.println("***Datos del niño***");
        super.mostrar();
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Edad: " + edad);
        System.out.println("Turno: " + turno);
    }
}
