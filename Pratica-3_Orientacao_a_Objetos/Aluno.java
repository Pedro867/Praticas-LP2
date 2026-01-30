import java.util.Scanner;

public class Aluno {
    private String nome;
    private int matricula, grupo, subturma, senha;

    public Aluno(){
        matricula = grupo = subturma = senha = 0;
        nome = "";
    }

    public Aluno(int matricula, String nome, int grupo, int subturma, int senha){
        this.matricula = matricula;
        this.nome = nome;
        this.grupo = grupo;
        this.subturma = subturma;
        this.senha = senha;
    }

    public void getData(){
        System.out.println("Matricula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Grupo: " + grupo);
        System.out.println("Subturma: " + subturma);
        System.out.print("Senha: ");
        int aux = senha;
        while (aux >= 1) {
            System.out.print('*');
            aux /= 10;
        }
        System.out.println();
    }

    public static int testaSenha(int senha, Scanner entrada){
        boolean senhaValida = false;
        do{
        System.out.println("Digite uma senha de 3 a 6 caracteres ");
        senha = entrada.nextInt();
        if(contaNumeros(senha) < 3 || contaNumeros(senha) > 6){
            System.out.println();
            System.out.println("A senha deve conter entre 3 e 6 caracteres");
            System.out.println();
        }else{
            senhaValida = true;
        }
        }while(!senhaValida);
        return senha;
    }

    public static int contaNumeros(int numero){
        int aux = numero;
        int contador = 0;
        while (aux >= 1) {
            contador++;
            aux /= 10;
        }
        return contador;
    }

    public static void main(String[] args) {
        Aluno[] alunos = new Aluno[1];
        Scanner entrada = new Scanner(System.in);
        int matricula, grupo, subturma, senha = 0;
        String nome;

        System.out.println("Seja bem vindo!");

        for (int i = 0; i < alunos.length; i++) {
            System.out.println("Digite a matricula do Aluno " + (i + 1));
            matricula = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Digite o nome do Aluno " + (i + 1));
            nome = entrada.nextLine();
            System.out.println("Digite o grupo do Aluno " + (i + 1));
            grupo = entrada.nextInt();
            System.out.println("Digite a subturma do Aluno " + (i + 1));
            subturma = entrada.nextInt();
            
            senha = testaSenha(senha, entrada);

            System.out.println();
            alunos[i] = new Aluno(matricula, nome, grupo, subturma, senha);
        }

        entrada.close();

        for (int i = 0; i < alunos.length; i++) {
            alunos[i].getData();
        }
        
    }
}