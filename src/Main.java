import java.util.Scanner;
import java.util.Set;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe a marca do veiculo");
        String marca = sc.nextLine();
        System.out.println("Informe o modelo do veiculo");
        String modelo = sc.nextLine();
        System.out.println("Informe o ano do veiculo");
        int ano = sc.nextInt();
        sc.nextLine();
        System.out.println("Informa a motorização do veiculo");
        double motorizacao = sc.nextDouble();
        sc.nextLine();

        EspecificacaoVeiculo veiculo = new EspecificacaoVeiculo(marca,modelo, ano,motorizacao);
        Cliente c1 = new Cliente("Francis","232323123",veiculo);

        Acessorio acessorio1 = new Acessorio("2323abb","Retrovisor XPTO", 8.90,4,"Marca XPTO","Modelo XPTO",2012,2017,"Descricao");
        Peca peca1 = new Peca(23423,"Bucha",9.90,7,Set.of("Chevrolet"),2014,2018,"Descricao");
        Peca peca2 = new Peca(23425,"Amortecedor",102.90,7,Set.of("Chevrolet"),2014,2021,"Descricao");

        ItemPedido item1 = new ItemPedido(peca1,2,9.78,8.8);
        ItemPedido item2 = new ItemPedido(acessorio1,4,8.78,5.25);
        Pedido pedido1 = new Pedido(1,c1,List.of(item1,item2),true,8.7);

        ItemPedido item3 = new ItemPedido(peca2,4,102.90,8.25);
        pedido1.adicionarItem(item3);
        pedido1.aplicarDesconto(17.5);
        pedido1.fecharCancelarPedido();
        double totais = pedido1.calcularTotaisComdesContoPedido();
        double totaisComDesconto = pedido1.calcularTotalComTodosDescontos();
        double totaisSemDesconto = pedido1.calcularTotaisSemDesconto();
        System.out.println("Totais sem desconto " + totaisSemDesconto);
        System.out.println("Totais com desconto no pedido somente " + totais);
        System.out.println("Totais com todos os descontos" + totaisComDesconto);
    }
}