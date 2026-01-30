
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoMaisSimples {

    public ConexaoMaisSimples() {

        // Conexão com o driver JDBC
        String nomeJDBC = "jdbc:mysql://localhost/discdb";
        String configTimeZone = "?useTimezone=true&serverTimezone=UTC";
        String nomeUser = "root";
        String password = "";

        try {

            //Class.forName("com.mysql.jdbc.Driver");
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con
                    = DriverManager.getConnection(nomeJDBC + configTimeZone, nomeUser, password);

            // Acessa um banco de dados específico.
            Statement st = con.createStatement();
            st.executeUpdate("USE " + "discdb");

            // Faz a consulta SQL
            // String pedido = "Select * From musica;";
            String pedido;
            pedido = "Select m.titulo, a.nome from artista a inner join disco d on a.CodArt = d.CodArt inner join faixa f on f.CodDisco = d.CodDisco inner join musica m on m.CodMus = f.CodMus group by m.CodMus order by m.CodMus";

            ResultSet rs = st.executeQuery(pedido);

            gravaArquivo(rs);// le a tabela toda e grava em arquivo

            rs.beforeFirst();// aponta pro inicio da tabela de novo

            // Mostra os resultados da consulta
            int numeroLinhas = 1;

            while (rs.next()) {
                System.out.println("REGISTRO: " + numeroLinhas);

                System.out.print("Titulo Musica: ");
                System.out.println(rs.getString("m.titulo"));

                System.out.print("Nome Artista: ");
                System.out.println(rs.getString("a.nome"));

                numeroLinhas++;
            }

            st.close();
            con.close();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {

        }

    }// construtor

    public void gravaArquivo(ResultSet rs) {
        try (FileWriter fw = new FileWriter("registros.txt");) {
            BufferedWriter bw = new BufferedWriter(fw);
            int numeroLinhas = 1;
            String linha;

            while (rs.next()) {
                linha = (String)("REGISTRO: " + numeroLinhas + "; " + "Titulo Musica: " + rs.getString("m.titulo") + "; " + "Nome Artista: " + rs.getString("a.nome") + ";");
                bw.write(linha);
                bw.newLine();
                numeroLinhas++;
            }

            bw.close();
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ConexaoMaisSimples();
    }

}
