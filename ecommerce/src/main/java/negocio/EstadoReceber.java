package negocio;

public class EstadoReceber implements EstadoPedido{

    private Pedido pedido;
    private int indiceItemEsperado;

    public EstadoReceber (Pedido pedido, int indiceItemEsperado){
        this.pedido = pedido;
        this.indiceItemEsperado = indiceItemEsperado;
    }

    @Override
    public EstadoPedido processarPagamento(int indiceItem, double valor) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'processarPagamento'");
    }

    @Override
    public EstadoPedido enviarItem() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'enviarItem'");
    }

    @Override
    public EstadoPedido receberItem(int indiceItem) {
        if(indiceItemEsperado == indiceItem){
            System.out.println("O item " + pedido.getItens().get(indiceItem) + " foi entregue!");
            return new EstadoEntregue(pedido, indiceItem);
        } else {
            System.out.println("ERRO: Item recebido não corresponde ao item enviado!");
            return new EstadoProblemaEntrega(pedido, indiceItemEsperado, indiceItem);
        }
    }

    @Override
    public EstadoPedido cancelarPedido() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cancelarPedido'");
    }

    @Override
    public EstadoPedido relatarProblemaNaEntrega() {
        System.out.println("O produto ainda não foi entregue.");
        return this;
    }
    
}
