import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Ejercicios14y15 {
    public static void main(String[] args) {
        try(BufferedWriter escritor = new BufferedWriter(new FileWriter("Archivo.txt"))){
            escritor.write("Jose");
            escritor.newLine();

            escritor.write("Pepe");
            escritor.newLine();

            escritor.write("Juan");
            escritor.newLine();

            escritor.write("Almada");
            escritor.newLine();
        }catch(Exception e){
            System.out.println(e);
        }

        try(BufferedReader lector = new BufferedReader(new FileReader("Archivo.txt"))){
            String linea;
            while((linea = lector.readLine()) != null){
                System.out.println(linea);
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
}