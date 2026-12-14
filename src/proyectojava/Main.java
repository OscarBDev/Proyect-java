
package proyectojava;

/**
 *
 * @author oscarbdev
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("######## INGRESO DE DATOS ########");
        San_Andresito sanAndresito = new San_Andresito();
        //sanAndresito.agregarEmpleado(new Psicologo());
        //sanAndresito.agregarEmpleado(new Pedagogo());
        sanAndresito.leer();

        System.out.println("\n######## SAN ANDRESITO ########");
        sanAndresito.mostrar();
    }
    
}
