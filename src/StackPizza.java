public class StackPizza {
    private Node top;

    public StackPizza() {
        this.top = null;
    }

    // Inserta una pizza en el tope: el nuevo nodo apunta al antiguo top,
    // y luego top pasa a ser ese nuevo nodo.
    public void push(Pizza pizza) {
        Node nuevo = new Node(pizza);
        nuevo.next = top; // puntero del nuevo nodo hacia el anterior top
        top = nuevo;      // top ahora referencia al nuevo nodo
    }

    // Retira y devuelve la pizza del tope: movemos top al siguiente nodo.
    public Pizza pop() {
        if (isEmpty()) {
            return null;
        }
        Pizza valor = top.data;
        top = top.next; // el puntero top avanza al siguiente nodo
        return valor;
    }

    public Pizza peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void clear() {
        while (!isEmpty()) {
            pop();
        }
    }
}
