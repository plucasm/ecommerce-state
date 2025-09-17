package negocio;

public class EstadoProblemaEntrega implements EstadoPedido{

    private Pedido pedido;
    private int indiceItemEsperado;
    private int indiceItemRecebido;

    public EstadoProblemaEntrega(Pedido pedido, int indiceItemEsperado, int indiceItemRecebido){
        this.pedido = pedido;
        this.indiceItemEsperado = indiceItemEsperado;
        this.indiceItemRecebido = indiceItemRecebido;
    }
    
    @Override
    public EstadoPedido processarPagamento(int indiceItem, double valor) {
        System.out.println("Produto já foi pago e entregue.");
        return this;
    }

    @Override
    public EstadoPedido enviarItem() {
        System.out.println("Produto já foi enviado e entregue.");
        return this;
    }

    @Override
    public EstadoPedido receberItem(int indiceItem) {
        System.out.println("Produto já foi entregue.");
        return this;
    }

    @Override
    public EstadoPedido cancelarPedido() {
        System.out.println("Produto será cancelado");
        return new EstadoCancelado(pedido);
    }

    @Override
    public EstadoPedido relatarProblemaNaEntrega() {
        if(indiceItemEsperado != indiceItemRecebido) {
            System.out.println("O problema será reportado ao canal de reclamações, entraremos em contato com maiores informações!");
            return this;
        } else {
            System.out.println("O produto que chegou é o mesmo solicitado.\nRECLAMAÇÃO CANCELADA");
            return this;
        }
    }
    
}
