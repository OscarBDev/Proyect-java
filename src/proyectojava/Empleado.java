
package proyectojava;

/**
 *
 * @author oscarbdev
 */
import java.io.Serializable;
import java.util.Scanner;

public class Empleado extends Persona implements Serializable{
    private String item;
    private String cargo;

    public Empleado() {
        super();
        item = "";
        cargo = "";
    }
    public void leer() {
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Item: ");
        item = sc.nextLine();
        System.out.print("Cargo: ");
        cargo = sc.nextLine();
    }
    public void mostrar() {
        super.mostrar();
        System.out.println("Item: " + item);
        System.out.println("Cargo: " + cargo);
    }
    
    
    // geters
    public String getCi() {
        return ci;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPaterno() {
        return paterno;
    }

    public String getMaterno() {
        return materno;
    }

    
    public String getTelefono() {
        return telefono;
    }

    public String getItem() {
        return item;
    }

    public String getCargo() {
        return cargo;
    }
    
    
}