import java.util.Locale;

public class Acessorio implements CompativelComVeiculo{
    private String sku;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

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

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public String getMarcaCompat() {
        return marcaCompat;
    }

    public void setMarcaCompat(String marcaCompat) {
        this.marcaCompat = marcaCompat;
    }

    public String getModeloCompat() {
        return modeloCompat;
    }

    public void setModeloCompat(String modeloCompat) {
        this.modeloCompat = modeloCompat;
    }

    public int getAnoMin() {
        return anoMin;
    }

    public void setAnoMin(int anoMin) {
        this.anoMin = anoMin;
    }

    public int getAnoMax() {
        return anoMax;
    }

    public void setAnoMax(int anoMax) {
        this.anoMax = anoMax;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    private String nome;
    private double preco;
    private int estoque;
    private String marcaCompat;
    private String modeloCompat;
    private int anoMin;
    private int anoMax;
    private String descricao;


    public Acessorio(String sku, String nome, double preco, int estoque, String marcaCompat, String modeloCompat, int anoMin, int anoMax, String descricao){
        this.sku = sku;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.marcaCompat = marcaCompat;
        this.modeloCompat = modeloCompat;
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
