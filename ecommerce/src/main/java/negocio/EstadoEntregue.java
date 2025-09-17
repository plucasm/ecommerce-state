package negocio;

public class EstadoEntregue implements EstadoPedido{

    private Pedido pedido;
    private int indiceItemEntregue;

    public EstadoEntregue(Pedido pedido, int indiceItemEntregue) {
        this.pedido = pedido;
        this.indiceItemEntregue = indiceItemEntregue;
    }

    @Override
    public EstadoPedido processarPagamento(int indiceItem, double valor) {
        System.out.println("Item já foi entregue!");
        return this;
    }

    @Override
    public EstadoPedido enviarItem() {
        System.out.println("Item já foi entregue!");
        return this;
    }

    @Override
    public EstadoPedido receberItem(int indiceItem) {
        System.out.println("Item já foi entregue!");
        return this;
    }

    @Override
    public EstadoPedido cancelarPedido() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelarPedido'");
    }

    @Override
    public EstadoPedido relatarProblemaNaEntrega() {
        System.out.println("Problema na entrega do item " + 
        pedido.getItens().get(indiceItemEntregue) + " será reportado!");
        return new EstadoProblemaEntrega(pedido, indiceItemEntregue, indiceItemEntregue);
    }
    
}
