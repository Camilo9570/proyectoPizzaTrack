public class Pizza {
    private final String nombre;
    private final String[] ingredientes; // arreglo fijo de 3 ingredientes

    public Pizza(String nombre, String[] ingredientes) {
        this.nombre = nombre;
        this.ingredientes = new String[3];
        for (int i = 0; i < 3; i++) {
            this.ingredientes[i] = ingredientes[i];
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getIngredientes() {
        String[] copia = new String[3];
        for (int i = 0; i < 3; i++) {
            copia[i] = ingredientes[i];
        }
        return copia;
    }

    @Override
    public String toString() {
        return "Pizza: " + nombre + " | Ingredientes: "
                + ingredientes[0] + ", " + ingredientes[1] + ", " + ingredientes[2];
    }
}
