package chat;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Chat extends Remote {

    public String mandaMensagem(String mensagem) throws RemoteException;
    
}
