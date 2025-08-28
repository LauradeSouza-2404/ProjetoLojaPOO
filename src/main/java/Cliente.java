import java.util.ArrayList;
public class Cliente extends Pessoa {
    //Atributo adicional
    private ArrayList<Venda> historicoCompras;

    public Cliente(String nome, String cpf, Endereco endereco) {
        super(nome, cpf, endereco);
        this.historicoCompras = new ArrayList <Venda>();
    }
    //Metodo adcionar compra
   public void adicionarCompra(Venda venda){
       historicoCompras.add(venda);
   }
   //Listar compras
  public void listarCompras() {
        System.out.println("Historico de compras de " + getNome() + ":");
        if (historicoCompras.isEmpty()) {
            System.out.println("Nenhuma compra registrada");
        } else {
            for (Venda venda : historicoCompras) {
                System.out.println(venda.exibirDetalhes());
            }
        }

    }
    //Metodo exibir detalhes
    
   public String exibirDetalhes(){
       return super.exibirDetalhes() + ", Numero de compras" +historicoCompras.size();
   }
   
}
