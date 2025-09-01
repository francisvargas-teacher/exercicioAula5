import java.util.Set;

public class Peca implements CompativelComVeiculo{
    private int codigo;
    private String nome;
    private double preco;
    private int estoque;
    private Set<String> marcasSuportadas;
    private int anoMin;
    private int anoMax;
    private String descricao;

    public Peca(int codigo, String nome, double preco, int estoque, Set<String> marcasSuportadas, int anoMin, int anoMax, String descricao){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.marcasSuportadas = marcasSuportadas;
        this.anoMin = anoMin;
        this.anoMax = anoMax;
        this.descricao = descricao;
    }
    public void validaCompat(){

    }
    public boolean compativel(EspecificacaoVeiculo veiculo){
        return true;
    }
    public String getDescricao(){
        return this.descricao;
    }
}
