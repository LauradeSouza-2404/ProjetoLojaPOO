import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venda {
    //Atributos
    private Cliente cliente;
    private Funcionario funcionario;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    //Adicionar produtos depois
    private LocalDateTime data;
    private double total;
    
    //Contrutor
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.data = LocalDateTime.now();
        this.total = 0.0;
        this.calcas = new ArrayList<>();
        this.camisetas = new ArrayList<>();
    }
    //Getter
    public double getTotal(){return total;}
    public Cliente getCliente(){return cliente;}
    public Funcionario getFuncionario(){return funcionario;}
    
    //Metodo para adicionar produto camiseta
    public void adicionarCamiseta(Camiseta c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i=0; i<quant;i++){
                this.camisetas.add(c);
        }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"X "+c.getNome()+"Adicionada a venda");
       }else{
            System.out.println("Erro, nao tem estoque"+c.getNome()+" Disponivel"+c.getQuantidadeEstoque());
        }
    }
     //Metodo adicinar calca
     public void adicionarCalca(Calca c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i=0; i<quant;i++){
                this.calcas.add(c);
        }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"X "+c.getNome()+"Adicionada a venda");
       }else{
            System.out.println("Erro, nao tem estoque"+c.getNome()+" Disponivel"+c.getQuantidadeEstoque());
        }
    }
    //Finalizar venda
     public void finalizarVenda(){
         if(this.total>0){
             System.out.println("Venda finalizada!! Total: R$"+String.format("%.2f", total));
         }else{
             System.out.println("Venda cancelada pois nenhum item foi adicionada. ");
         }
     }
            
    //Metodo exibir detalhes
    public String exibirDetalhes(){
       String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss"));
       //Cabecalho recibo
       String recibo = "=== RECIBO DE VENDA===\n";
       recibo+= "Data:"+dataFormatada+"\n";
       recibo+="Cliente:"+cliente.getNome()+"\n";
       recibo+="Funcionario:"+funcionario.getNome()+"\n";
       recibo+="--------------------------------\n";
       recibo+="Itens:\n";
       //Verificat se tem algum item
       if(camisetas.isEmpty()&&calcas.isEmpty()){
            recibo+="Sem itens na venda. \n";
            
       }else{
           //adicionar cada item no recibo
           for(Camiseta camiseta : camisetas){
               recibo += "Camiseta: "+camiseta.getNome()+"R$"+String.format("%.2f",camiseta.getPreco())+"\n";
           }
           //adicionar calca
           for (Calca calca : calcas) {
                recibo += "Calça: " + calca.getNome() + "-R$" + String.format("%.2f",
                        calca.getPreco()) + "\n";
            }
        }
       //Adicionar rodape
       recibo +="---------------------------------------";
       recibo +="Tota: R$"+String.format("%.2", total)+"\n";
       recibo += "≣≣≣≣≣≣≣≣≣≣≣≣≣≣≣≣≣≣≣≣";
       return recibo;
    }
    
}
