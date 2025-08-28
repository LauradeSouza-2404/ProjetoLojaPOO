public interface ICadastro {
    //QUATRO CONTRATOS
    
    //CADASTRAR CLIENTE
    void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String cep,String estado);
    //CADASTRAR FUNCIONARIO
    void cadastrarFuncionario(String rua, String  numero, String bairro, String estado, String cep,String cidade, String nome, String cpf, String cargo, double salario);
    
    //CADASTRAR CAMISETA
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);
    
    //CADASTRAR CALCA
    void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
    
}
