
package old;

/**
 *
 * @author oscarbdev
 */
import java.util.Scanner;
import proyectojava.Empleado;

public class Psicologo extends Empleado {
    private String especialidad;
    private String areaEvaluacion;

    public Psicologo() {
        super();
        especialidad = "";
        areaEvaluacion = "";
    }

    @Override
    public void leer() {
             Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Especialidad: ");
        especialidad = sc.nextLine();
        System.out.print("Area de evaluacion: ");
        areaEvaluacion = sc.nextLine();
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Area de evaluacion: " + areaEvaluacion);
    }
}