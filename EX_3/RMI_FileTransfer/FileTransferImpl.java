
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

public class FileTransferImpl extends UnicastRemoteObject
        implements FileTransfer {

    public FileTransferImpl() throws RemoteException {
        super();
    }

    public String uploadFile(String fileName, byte[] fileData)
            throws RemoteException {

        try {
            String safeFileName = Paths.get(fileName).getFileName().toString();

            Path directory = Paths.get("ReceivedFiles");

            Files.createDirectories(directory);

            Path destination = directory.resolve(safeFileName);

            Files.write(destination, fileData);

            System.out.println("\nFile received successfully!");
            System.out.println("File Name: " + safeFileName);
            System.out.println("File Size: " + fileData.length + " bytes");
            System.out.println("Stored Location: " +
                    destination.toAbsolutePath());

            return "File uploaded successfully!";

        } catch (Exception e) {

            System.out.println("File transfer error: " + e.getMessage());

            throw new RemoteException("Unable to store file", e);
        }
    }
}
