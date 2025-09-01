public class ItemPedido {
    private CompativelComVeiculo item;

    public CompativelComVeiculo getItem() {
        return item;
    }

    public void setItem(CompativelComVeiculo item) {
        this.item = item;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitarioSnapshot() {
        return precoUnitarioSnapshot;
    }

    public void setPrecoUnitarioSnapshot(double precoUnitarioSnapshot) {
        this.precoUnitarioSnapshot = precoUnitarioSnapshot;
    }

    public double getDescontPercent() {
        return descontPercent;
    }

    public void setDescontPercent(double descontPercent) {
        this.descontPercent = descontPercent;
    }

    private int quantidade;
    private double precoUnitarioSnapshot;
    private double descontPercent;

    public ItemPedido(CompativelComVeiculo item, int quantidade, double precoUnitarioSnapshot, double descontPercent){
        this.item = item;
        this.quantidade = quantidade;
        this.descontPercent = descontPercent;
        this.precoUnitarioSnapshot = precoUnitarioSnapshot;

    }
    public double calcTotalBruto(){
        return this.precoUnitarioSnapshot * this.quantidade;
    }
    public double calcComDesconto(){
        return calcTotalBruto()*(1.0 - (this.descontPercent/100));
    }

}
