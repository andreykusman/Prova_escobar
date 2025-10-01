package q3_observer_news;

/**
 * Demonstração da Questão 3 - Observer Pattern
 * 
 * Justificativa do uso:
 * O Observer Pattern foi utilizado para gerenciar as inscrições dos leitores nos tópicos
 * de forma automática. Quando uma nova notícia é publicada, todos os assinantes interessados
 * são notificados sem que o código do site precise controlar manualmente quem deve ser avisado.
 * Isso permite múltiplos tópicos e múltiplos leitores de forma flexível e escalável.
 */
public class Q3Main {
    public static void main(String[] args) {
        Topic politica = new Topic("Política");
        Topic esportes = new Topic("Esportes");
        Topic tecnologia = new Topic("Tecnologia");

        News joao = new News("João");
        News maria = new News("Maria");
        News ana = new News("Ana");

        politica.subscribe(joao);
        politica.subscribe(maria);

        esportes.subscribe(maria);
        esportes.subscribe(ana);

        tecnologia.subscribe(ana);

        politica.publishNews("Novo projeto de lei é aprovado.");
        esportes.publishNews("Time X venceu a final do campeonato.");
        tecnologia.publishNews("Lançado novo smartphone revolucionário.");
    }
}
