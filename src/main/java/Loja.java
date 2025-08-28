import java.util.ArrayList;

public class Loja implements ICadastro{
    //Atributos
    private ArrayList<Cliente>clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;

    //Construtor
     public Loja(){
         this.clientes = new ArrayList<>();
         this.funcionarios = new ArrayList<>();
         this.vendas = new ArrayList<>();
         this.estoque = new Estoque();
     }   
    
   
    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String cep,String estado) {
         //CRIAR O OBJETO ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        //CRIAR O OBJETO  CLIENTE
        Cliente cliente = new Cliente(nome,cpf,endereco);   
        //ADICIONAR O CLIENTE NA LISTA
        clientes.add(cliente);
        //MENSAGEM
        System.out.println("Cliente"+nome+" cadastrado com sucesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);
        estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        Calca calca = new Calca(nome, preco, tamanho, quantidadeEstoque);
        estoque.adicionarCalca(calca);
    }
   
    @Override
    public void cadastrarFuncionario(String rua, String  numero, String bairro, String estado, String cep,String cidade, String nome, String cpf, String cargo, double salario) {
        //Instanciar endereco
        Endereco endereco = new Endereco(rua, numero, bairro, estado, cep, cidade);
        //Instanciar funcionario
        Funcionario funcionario = new Funcionario(nome,cpf,endereco,cargo,salario);
        funcionarios.add(funcionario);
        System.out.println("Funcionario "+nome+" cadastrado com sucesso. ");    }

   //METODO REALIZAR VENDA
    public void realizarVenda(Venda v){
        v.finalizarVenda();
        if(v.getTotal()>0){
        //adicionar a venda ao historico geral da loja
        this.vendas.add(v);
        //conectamos a venda ao cliente
        Cliente clienteDaVenda = v.getCliente();//obtem o cliente da veda
        if(clienteDaVenda != null){
            clienteDaVenda.adicionarCompra(v);
        }
            System.out.println("A venda foi registrada com sucesso ");
            System.out.println(v.exibirDetalhes());
        }
        
    
    
    }
    //METODO PARA LISTAR CLIENTE
    public void listarClientes(){
        System.out.println("---Lista de Clientes---");
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado");
        }else{
            for(Cliente c : clientes){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
     public void listarFuncionarios(){
         System.out.println("---Lista de Funcionarios---");
         if(funcionarios.isEmpty()){
             System.out.println("Nenhum funcionario cadastrado");
         }else{
             for(Funcionario f : funcionarios){System.out.println(f.exibiDetalhes());}
         }
     }
     public void listarVendas(){
         System.out.println("---Lista de Vendas---");
         if(vendas.isEmpty()){
             System.out.println("Nenhuma venda cadastrada");
         }else{
             for(Venda v : vendas){System.out.println(v.exibirDetalhes());}
         }
     
     }
    //buscar cliente por cpf
     public Cliente buscarClientePorCpf(String cpf){
         for(Cliente c : clientes){
             if(c.getCpf().equals(cpf)){
                 return c;
             }
         }
         return null;
     }
    //buscar funcionario por cpf
     public Funcionario buscarFuncionarioPorCpf(String cpf){
         for(Funcionario f : funcionarios){
             if(f.getCpf().equals(cpf)){
                 return f;
             }
         }
        return null;
     
     }
     
     //buscar camiseta por nome
     public Camiseta buscarCamisetaPorNome(String nome){
        return estoque.buscarCamisetaPorNome(nome);
     }
     //buscar calca por nome
     public Calca buscarCalcaPorNome(String nome){
         return estoque.buscarCalcaPorNome(nome);
     }
     //consultar esotoque camisetas
     
     public void consultarEstoqueCamisetas(){
         estoque.consultarEstoqueCamisetas();
     }
     //Consultar estoque calca
     public void consultarEstoqueCalca(){
         estoque.consultarEstoqueCalca();
     }
     //repor camisetas
     public void reporEstoqueCamiseta(String nome, int quantidade){
         estoque.reporEstoqueCamiseta(nome, quantidade);
     }
     //repor calcas
     public void reporEstoqueCalca(String nome, int quantidade){
         estoque.reporEstoqueCalca(nome, quantidade);
     }
     // adicionar camiseta
     public void adicionarCamiseta(Camiseta camiseta){
         estoque.adicionarCamiseta(camiseta);
     }
     //adicionar calca
     public void adicionarCalca(Calca calca){
         estoque.adicionarCalca(calca);
     }
     
}
