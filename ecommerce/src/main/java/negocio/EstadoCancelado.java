package negocio;

public class EstadoCancelado implements EstadoPedido{

    private Pedido pedido;

    public EstadoCancelado (Pedido pedido){
        this.pedido = pedido;
    }

    @Override
    public EstadoPedido processarPagamento(int indiceItem, double valor) {
        System.out.println("Este pedido já foi cancelado!");
        return this;
    }

    @Override
    public EstadoPedido enviarItem() {
        System.out.println("Este pedido foi cancelado e não pode ser enviado!");
        return this;
    }

    @Override
    public EstadoPedido cancelarPedido() {
        System.out.println("Este pedido já está cancelado!");
        return this;
    }

    @Override
    public EstadoPedido receberItem(int indiceItem) {
        System.out.println("Não é possível cancelar o item depois de enviado!");
        return this;
    }

    @Override
    public EstadoPedido relatarProblemaNaEntrega() {
        System.out.println("O pedido já foi cancelado, portanto nem foi entregue.");
        return this;
    }
}
