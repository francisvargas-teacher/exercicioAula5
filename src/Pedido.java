import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numero;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private boolean status;
    private double descontoPedidoPercent;

    public Pedido(int numero, Cliente cliente, List<ItemPedido> itens, boolean status, double descontoPedidoPercent){
        this.numero = numero;
        this.cliente = cliente;
        this.itens = new ArrayList<>(itens);
        this.status = status;
        this.descontoPedidoPercent = descontoPedidoPercent;

    }
    public void adicionarItem(ItemPedido item){
        if(this.status == true && this.descontoPedidoPercent<=10 /*&& item.getDescontPercent()<=20 && item.getQuantidade()>0 && item.getItem().compativel(cliente.getVeiculo())*/){
            itens.add(item);
        }else{
            System.out.println("Não pode adicionar itens com status fechado/falso");
        }

    }
    public void removerItem(ItemPedido item){
        itens.remove(item);
    }
    public void aplicarDesconto(double descontoPedidoPercent){
        this.descontoPedidoPercent = descontoPedidoPercent;
    }
    public double calcularTotalComTodosDescontos(){
        return itens.stream()
                .mapToDouble(ItemPedido::calcComDesconto)
                .sum() * (1.0 - (this.descontoPedidoPercent/100));
    }
    public double calcularTotaisComdesContoPedido(){
        return itens.stream()
                .mapToDouble(ItemPedido::calcTotalBruto)
                .sum() * (1.0 - (this.descontoPedidoPercent/100));

    }
    public double calcularTotaisSemDesconto(){
        return itens.stream()
                .mapToDouble(ItemPedido::calcTotalBruto)
                .sum();

    }


    public void fecharCancelarPedido(){
        this.status = false;
    }
}
