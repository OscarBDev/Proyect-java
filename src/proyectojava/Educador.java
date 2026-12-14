
package proyectojava;

/**
 *
 * @author oscarbdev
 */
import java.io.Serializable;
import java.util.Scanner;

public class Educador extends Empleado implements Serializable{
    private String codigo;
    private String turno;
    private String horario;

    public Educador() {
        super();
        codigo = "";
        turno = "";
        horario = "";
    }
    public void leer() {
        Scanner sc=new Scanner(System.in);
        super.leer();
        System.out.print("Codigo de Aula: ");
        codigo = sc.nextLine();
        System.out.print("Turno: ");
        turno = sc.nextLine();
        System.out.print("Horario: ");
        horario = sc.nextLine();
    }
    public void mostrar() {
        System.out.println("****Educador del la Aula****");
        super.mostrar();
        System.out.println("Sala: " + codigo);
        System.out.println("Turno: " + turno);
        System.out.println("Horario: " + horario);
    }
    
    
    // geteres an seters 

    public String getCodigo() {
        return codigo;
    }

    public String getTurno() {
        return turno;
    }

    public String getHorario() {
        return horario;
    }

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
    
    
}

