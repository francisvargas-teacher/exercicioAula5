public class Cliente {
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public EspecificacaoVeiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(EspecificacaoVeiculo veiculo) {
        this.veiculo = veiculo;
    }

    private String nome;
    private String documento;
    private EspecificacaoVeiculo veiculo;

    public Cliente(String nome, String documento, EspecificacaoVeiculo veiculo){
        this.id = 1;
        this.nome = nome;
        this.documento = documento;
        this.veiculo = veiculo;

    }
}

