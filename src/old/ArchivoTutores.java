
package old;

import java.io.*;
import java.util.Scanner;
import proyectojava.AddObjectOutputStream;
import proyectojava.Tutor;

/**
 *
 * @author oscarbdev
 */
public class ArchivoTutores {
    
    private String nomArch;
    
    public ArchivoTutores( String nom )
    {
        nomArch= nom;
    }
    
    public void crear() throws ClassNotFoundException,IOException{
        Scanner sc=new Scanner(System.in);
        File archivoFisico = new File(nomArch);
        try{
            if(!archivoFisico.exists()){
                ObjectOutputStream archi = new
                ObjectOutputStream(new FileOutputStream(nomArch));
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
        } catch(IOException e){
            System.out.println("Error al crear...."+e.getMessage());
        }
    }
    
    public void listado()throws IOException, ClassNotFoundException{
        ObjectInputStream archi=null;
        try{
            archi=new ObjectInputStream(new
            FileInputStream(nomArch));
            while(true){
                Tutor x=(Tutor)archi.readObject();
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
    
    public void adicionar() throws ClassNotFoundException, IOException{
        Scanner sc=new Scanner(System.in);
        String resp;
        ObjectOutputStream archi=null;
        try{
            if(new File(nomArch).exists())
            {
                archi = new AddObjectOutputStream(new
                FileOutputStream(nomArch,true));
                do{
                    Tutor x =new Tutor();
                    x.leer();
                    archi.writeObject(x);
                    System.out.println("Desea continuar s/n");
                    resp=sc.next();
                }while(resp.equals("s"));
            }
            else
                System.out.println("No existe el archivo.... debe crear!!!");
        }
        catch(Exception e){
            System.out.println("error de archivo");
        }
        finally{
            archi.close();
        }
    }
}
