
public class Aluno {
    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;

    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public boolean isMatriculado() {
        return matriculado;
    }

    public void setMatriculado(boolean matriculado) {
        this.matriculado = matriculado;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public void matricular() {
        if(!matriculado) {
            matriculado = true;
            System.out.println("Aluno matriculado com sucesso!");
        } else {
            System.out.println("Aluno já está matriculado.");
        }
    }

    public void cancelarMatricula() {
        if(matriculado) {
            matriculado = false;
            System.out.println("Matrícula cancelada.");
        } else {
            System.out.println("Aluno já está com matrícula inativa.");
        }
    }

    public String verificarMaioridade() {
        if(idade >= 18) {
            return "Aluno é maior de idade e pode participar de cursos noturnos.";
        } else {
            return "Aluno é menor de idade.";
        }
    }

    public void cadastrarNotas(double n1, double n2) {
        this.nota1 = n1;
        this.nota2 = n2;
        System.out.println("Notas cadastradas com sucesso!");
    }

    /**
     * Calcula a média das notas.
     * Retorna Double.NaN se as notas ainda não foram cadastradas (ambas iguais a 0.0).
     */
    public double calcularMedia() {
        if (this.nota1 == 0.0 && this.nota2 == 0.0) {
            return Double.NaN; // sentinel mais apropriado que 0.0
        }
        return (this.nota1 + this.nota2) / 2.0;
    }

    public void verificarAprovacao() {
        double media = calcularMedia();
        if (Double.isNaN(media)) {
            System.out.println("Notas não cadastradas.");
        } else if (media >= 7.0) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("=== INFORMAÇÕES DO ALUNO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matriculado: " + (matriculado ? "Sim" : "Não"));
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        double media = calcularMedia();
        if (Double.isNaN(media)) {
            System.out.println("Média: Notas não cadastradas.");
        } else {
            System.out.println(String.format("Média: %.2f", media));
        }
    }
}
