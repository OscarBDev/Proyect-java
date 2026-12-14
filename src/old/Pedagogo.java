
package old;

/**
 *
 * @author oscarbdev
 */
import java.util.Scanner;
import proyectojava.Empleado;

public class Pedagogo extends Empleado {
    private String especialidad;

    public Pedagogo() {
        super();
        especialidad = "";
    }

    
    public void leer() {
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Especialidad: ");
        especialidad = sc.nextLine();
    }

    public void mostrar() {
        super.mostrar();
        System.out.println("Especialidad: " + especialidad);
    }
}
