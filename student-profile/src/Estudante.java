import java.util.Scanner;

public class Estudante {
    public String nome;
    public String curso;
    public int anoFormatura;
    public double media;
    static final int TEMPO_GRADUACAO = 10;
    
    
    public Estudante() {

    }

    public Estudante(String nome, String curso, int anoFormatura, double media) {
        this.nome = nome;
        this.curso = curso;
        this.media = media;
    }

    public void /*int*/ setAnoFormatura(/*int anoFormatura*/) {
        if (this.media >= 7) {
            this.anoFormatura = 2026;
            System.out.println("Aprovado! Ano de formatura: " + this.anoFormatura);
        } else {
            System.out.println("Retido! \n Tempo máximo de integração: " + this.TEMPO_GRADUACAO);
            System.out.println("Digite a previsão do ano de formatura: ");
            Scanner scanner = new Scanner(System.in);
            int previsaoAnoFormatura = scanner.nextInt();
            this.anoFormatura = previsaoAnoFormatura;
            System.out.println("Ano de formatura previsto: " + this.anoFormatura);

            scanner.close();
        }
    }

}




