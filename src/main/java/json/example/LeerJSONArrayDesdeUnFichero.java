package json.example;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class LeerJSONArrayDesdeUnFichero {
    public static void main(String args[]) throws IOException {
        Gson gson = new GsonBuilder().setDateFormat("dd/MM/yyyy").create();

        try (InputStream is = new FileInputStream("src/main/resources/empleados.json");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {

            // una opción:  TypeToken<List<Empleado>>
            // Type listType = new TypeToken<List<Empleado>>(){}.getType();
            // List<Empleado> empleados = gson.fromJson(bufferedReader, listType);

            // otra opción
            Empleado[] empleados = gson.fromJson(bufferedReader, Empleado[].class);

            for (Empleado e : empleados) {
                System.out.println("El empleado se llama: " + e.getNombre());
            }
        }
    }
}
