public class GestionPedidos {
    private final StackPizza pilaPrincipal; // Undo
    private final StackPizza pilaSecundaria; // Redo

    public GestionPedidos() {
        this.pilaPrincipal = new StackPizza();
        this.pilaSecundaria = new StackPizza();
    }

    public void registrarPizza(Pizza pizza) {
        pilaPrincipal.push(pizza);
        // Al registrar un nuevo pedido, el historial de rehacer se invalida
        pilaSecundaria.clear();
    }

    public Pizza deshacer() {
        Pizza ultimo = pilaPrincipal.pop();
        if (ultimo != null) {
            pilaSecundaria.push(ultimo);
        }
        return ultimo;
    }

    public Pizza rehacer() {
        Pizza recuperado = pilaSecundaria.pop();
        if (recuperado != null) {
            pilaPrincipal.push(recuperado);
        }
        return recuperado;
    }

    public Pizza pedidoActual() {
        return pilaPrincipal.peek();
    }

    public boolean hayPedidos() {
        return !pilaPrincipal.isEmpty();
    }

    public boolean hayPedidosDeshechos() {
        return !pilaSecundaria.isEmpty();
    }
}
