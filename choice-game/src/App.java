/*
    *Método que exibe pergunta e alternativas;
    método que coleta a resposta, faz o if e retorna; 
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Bem-vindo(a) ao Quiz de Música Pop Brasileira!");
        question();
        answer();
    }


    static void question() {
        System.out.println("Qual é a melhor artista pop do Brasil atualmente?");
        System.out.println("a) Anitta \n" + "b) Marina Sena \n" + "c) Iza \n");
    }

    static void answer() {
        Scanner scanner = new Scanner(System.in);
        String resposta = scanner.nextLine();
        String respostaCorreta = "a";
        
        
        if (resposta.equals(respostaCorreta)) {
            System.out.println("Você acertou!");
        } else {
            System.out.println("Você errou!");
            System.out.println("Resposta correta: " + respostaCorreta);
        }

        scanner.close();
    }
}
