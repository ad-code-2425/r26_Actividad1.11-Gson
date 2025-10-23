package json.example;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class LeerJSONDesdeUnFichero {
    public static void main (String args[]) throws FileNotFoundException{
        Gson gson = new GsonBuilder().setDateFormat("dd/MM/yyyy").create();
        InputStream is = new FileInputStream("src//main/resources//empleado.json");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is));
        Empleado empleado = gson.fromJson(bufferedReader, Empleado.class);
        System.out.println("El empleado se llama: "+empleado.getNombre());
    }
}
