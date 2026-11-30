
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FileTransfer extends Remote {

    String uploadFile(String fileName, byte[] fileData)
            throws RemoteException;
}
