package json.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
public class JsonToJava {
    public static void main (String args[]){
        String empleado1JSON = "{\"id\":46,\"nombre\":\"Miguel\",\"empresa\":\"CIDEAD\"}";
        String empleado2JSON = "{\"id\":76,\"nombre\":\"Maria\",\"empresa\":\"CIDEAD\"}";
        String empleadosJSON = "[" + empleado1JSON + "," + empleado2JSON + "]";
        Gson gson = new Gson();
        Type tipoListaEmpleados = new TypeToken<List<Empleado>>(){}.getType();
        List<Empleado> empleados = gson.fromJson(empleadosJSON, tipoListaEmpleados);
        System.out.println("Hay "+empleados.size()+" empleados.");
    }
}