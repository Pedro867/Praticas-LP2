
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ConexaoMaisSimples {

    private static Connection connection; //singleton

    public static Connection getInstance() {
        if (connection == null) {

            // Conexão com o driver JDBC
            String nomeJDBC = "jdbc:mysql://localhost/";
            String nomeUser = "root";
            String password = "";
            try {
                Class.forName("com.mysql.jdbc.Driver");
                connection = DriverManager.getConnection(nomeJDBC, nomeUser, password);

				//usa o BD
                Statement statement = connection.createStatement();
                statement.executeUpdate("USE " + "bd_pessoal");
				statement.close();

                return connection;
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
        }
        return connection;
    }

    private ConexaoMaisSimples() {

    }

    public static void main(String[] args) {
        PessoaDao pessoasManager = new PessoaDaoImpl();

        System.out.println("------------------------------------");
        System.out.println("PESSOAS ANTES DE QUALQUER ALTERAÇÃO");
        System.out.println("------------------------------------");

        ConexaoMaisSimples.mostraDados(pessoasManager.getAllPessoas());

        System.out.println("------------------------------------");
        System.out.println();

        System.out.println("------------------------------------");
        System.out.println("PESSOAS DEPOIS DE ADICIONAR PESSOA COM MATRICULA 101");
        System.out.println("------------------------------------");

        Pessoa pessoaTeste = new Pessoa("Alisson", "alisson@gmail.com", "sapao", "DOCENTE", "", "", 101);
        pessoasManager.addPessoa(pessoaTeste); //ADICIONA
        ConexaoMaisSimples.mostraDados(pessoasManager.getAllPessoas());

        System.out.println("------------------------------------");
        System.out.println();

        System.out.println("------------------------------------");
        System.out.println("PESSOAS DEPOIS DE ALTERAR PESSOA COM MATRICULA 101");
        System.out.println("------------------------------------");

        Pessoa pessoaTesteUpdate = new Pessoa("Alisson Rodrigues", "alisson@gmail.com", "sapao", "DISCENTE", "INF3", "", 101);
        pessoasManager.updatePessoa(101, pessoaTesteUpdate); //ALTERA
        ConexaoMaisSimples.mostraDados(pessoasManager.getAllPessoas());

        System.out.println("------------------------------------");
        System.out.println();

        System.out.println("------------------------------------");
        System.out.println("PESSOAS DEPOIS DE DELETAR PESSOA COM MATRICULA 101");
        System.out.println("------------------------------------");

        pessoasManager.deletePessoa(101); //DELETA
        ConexaoMaisSimples.mostraDados(pessoasManager.getAllPessoas());

        System.out.println("------------------------------------");
        System.out.println();
    }

    public static void mostraDados(ArrayList objetos) {
        for (Object objeto : objetos) {
            System.out.println(objeto.toString());
        }
    }

}
