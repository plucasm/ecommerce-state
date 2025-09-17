package apresentacao;

import negocio.EstadoCancelado;
import negocio.EstadoPedido;
import negocio.Pedido;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.processarPagamento(1, 39.99);
        pedido.enviarItem();
        pedido.receberItem(1);
        pedido.relatarProblemaNaEntrega(); //item entregue e reportado

        Pedido pedido2 = new Pedido();
        pedido2.cancelarPedido(); //Cancelado durante processo de pag

        Pedido pedido3 = new Pedido();
        pedido3.processarPagamento(2, 89.99);
        pedido3.enviarItem();
        pedido3.receberItem(1); //Erro: item recebido não corresponde

    }
}
