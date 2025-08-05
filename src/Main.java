import CustomExceptions.ReadException;
import CustomExceptions.WriteException;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            run();
        } catch (WriteException e) {
            System.out.println("Writing error: " + e);
        } catch (ReadException e) {
            System.out.println("Reading error: " + e);
        }
    }

    public static void run() throws WriteException, ReadException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("test.txt", false))){
            writer.write("🐸🐸🐸🐸🐸🐸🐸🐸🐸");
        } catch (IOException e) {
            throw new WriteException(e);
        }

        try(BufferedReader reader = new BufferedReader(new FileReader("test.txt"))) {
            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new ReadException(e);
        }
    }
}

