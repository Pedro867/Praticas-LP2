import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class DaoImpl implements DaoInterface {
    private ArrayList<Pessoa> pessoas;
    private ArrayList<String[]> lista;

    public DaoImpl() {
        this.pessoas = new ArrayList<>();
        this.lista = new ArrayList<>();
        String caminhoDados = "tabela.csv";

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(caminhoDados)))) {
			String linha;
			br.readLine(); // Pular o cabe�alho
			while ((linha = br.readLine()) != null) {
				lista.add(linha.split(";",-1));
                String[] campos;
				campos = linha.split(";",-1);
                pessoas.add(new Pessoa(Integer.parseInt(campos[0]), campos[1], campos[2], campos[3], campos[4], campos[5], campos[6]));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

    @Override
    public ArrayList<String> imprimePessoas() {
        ArrayList<String> printPessoas = new ArrayList<>();
        printPessoas.add("matricula;nome;email;senha;cargo;turma;setor");
        for (Pessoa pessoa : pessoas) {
            printPessoas.add(pessoa.toString());
        }
        return printPessoas;
    }

    @Override
    public ArrayList<String[]> getAllPessoasString() {
		return lista;
    }

    @Override
    public ArrayList<Pessoa> getAllPessoas() {
        return pessoas;
    }

    @Override
    public void updatePessoa(int index, Pessoa pessoa) {
        pessoas.remove(index);//apaga a pessoa com esse index
        pessoas.add(index, pessoa);//coloca uma pessoa nova nesse mesmo index
        salvarPessoas();
    }

    @Override
    public void deletePessoa(int index) {
        pessoas.remove(index);//apaga a pessoa com esse index
        salvarPessoas();
    }

    private void salvarPessoas() {
        String caminhoSalvar = "tabelasSalvas.csv";
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(caminhoSalvar)))) {
			bw.write("matricula;nome;email;senha;cargo;turma;setor\n");
			for (Pessoa pessoa : pessoas) {
				bw.write(pessoa.toString());
				bw.newLine();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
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
