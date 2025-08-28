public class Camiseta extends Produto {
    
    public Camiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    public String exibirDetalhes(){
        return"Camiseta:"+super.exibirDetlahes();
    }
}
