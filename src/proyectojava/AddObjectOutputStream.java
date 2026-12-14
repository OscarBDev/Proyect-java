                                                                                                                                                     package proyectojava;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

/**
 * ObjectOutputStream que NO escribe la cabecera del archivo.
 *
 * Se usa cuando el archivo ya existe y se quiere agregar un objeto al final.
 * Si se usara un ObjectOutputStream normal, se escribiría otra cabecera y
 * después la lectura fallaría.
 *
 * Es la misma clase del PDF (Paso 3).
 */
public class AddObjectOutputStream extends ObjectOutputStream {

    public AddObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }
}
