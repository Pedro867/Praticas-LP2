import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class PessoaDaoImpl implements PessoaDao {

    private ArrayList<Pessoa> pessoas;

    public PessoaDaoImpl() {
        pessoas = new ArrayList<>();

        try {

            // Acessa um banco de dados específico.
            Statement st = ConexaoMaisSimples.getInstance().createStatement();
            st.executeUpdate("USE " + "bd_pessoal");

            // Faz a consulta SQL
            String pedido = "Select * From pessoal;";

            ResultSet rs = st.executeQuery(pedido);

            String nome, email, senha, cargo, turma, setor;
            int matricula;
            // COLOCA O RESULTADO NO ARRAYLIST
            while (rs.next()) {
                matricula = rs.getInt("matricula");
                nome = rs.getString("nome");
                email = rs.getString("email");
                senha = rs.getString("senha");
                cargo = rs.getString("cargo");
                turma = rs.getString("turma");
                setor = rs.getString("setor");
                Pessoa pessoa = new Pessoa(nome, email, senha, cargo, turma, setor, matricula);
                pessoas.add(pessoa);
            }
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Pessoa> getAllPessoas() {
        return pessoas;
    }

    @Override
    public void updatePessoa(int matricula, Pessoa pessoa) {
        String sql = "UPDATE pessoal SET nome = ?, email = ?, senha = ?, cargo = ?, turma = ?, setor = ? WHERE matricula = ?";

        try {
            // 2. Usar try-with-resources para o PreparedStatement
            try (PreparedStatement statement = ConexaoMaisSimples.getInstance().prepareStatement(sql)) {
                statement.setString(1, pessoa.getNome());
                statement.setString(2, pessoa.getEmail());
                statement.setString(3, pessoa.getSenha());
                statement.setString(4, pessoa.getCargo());
                statement.setString(5, pessoa.getTurma());
                statement.setString(6, pessoa.getSetor());
                statement.setInt(7, matricula);

                int linhasAfetadas = statement.executeUpdate(); // USE executeUpdate() para DELETE/UPDATE/INSERT

                if (linhasAfetadas > 0) {
                    // System.out.println("Pessoa alterada com sucesso! Linhas afetadas: " + linhasAfetadas);

                    //ALTERA DADOS DA PESSOA DO ARRAY PARA O UPDATE
                    for (int i = 0; i < pessoas.size(); i++) {
                        if (pessoas.get(i).getMatricula() == matricula) {
                            pessoas.get(i).setNome(pessoa.getNome());
                            pessoas.get(i).setEmail(pessoa.getEmail());
                            pessoas.get(i).setSenha(pessoa.getSenha());
                            pessoas.get(i).setCargo(pessoa.getCargo());
                            pessoas.get(i).setTurma(pessoa.getTurma());
                            pessoas.get(i).setSetor(pessoa.getSetor());
                            break;
                        }
                    }
                } else {
                    System.out.println("Nenhuma pessoa encontrada com a matrícula " + matricula);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deletePessoa(int matricula) {
        String sql = "DELETE FROM pessoal WHERE matricula = ?";

        try {
            // 2. Usar try-with-resources para o PreparedStatement
            try (PreparedStatement statement = ConexaoMaisSimples.getInstance().prepareStatement(sql)) {
                statement.setInt(1, matricula);

                int linhasAfetadas = statement.executeUpdate(); // USE executeUpdate() para DELETE/UPDATE/INSERT

                if (linhasAfetadas > 0) {
                    // System.out.println("Pessoa excluída com sucesso! Linhas afetadas: " + linhasAfetadas);

                    //DELETA PESSOA EXCLUIDA DO ARRAY
                    for (int i = 0; i < pessoas.size(); i++) {
                        if (pessoas.get(i).getMatricula() == matricula) {
                            pessoas.remove(i);
                            break;
                        }
                    }
                } else {
                    System.out.println("Nenhuma pessoa encontrada com a matrícula " + matricula);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addPessoa(Pessoa pessoa) {
        String sql = "INSERT INTO pessoal (matricula, nome, email, senha, cargo, turma, setor) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            try (PreparedStatement statement = ConexaoMaisSimples.getInstance().prepareStatement(sql)) {
                statement.setInt(1, pessoa.getMatricula());
                statement.setString(2, pessoa.getNome());
                statement.setString(3, pessoa.getEmail());
                statement.setString(4, pessoa.getSenha());
                statement.setString(5, pessoa.getCargo());
                statement.setString(6, pessoa.getTurma());
                statement.setString(7, pessoa.getSetor());

                statement.execute();
                // System.out.println("Pessoa adicionada!");
                //ADICIONA PESSOA NO ARRAY
                pessoas.add(pessoa);

                statement.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
