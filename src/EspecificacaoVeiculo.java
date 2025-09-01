public class EspecificacaoVeiculo {
    private String marca;
    private String modelo;
    private int ano;
    private double motorizacao;

    public void resumo(){
        System.out.println("Carro de Marca" + this.marca + "modelo " + this.modelo + "de ano " + this.ano + "com a seguinte motorizacao " + this.motorizacao);
    }
    public EspecificacaoVeiculo(String marca, String modelo, int ano, double motorizacao){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.motorizacao = motorizacao;
    }
}
