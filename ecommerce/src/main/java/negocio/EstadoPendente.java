package negocio;

public class EstadoPendente implements EstadoPedido{

    private Pedido pedido;

    public EstadoPendente(Pedido pedido){
        this.pedido = pedido;
    }

    @Override
    public EstadoPedido processarPagamento(int indiceItem, double valor) {
        System.out.println("===================");
        if(indiceItem < 0 || indiceItem >= pedido.getValores().size()){
            System.out.println("Indice de item inválido!");
            return new EstadoCancelado(pedido);
        }

        double valorItem = pedido.getValores().get(indiceItem);

        if(valor == valorItem){
            System.out.println("Pagamento recebido. O item " + pedido.getItens().get(indiceItem) + " será enviado!");
            return new EstadoEnviado(pedido, indiceItem);
        } else {
            System.out.println("Valor incorreto. Pedido será cancelado.");
            return new EstadoCancelado(pedido);
        }
    }

    @Override
    public EstadoPedido enviarItem() {
        System.out.println("Não é possível enviar o item. O pagamento ainda não foi realizado!");
        return this;
    }

    @Override
    public EstadoPedido cancelarPedido() {
        System.out.println("=======================");
        System.out.println("Pedido cancelado durante processo de pagamento!");
        return new EstadoCancelado(pedido);
    }

    @Override
    public EstadoPedido receberItem(int indiceItem) {
        System.out.println("=======================");
        System.out.println("Não é possível receber o item em processo de pagamento!");
        return this;
    }

    @Override
    public EstadoPedido relatarProblemaNaEntrega() {
        System.out.println("=======================");
        System.out.println("O pagamento ainda não foi realizado e o pedido não foi enviado!");
        return this;
    }
}
