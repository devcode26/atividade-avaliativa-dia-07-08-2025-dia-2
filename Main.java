public class Main {

    static class Restaurante {
    String nome;
    double avaliacao;

    Restaurante(String nome, double avaliacao) {
    this.nome = nome;
    this.avaliacao = avaliacao;
        }
    }

    public static void main(String[] args) {
    Restaurante[] restaurantes = new Restaurante[5];
    restaurantes[0] = new Restaurante("Restaurante a", 4.5);
    restaurantes[1] = new Restaurante("Restaurante b", 3.8);
    restaurantes[2] = new Restaurante("Restaurante c", 4.2);
    restaurantes[3] = new Restaurante("Restaurante d", 5.0);
    restaurantes[4] = new Restaurante("Restaurante e", 4.4);

    System.out.println("Restaurantes com avaliação maior que 4:");
    for (Restaurante restaurante : restaurantes) {
    if (restaurante.avaliacao > 4) {
    System.out.println(restaurante.nome + " - " + restaurante.avaliacao);
    }
}

    double somaAvaliacoes = 0;
    for (Restaurante restaurante : restaurantes) {
    somaAvaliacoes += restaurante.avaliacao;
}
    double mediaAvaliacoes = somaAvaliacoes / restaurantes.length;

    System.out.println("Média das avaliações: " + mediaAvaliacoes);
    }
}