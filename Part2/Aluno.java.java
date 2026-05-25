public class Aluno {
    private String nome;
    private int idade;
    private double coragem;
    private double inteligencia;
    private double ambicao;
    private double lealdade;
    private double estrategia; // Adicionado para calcular Sonserina
    private double criatividade; // Adicionado para calcular Corvinal
    private String casa;

    // Construtor
    public Aluno(String nome, int idade, double coragem, double inteligencia, double ambicao, 
                 double lealdade, double estrategia, double criatividade) {
        this.nome = nome;
        this.idade = idade;
        this.coragem = coragem;
        this.inteligencia = inteligencia;
        this.ambicao = ambicao;
        this.lealdade = lealdade;
        this.estrategia = estrategia;
        this.criatividade = criatividade;
    }

    // Método para calcular e definir a casa
    public void calcularCasa() {
        double pontuacaoGrifinoria = (2 * coragem) + lealdade;
        double pontuacaoSonserina = (2 * ambicao) + estrategia;
        double pontuacaoCorvinal = (2 * inteligencia) + criatividade;
        double pontuacaoLufaLufa = ((2 * lealdade) + coragem) / 3.0;

        // Descobrindo a maior pontuação
        double maiorPontuacao = Math.max(
            Math.max(pontuacaoGrifinoria, pontuacaoSonserina), 
            Math.max(pontuacaoCorvinal, pontuacaoLufaLufa)
        );

        if (maiorPontuacao == pontuacaoGrifinoria) {
            this.casa = "Grifinória";
        } else if (maiorPontuacao == pontuacaoSonserina) {
            this.casa = "Sonserina";
        } else if (maiorPontuacao == pontuacaoCorvinal) {
            this.casa = "Corvinal";
        } else {
            this.casa = "Lufa-Lufa";
        }
    }

    // Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("\n--- Resultado da Seleção ---");
        System.out.println("Aluno: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Casa selecionada: -> " + casa + " <-");
        System.out.println("----------------------------\n");
    }
}