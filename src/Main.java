public class Main {
    public static void main(String[] args) {


        Aluno aluno1 = new Aluno("Maria", 20, "Sistemas de Informação");


        aluno1.matricular();


        aluno1.cadastrarNotas(8.5, 9.0);


        aluno1.exibirInformacoes();


        aluno1.verificarAprovacao();


        aluno1.cancelarMatricula();
    }
}