package chat;

import java.rmi.Naming;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.util.Scanner;
import java.rmi.server.UnicastRemoteObject;

public class ChatServer extends UnicastRemoteObject implements Chat {

    String mensagemRecebida, mensagemResposta;
    Scanner scanner;

    public ChatServer() throws RemoteException {
        scanner = new Scanner(System.in);
    }

    static boolean minhaVez = false;

    public String mandaMensagem(String mensagem) throws RemoteException{
        mensagemRecebida = mensagem;
        System.out.println("Mensagem recebida: " + mensagem);
        System.out.print("Mensagem de resposta: ");
        mensagemResposta = scanner.nextLine();
        return "Resposta: " + mensagemResposta;
    }

    
    public static void main(String[] args) {
        ChatServer chat;
		try {
			System.setProperty("java.rmi.server.hostname", "localhost");
			chat = new ChatServer();
			LocateRegistry.createRegistry(1099);
			Naming.bind("rmi://localhost/ChatServer", (Remote) chat);			
			System.out.println("Chat rodando!");
            
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
}
