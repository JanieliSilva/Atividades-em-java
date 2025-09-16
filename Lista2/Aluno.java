public class Aluno {

    private String matricula;
    private String nome;
    private double p1;
    private double p2;
    private double t;

    public Aluno(String matricula, String nome, double p1, double p2, double t) {
        this.matricula = matricula;
        this.nome = nome;
        this.p1 = p1;
        this.p2 = p2;
        this.t = t;
    }a

    public double media() {
        double pesoP1 = 2.5;
        double pesoP2 = 2.5;
        double pesoT = 2.0;
        double somaPesos = pesoP1 + pesoP2 + pesoT;

        return (this.p1 * pesoP1 + this.p2 * pesoP2 + this.t * pesoT) / somaPesos;
    }

    public double mediaFinal(double notaEf) {
        double mp = this.media();


        if (mp < 3 || mp >= 7) {
            return 0.0;
        }

        return (mp * 6 + notaEf * 4) / 10;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getP1() {
        return p1;
    }

    public double getP2() {
        return p2;
    }

    public double getT() {
        return t;
    }
}
