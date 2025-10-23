package json.example;

import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

public class GeneradorJSON {
    public static void main(String args[]) {
        Empleado empleado = new Empleado(46, "Miguel", "CIDEAD");
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String representacionJSON = gson.toJson(empleado);
        System.out.println(representacionJSON);

        // Serializar una lista
        List<Empleado> lista = Arrays.asList(
                new Empleado(46, "Miguel", "CIDEAD"),
                new Empleado(76, "Maria", "CIDEAD"));
        String listaJson = gson.toJson(lista); // [{"id":46,...},{"id":76,...}]
        System.out.println(listaJson);

        // crear un JSON manualmente (para construirlo dinámicamente sin clase), se
        // puede usar JsonObject de Gson:

        JsonObject obj = new JsonObject();
        obj.addProperty("id", 46);
        obj.addProperty("nombre", "Miguel JsonObject");
        obj.addProperty("departamento", "CIDEAD");
        // String jsonManual = obj.toString();
        // System.out.println(jsonManual);


        String representacionJSONObj = gson.toJson(obj);
        System.out.println(representacionJSONObj);
    }
}