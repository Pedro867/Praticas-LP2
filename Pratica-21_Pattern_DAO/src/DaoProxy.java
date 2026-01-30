import java.util.ArrayList;

public class DaoProxy implements DaoInterface {
    private DaoImpl dao;
    private static DaoProxy proxy;

    public static DaoProxy getInstance() {
        if(proxy == null) {
            proxy = new DaoProxy();
        }
        return proxy;
    }

    private DaoProxy() {
        dao = new DaoImpl();
    }

    @Override
    public ArrayList<String> imprimePessoas() {
        
        ArrayList<String> pessoasDaTabela =  dao.imprimePessoas();

        if (pessoasDaTabela.size() > 10) {
            System.out.println("Imprimindo somente 10 registros...");
            ArrayList<String> pessoasDaTabelaReduzida = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                pessoasDaTabelaReduzida.add(pessoasDaTabela.get(i));
            }
            return pessoasDaTabelaReduzida;
        } else {
            System.out.println("Imprimindo todos os registros...");
            return pessoasDaTabela;
        }
    }

    @Override
    public ArrayList<String[]> getAllPessoasString() {

        ArrayList<String[]> arrayPessoas = dao.getAllPessoasString();

        if (arrayPessoas.size() > 10) {

            System.out.println("Imprimindo somente 10 registros...");
            ArrayList<String[]> pessoasDaTabelaReduzida = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                pessoasDaTabelaReduzida.add(arrayPessoas.get(i));
            }
            return pessoasDaTabelaReduzida;

        } else {

            System.out.println("Imprimindo todos os registros...");
            return arrayPessoas;

        }

    }

    @Override
    public ArrayList<Pessoa> getAllPessoas() {
        return dao.getAllPessoas();
    }

    @Override
    public void updatePessoa(int index, Pessoa pessoa) {
        dao.updatePessoa(index, pessoa);
    }

    @Override
    public void deletePessoa(int index) {
        dao.deletePessoa(index);
    }

    // @Override
    // public void addPessoa(Pessoa pessoa) {
    //     String sql = "INSERT INTO pessoal (matricula, nome, email, senha, cargo, turma, setor) VALUES (?, ?, ?, ?, ?, ?, ?)";

    //     try {
    //         try (PreparedStatement statement = ConexaoMaisSimples.getInstance().prepareStatement(sql)) {
    //             statement.setInt(1, pessoa.getMatricula());
    //             statement.setString(2, pessoa.getNome());
    //             statement.setString(3, pessoa.getEmail());
    //             statement.setString(4, pessoa.getSenha());
    //             statement.setString(5, pessoa.getCargo());
    //             statement.setString(6, pessoa.getTurma());
    //             statement.setString(7, pessoa.getSetor());

    //             statement.execute();
    //             // System.out.println("Pessoa adicionada!");
    //             //ADICIONA PESSOA NO ARRAY
    //             pessoas.add(pessoa);

    //             statement.close();
    //         }
    //     } catch (SQLException e) {
    //         e.printStackTrace();
    //     }
    // }
}
