package json.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GenerarFicheroJSONBonito {
    public static void main (String args[]) throws IOException{
        Empleado empleado = new Empleado(46, "Miguel", "CIDEAD");
        Writer writer = new FileWriter("salida.json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        gson.toJson(empleado, writer);
        writer.close();
    }
}
