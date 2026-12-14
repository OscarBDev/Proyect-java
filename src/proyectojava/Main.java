
package proyectojava;

import old.ArchivoTutores;
import old.ArchivoNinos;
import old.ArchivoAulas;
import old.ArchivoInscripciones;
import old.ArchivoRequisitos;

import java.io.*;
import java.util.Scanner;

/**
 *
 * @author oscarbdev
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        
        System.out.println("######## INGRESO DE DATOS ########");
        
        ArchivoSan_Andresito archivoCentro = new ArchivoSan_Andresito("san_andresito.dat");
        // ArchivoAulas archivoAulas = new ArchivoAulas("aulas.dat");
        
        // ArchivoRequisitos archivoRequisitos = new ArchivoRequisitos("requisitos.dat");
        // ArchivoNinos archivoNinos = new ArchivoNinos("ninos.dat");
        // ArchivoTutores archivoTutores = new ArchivoTutores("tutores.dat");
        // ArchivoInscripciones archivoInscripciones = new ArchivoInscripciones("inscripciones.dat");
        

        // test
        System.out.println("\n######## SAN ANDRESITO ########");
        boolean sw=true;
        Scanner sc=new Scanner(System.in);
        while(sw)
        {
            System.out.println("1. Crear");
            System.out.println("2. Adicionar");
            System.out.println("3. Listar");
            System.out.println("0. Salir ");
            System.out.println("Elegir una opcion: ");
            String resp=sc.next();
            switch(resp){
                case "1": archivoCentro.crear();break;
                case "2": archivoCentro.adicionar();break;
                case "3": archivoCentro.listar();break;
                default: sw=false;
            }
        }
    }
    
}
