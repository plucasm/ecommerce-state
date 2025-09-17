package negocio;

public interface EstadoPedido {

    public EstadoPedido processarPagamento(int indiceItem,double valor);
    
    public EstadoPedido enviarItem();

    public EstadoPedido receberItem(int indiceItem);

    public EstadoPedido cancelarPedido();

    public EstadoPedido relatarProblemaNaEntrega();
}
