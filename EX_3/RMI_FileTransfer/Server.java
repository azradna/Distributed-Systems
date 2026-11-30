
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {

    public static void main(String[] args) {

        try {
            // Create RMI registry
            LocateRegistry.createRegistry(1099);

            // Create remote object
            FileTransferImpl service = new FileTransferImpl();

            // Register remote object
            Naming.rebind(
                    "rmi://127.0.0.1:1099/FileTransfer",
                    service);

            System.out.println("==============================");
            System.out.println("     FILE SERVER STARTED");
            System.out.println("==============================");

            System.out.println("RMI Registry Port: 1099");
            System.out.println("Waiting for client file transfer...");

        } catch (Exception e) {

            System.out.println("Server Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
