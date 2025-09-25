import com.google.gson.*;
import java.io.*;
import java.util.List;

public class UtilidadesJSON {
    public static JsonObject leerJSON(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException e) {
            System.err.println("Error al leer el archivo JSON: " + e.getMessage());
            return null;
        }
    }

    public static void escribirJSON(String filePath, JsonObject datos) {
        try (FileWriter writer = new FileWriter(filePath)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(datos, writer);
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo JSON: " + e.getMessage());
        }
    }

    public static JsonArray listToJsonArray(List<?> list) {
        Gson gson = new Gson();
        return gson.toJsonTree(list).getAsJsonArray();
    }
}
