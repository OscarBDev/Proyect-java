package proyectojava;

import java.io.Serializable;
import java.util.Scanner;

public class Persona implements Serializable{
    private String ci;
    private String nombre;
    private String paterno;
    private String materno;
    private String telefono;

    public Persona() {
        ci = "";
        nombre = "";
        paterno = "";
        materno = "";
        telefono = "";
    }

    public void leer() {
        Scanner sc=new Scanner(System.in);
        System.out.print("CI: ");
        ci = sc.nextLine();
        System.out.print("Nombre: ");
        nombre = sc.nextLine();
        System.out.print("Apellido paterno: ");
        paterno = sc.nextLine();
        System.out.print("Apellido materno: ");
        materno = sc.nextLine();
        System.out.print("Telefono: ");
        telefono = sc.nextLine();
    }

    public void mostrar() {
        System.out.println("CI: " + ci);
        System.out.println("Nombre Completo :  " + nombre + " " + paterno + " " + materno);
        System.out.println("Telefono: " + telefono);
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
