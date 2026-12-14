
package proyectojava;

import java.io.Serializable;
import java.util.Scanner;

/**
 *
 * @author oscarbdev
 */
public class San_Andresito implements Serializable{
    private String direccion;
    private String coreoElec;
    private String telefono;
    
    private Aula a1, a2, a3;
    // private Aula a4, a5, a6;
    
    private int nroEmpleados;
    private Empleado[] e;

    public San_Andresito() {
        direccion = "";
        coreoElec = "";
        telefono = "";
        a1 = a2 = a3 = null;
        // a4 = a5 = a6 = null;
        nroEmpleados = 0;
        e = new Empleado[100];
    }

    public void agregarEmpleado(Empleado emp) {
        if (emp != null && nroEmpleados < 100) {
            e[nroEmpleados] = emp;
            nroEmpleados++;
        } else {
            System.out.println("No se pudo agregar el empleado.");
        }
    }

    public void leer() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Direccion: ");
        direccion = sc.nextLine();
        System.out.print("Correo electronico: ");
        coreoElec = sc.nextLine();
        System.out.print("Telefono: ");
        telefono = sc.nextLine();
        
        
        // primero inconporamos a los educadores como empleados
        System.out.println("-- Educador del aula --");
        Educador e1 = new Educador();
        e1.leer();
        this.agregarEmpleado(e1);
        
        System.out.println("-- Educador del aula --");
        Educador e2 = new Educador();
        e2.leer();
        this.agregarEmpleado(e2);
        
        System.out.println("-- Educador del aula --");
        Educador e3 = new Educador();
        e3.leer();
        this.agregarEmpleado(e3);
        

        System.out.println("===== Aula 1 =====");
        a1 = new Aula();
        a1.leer();
        a1.setP(e1);
        
        System.out.println("===== Aula 2 =====");
        a2 = new Aula();
        a2.leer();
        a2.setP(e2);
        
        System.out.println("===== Aula 3 =====");
        a3 = new Aula();
        a3.leer();
        a3.setP(e3);
        
//        System.out.println("===== Aula 4 =====");
//        a4 = new Aula();
//        a4.leer();
//        System.out.println("===== Aula 5 =====");
//        a5 = new Aula();
//        a5.leer();
//        System.out.println("===== Aula 6 =====");
//        a6 = new Aula();
//        a6.leer();

//        for (int i = 0; i < nroEmpleados; i++) {
//            System.out.println("===== Empleado " + (i + 1) + " =====");
//            e[i].leer();
//        }
    }

    private void mostrarAula(int numero, Aula a) {
        if (a != null) {
            System.out.println("===== Aula " + numero + " =====");
            a.mostrar();
        }
    }

    public void mostrar() {
        System.out.println("Direccion: " + direccion);
        System.out.println("Correo: " + coreoElec);
        System.out.println("Telefono: " + telefono);
        
        System.out.println("Numero de empleados: " + nroEmpleados);
        if (nroEmpleados != 0) {
            for (int i = 0; i < nroEmpleados; i++) {
                System.out.println("===== Empleado " + (i + 1) + " =====");
                e[i].mostrar();
            }
        }

        System.out.println(" -------------------------------------------- ");
        System.out.println("Aulas: ");
        mostrarAula(1, a1);
        mostrarAula(2, a2);
        mostrarAula(3, a3);
//        mostrarAula(4, a4);
//        mostrarAula(5, a5);
//        mostrarAula(6, a6);

        
    }
    
    
    // geters and setters 

    public String getDireccion() {
        return direccion;
    }

    public String getCoreoElec() {
        return coreoElec;
    }

    public String getTelefono() {
        return telefono;
    }

    public Aula getA1() {
        return a1;
    }

    public Aula getA2() {
        return a2;
    }

    public Aula getA3() {
        return a3;
    }

    public int getNroEmpleados() {
        return nroEmpleados;
    }

    public Empleado getE(int i) {
        return e[i];
    }
    
}
