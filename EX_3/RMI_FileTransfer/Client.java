
import java.rmi.Naming;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Connect to server
            String host = "127.0.0.1";

            FileTransfer service = (FileTransfer) Naming.lookup(
                    "rmi://" + host + ":1099/FileTransfer");

            System.out.println("Connected to File Server!");

            // Enter file path
            System.out.print("Enter text file path: ");

            String filePath = sc.nextLine();

            Path path = Paths.get(filePath);

            // Check file
            if (!Files.exists(path) || !Files.isRegularFile(path)) {
                System.out.println("File not found!");
                return;
            }

            // Read file
            String fileName = path.getFileName().toString();

            byte[] fileData = Files.readAllBytes(path);

            System.out.println("File Name: " + fileName);
            System.out.println("File Size: " + fileData.length + " bytes");

            // Send file using remote method
            String response = service.uploadFile(fileName, fileData);

            System.out.println("\nServer Response: " + response);

        } catch (Exception e) {

            System.out.println("Client Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}
