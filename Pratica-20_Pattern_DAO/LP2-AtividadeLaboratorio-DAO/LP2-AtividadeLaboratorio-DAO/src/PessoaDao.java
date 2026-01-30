import java.util.ArrayList;

// O USUARIO SO PODE VER ESSES METODOS, TODO O RESTO É ABSTRATO PARA ELE
public interface PessoaDao {
    public ArrayList<Pessoa> getAllPessoas();
    public void updatePessoa(int matricula, Pessoa pessoa);
    public void deletePessoa(int matricula);
    public void addPessoa(Pessoa pessoa);
}
