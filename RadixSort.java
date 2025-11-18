import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class RadixSort {

    public static void main(String[] args) {
        Path archivoEntrada = Paths.get("input.txt");
        Path archivoSalida = Paths.get("output.txt");
        try {
            String contenido = leerDatos(archivoEntrada);
            int[] numeros = parsearNumeros(contenido);
            String original = Arrays.toString(numeros);
            radixSort(numeros);
            String ordenado = Arrays.toString(numeros);
            String resultado = "Array Original: " + original + "\n" + "Array Ordenado: " + ordenado;
            
            escribirDatos(archivoSalida, resultado);

            System.out.println("Revisa 'output.txt'");

        } catch (IOException e) {
            System.err.println("Error al manejar archivos: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error al procesar los números: " + e.getMessage());
        }
    }
    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    private static void radixSort(int[] arr) {
        if (arr.length == 0) return;
        int max = getMax(arr);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }
    private static void countingSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }
    private static String leerDatos(Path archivo) throws IOException {
        return new String(Files.readAllBytes(archivo)).trim();
    }

    private static void escribirDatos(Path archivo, String contenido) throws IOException {
        Files.write(archivo, contenido.getBytes());
    }
    
    private static int[] parsearNumeros(String str) {
        if (str.isEmpty()) {
            return new int[0];
        }
        
        String[] partes = str.split(",");
        int[] numeros = new int[partes.length];
        
        for (int i = 0; i < partes.length; i++) {
            String parteLimpia = partes[i].trim();
            if (parteLimpia.isEmpty()) {
                throw new NumberFormatException("Se encontró un valor vacío entre comas.");
            }
            numeros[i] = Integer.parseInt(parteLimpia);
        }
        return numeros;
    }
}