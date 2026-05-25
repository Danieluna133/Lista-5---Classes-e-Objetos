import java.util.Scanner;

public class MainHogwarts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar = "S";

        System.out.println("=== Bem-vindo ao Chapéu Seletor de Hogwarts ===");

        while (continuar.equalsIgnoreCase("S")) {
            System.out.print("\nNome do aluno: ");
            String nome = scanner.nextLine();

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.println("De 0 a 10, avalie as seguintes características do aluno:");
            
            System.out.print("Coragem: ");
            double coragem = scanner.nextDouble();
            
            System.out.print("Inteligência: ");
            double inteligencia = scanner.nextDouble();
            
            System.out.print("Ambição: ");
            double ambicao = scanner.nextDouble();
            
            System.out.print("Lealdade: ");
            double lealdade = scanner.nextDouble();
            
            System.out.print("Estratégia: ");
            double estrategia = scanner.nextDouble();
            
            System.out.print("Criatividade: ");
            double criatividade = scanner.nextDouble();

            // Instancia o aluno com os dados lidos
            Aluno aluno = new Aluno(nome, idade, coragem, inteligencia, ambicao, lealdade, estrategia, criatividade);

            // Calcula a casa e exibe
            aluno.calcularCasa();
            aluno.exibirInformacoes();

            // Limpa o buffer do scanner
            scanner.nextLine();

            System.out.print("Deseja classificar outro aluno? (S/N): ");
            continuar = scanner.nextLine();
        }

        System.out.println("O Chapéu Seletor encerrou seu trabalho por hoje. Malfeito feito!");
        scanner.close();
    }
}