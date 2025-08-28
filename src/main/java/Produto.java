public abstract class Produto {
    //Atributos
    private String nome;
    private double preco;
    private String tamanho;
    private int quantidadeEstoque;
    
    public Produto(String nome, double preco, String tamanho,int quantidadeEstoque){
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.tamanho = tamanho;
        
    }
    //getter
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    
    public String getTamanho() {
        return tamanho;
    }
      public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
    //Metodo diminuir estoque
    public boolean diminuirEstoque(int quantidade){
        if(quantidade>0 && quantidade <=this.quantidadeEstoque){
            int novoEstoque = this.quantidadeEstoque - quantidade;
            this.setQuantidadeEstoque(novoEstoque);
            return true;
        }else{
            System.out.println("Erro: quantidade deve ser maior que zero.");
        }
        return false;
    }
    //metodo para repor estoque
    public void reporEstoque(int quantidade){
        if(quantidade > 0){
            int novoEstoque = this.quantidadeEstoque + quantidade;
            this.setQuantidadeEstoque(novoEstoque);
        }else{
            System.out.println("Erro: a quantidade deve ser maior que zero");
        }
    
    }
    //metodo para exibir detalhes
    public String exibirDetlahes(){
        return "Nome:"+nome+", preco"+preco+", quantidade"+quantidadeEstoque+", tamanho"+tamanho;
    }
}
