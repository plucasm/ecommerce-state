package negocio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Pedido {
    
    private EstadoPedido estadoAtual;
    private List<String> itens;
    private List<Double> valores;
    
    public Pedido() {
        this.estadoAtual = new EstadoPendente(this);
        this.itens = new ArrayList<>(Arrays.asList("Camiseta masculina", "Cropped", "Calça Jeans"));
        this.valores = new ArrayList<>(Arrays.asList(49.99, 39.99, 89.99));
    }

    public EstadoPedido getEstadoAtual() {
        return estadoAtual;
    }

    public void processarPagamento(int indiceItem, double valor){
        this.estadoAtual = this.estadoAtual.processarPagamento(indiceItem, valor);
    }

    public void enviarItem(){
        this.estadoAtual = this.estadoAtual.enviarItem();
    }

    public void receberItem(int indiceItem){
        this.estadoAtual = this.estadoAtual.receberItem(indiceItem);
    }

    public void cancelarPedido () {
        this.estadoAtual = this.estadoAtual.cancelarPedido();
    }

    public void relatarProblemaNaEntrega(){
        this.estadoAtual = this.estadoAtual.relatarProblemaNaEntrega();
    }
    
    public List<String> getItens() {return itens;}
    public List<Double> getValores() {return valores;}  
    public void setEstado(EstadoPedido estadoPedido) {this.estadoAtual = estadoPedido;}
}
