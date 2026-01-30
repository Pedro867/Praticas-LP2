package chat;

import java.rmi.Naming;
import java.util.Scanner;

public class ChatUser {
  // constructor
  public ChatUser() {
  }

  public static void main(String args[]) {

    Scanner scanner = new Scanner(System.in);
    boolean encerrou = false;
    Chat remoteChat;

    try {
      remoteChat = (Chat) Naming.lookup("rmi://localhost/ChatServer");
      String mensagem, resposta;
      while (!encerrou) {
        System.out.print("Digite uma mensagem para o servidor: ");
        mensagem = scanner.nextLine();

        if (mensagem.equals( "!exit")) {
          encerrou = true;
          break;
        }

        resposta = remoteChat.mandaMensagem(mensagem); 

        if (resposta.equals( "!exit")) {
          encerrou = true;
          break;
        }

        System.out.println("Resposta do Servidor: " + resposta);
      }

    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      scanner.close();
    }

    // fim
  }

}
