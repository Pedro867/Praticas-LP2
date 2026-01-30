import java.util.ArrayList;

// O USUARIO SO PODE VER ESSES METODOS, TODO O RESTO É ABSTRATO PARA ELE
public interface DaoInterface {
    public ArrayList<Pessoa> getAllPessoas();
    public ArrayList<String[]> getAllPessoasString();
    public ArrayList<String> imprimePessoas();
    public void updatePessoa(int matricula, Pessoa pessoa);
    public void deletePessoa(int matricula);
}
