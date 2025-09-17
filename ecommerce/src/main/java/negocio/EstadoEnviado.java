package negocio;

public class EstadoEnviado implements EstadoPedido{

    private Pedido pedido;
    private int indiceItemEnviado;

    public EstadoEnviado(Pedido pedido, int indiceItemEnviado){
        this.pedido = pedido;
        this.indiceItemEnviado = indiceItemEnviado;
    }

    @Override
    public EstadoPedido processarPagamento(int indiceItem, double valor) {
        System.out.println("Este pedido já foi processado e enviado!");
        return this;
    }

    @Override
    public EstadoPedido enviarItem() {
        System.out.println("Enviando o item: " + pedido.getItens().get(indiceItemEnviado));
        System.out.println("Pedido foi finalizado!");
        return new EstadoReceber(pedido, indiceItemEnviado);
    }

    @Override
    public EstadoPedido cancelarPedido() {
        System.out.println("Não é possível cancelar, o item já foi enviado.");
        return this;
    }

    @Override
    public EstadoPedido receberItem(int indiceItem) {
        System.out.println("Item foi recém enviado.");
        return this;
    }

    @Override
    public EstadoPedido relatarProblemaNaEntrega() {
        System.out.println("O produto foi enviado recentemente, ainda não foi entregue.");
        return this;
    }
}
