public class Carro {

    private String nome;
    private double preco;

    public Carro(String nomeCarro, double precoCarro) {
        nome = nomeCarro;
        preco = precoCarro;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
