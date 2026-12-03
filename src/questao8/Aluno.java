package questao8;

public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;
    private double nota3;

    public Aluno() {
        this.nome = "";
        this.nota1 = 0.0;
        this.nota2 = 0.0;
        this.nota3 = 0.0;
    }

    public Aluno(String nome, double nota1, double nota2, double nota3) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getNota1() { return nota1; }
    public void setNota1(double nota1) { this.nota1 = nota1; }

    public double getNota2() { return nota2; }
    public void setNota2(double nota2) { this.nota2 = nota2; }

    public double getNota3() { return nota3; }
    public void setNota3(double nota3) { this.nota3 = nota3; }

    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String obterSituacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            return "aprovado";
        } else if (media < 5.0) {
            return "reprovado";
        } else {
            return "em recuperação";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "Nome: %s\nNota 1: %.2f\nNota 2: %.2f\nNota 3: %.2f\nMédia: %.2f\nSituação: %s\n",
                nome, nota1, nota2, nota3, calcularMedia(), obterSituacao());
    }
}