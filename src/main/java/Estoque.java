import java.util.ArrayList;

public class Estoque {
    //Atributos
    private ArrayList<Camiseta> estoqueCamisetas;
    private ArrayList<Calca> estoqueCalcas;
    
    //Construtor
    public Estoque(){
        this.estoqueCalcas= new ArrayList<Calca>();
        this.estoqueCamisetas = new ArrayList<Camiseta>();
    }
    //Metodo para adicionar camiseta
    public void adicionarCamiseta(Camiseta camiseta){
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+"adicionada ao estoque.");
    }
    //Metodo para busca camiseta por nome
    public Camiseta buscarCamisetaPorNome(String nome){
        for(Camiseta c : estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome)){
         
            
                return c;
            }
        }
        return null;
        
    }
    //Adicionar calca
    public void adicionarCalca(Calca calca){
        estoqueCalcas.add(calca);
        System.out.println("Calca adicionado com sucesso"+ calca.getNome()+ "adicionado ao estoque");
    }
    //Metodo para consultar estoque de camietas 
    public void consultarEstoqueCamisetas(){
        System.out.println("----Estoque de Camisetas----");
        if(estoqueCamisetas.isEmpty()){
            System.out.println("Nenhuma camiseta em estoque.");
        }else{
            for(Camiseta c : estoqueCamisetas){
                System.out.println(c.exibirDetalhes());
            }
            
        }
    }
    //metodo para repor estoque camiseta
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Camiseta nao encontrada no estoque.");
        
        }
    }
    //Buscar calca pelo nome
    public Calca buscarCalcaPorNome(String nome){
        for(Calca c : estoqueCalcas){
            if(c.getNome().equalsIgnoreCase(nome)){
         
            
                return c;
            }
        }
        return null;
        
    }
    
    // consultar estoque de calcas
     public void consultarEstoqueCalca(){
        System.out.println("----Estoque de Calcas----");
        if(estoqueCalcas.isEmpty()){
            System.out.println("Nenhuma calca em estoque.");
        }else{
            for(Calca c : estoqueCalcas){
                System.out.println(c.exibirDetalhes());
            }
            
        }
    }
    //repor o estoque de calcas
      public void reporEstoqueCalca(String nome, int quantidade){
        Calca c = buscarCalcaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Calca nao encontrada no estoque.");
        
        }
    } 
}
