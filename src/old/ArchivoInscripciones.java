
package old;

import java.io.*;  // referencia a todos
import java.util.Scanner;
import proyectojava.AddObjectOutputStream;
import proyectojava.Inscripcion;

/**
 *
 * @author oscarbdev
 */
public class ArchivoInscripciones {
    
    private String nomArch;
    
    public ArchivoInscripciones(String n){
        nomArch = n;
    }
    
    
    public void crear() throws ClassNotFoundException,IOException {
        Scanner sc=new Scanner(System.in);
        File archivoFisico = new File(nomArch);
        try{
            if(!archivoFisico.exists()){
                ObjectOutputStream archi = new ObjectOutputStream(new FileOutputStream(nomArch));
                archi.close();
                System.out.println("Archivo creado");
            }
            else{
                System.out.println("El archivo ya existe..!! ");
                System.out.println("Desea borrar sus datos??? s/n");
                String resp=sc.next();
                if(resp.equals("s")){
                    ObjectOutputStream archi = new
                    ObjectOutputStream(new FileOutputStream(nomArch));
                    archi.close();
                }
            }
        } 
        catch(IOException e){
            System.out.println("Error al crear .."+e.getMessage());
        }
    }
    
    public void adicionar() throws ClassNotFoundException, IOException {
        Scanner sc = new Scanner(System.in);
        String resp;
        ObjectOutputStream archi = null;
        try{
            if(new File(nomArch).exists())
            {
                archi = new AddObjectOutputStream(new FileOutputStream(nomArch,true));
                do{
                    Inscripcion x = new Inscripcion();
                    x.leer();
                    archi.writeObject(x);
                    System.out.println("Desea continuar s/n");
                    resp = sc.next();
                }while(resp.equals("s"));
            }
            else
                System.out.println("No existe el archivo.... debe crear!!!");
        }
        catch(Exception e){
            System.out.println("error de archivo ");
        }
        finally{
        archi.close();
        }
    }
    
    public void listar() throws IOException, ClassNotFoundException{
        ObjectInputStream archi=null;
        try{
            archi=new ObjectInputStream(new FileInputStream(nomArch));
            while(true){
                Inscripcion x = (Inscripcion)archi.readObject();
                x.mostrar();
            }
        }
        catch(Exception e){
            System.out.println("Fin listado!!!");
        }
        finally{
            archi.close();
        }
    }
    
}
