import java.util.*;

public class Diccionario {
    public static void main(String[] args) {
        // 1. Crear el diccionario Español-Inglés
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("comida", "food");
        diccionario.put("escuela", "school");
        diccionario.put("maestro", "teacher");
        diccionario.put("coche", "car");
        diccionario.put("ciudad", "city");
        diccionario.put("puerta", "door");
        diccionario.put("ventana", "window");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("estrella", "star");
        diccionario.put("amigo", "friend");
        diccionario.put("familia", "family");
        diccionario.put("trabajo", "work");

        // 2. Seleccionar 5 palabras al azar
        List<String> palabras = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabras); // Mezcla las palabras
        List<String> seleccionadas = palabras.subList(0, 5);

        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        // 3. Pedir traducción al usuario
        for (String palabra : seleccionadas) {
            System.out.print("Traduce al inglés la palabra '" + palabra + "': ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            // 4. Comprobar respuesta
            if (respuesta.equals(diccionario.get(palabra))) {
                System.out.println("Correcto");
                correctas++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta es: " + diccionario.get(palabra));
                incorrectas++;
            }
        }

        // 5. Mostrar resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        scanner.close();
    }

}
