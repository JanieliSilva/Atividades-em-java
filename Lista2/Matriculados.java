public class Matriculados {
    public static void main(String[] args) {
    
        Aluno aluno = new Aluno("2023001", "Janieli Tainar", 5.0, 5.5, 7.0);

      
        System.out.println("----------------------------------------");
        System.out.println("Dados do Aluno:");
        System.out.println("Matrícula: " + aluno.matricula());
        System.out.println("Nome: " + aluno.getNome());
        System.out.printf("Média Parcial (MP): %.2f%n", aluno.media());
        System.out.println("----------------------------------------");

      
        double notaExameFinal = 7.0; 
        double mediaFinal = aluno.mediaFinal(notaExameFinal);

       
        double mediaParcial = aluno.media();
        if (mediaParcial >= 7.0) {
            System.out.println("Resultado: Aprovado por média. Parabéns!");
        } else if (mediaParcial < 3.0) {
            System.out.println("Resultado: Reprovado sem direito a exame final.");
        } else {
            System.out.printf("Nota do Exame Final: %.2f%n", notaExameFinal);
            System.out.printf("Média Final (MF): %.2f%n", mediaFinal);
            if (mediaFinal >= 5.0) {
                System.out.println("Resultado: Aprovado após o exame final.");
            } else {
                System.out.println("Resultado: Reprovado após o exame final.");
            }
        }
    }
}
