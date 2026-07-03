import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ResourceHandler {
    
    public void readDataFile() {
        // The resource is declared within the try parentheses ()
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            
            String line = br.readLine();
            System.out.println(line);
            
        } catch (IOException e) {
            // Handle file errors (like file not found or reading interruptions)
            System.err.println("An error occurred while handling the file: " + e.getMessage());
        }
    }
}