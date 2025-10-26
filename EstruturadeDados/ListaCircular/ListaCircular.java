public class ListaCircular {
    private Node inicio;
    private Node fim;

    public ListaCircular() {
        this.inicio = null;
        this.fim = null;
    }

    // Inserir no início
    public void inserirInicio(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = fim = novo;
            fim.proximo = inicio;
        } else {
            novo.proximo = inicio;
            inicio = novo;
            fim.proximo = inicio;
        }
    }

    // Inserir no final
    public void inserirFim(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = fim = novo;
            fim.proximo = inicio;
        } else {
            fim.proximo = novo;
            fim = novo;
            fim.proximo = inicio;
        }
    }

    // Buscar elemento
    public boolean buscar(int valor) {
        if (inicio == null) return false;

        Node atual = inicio;
        do {
            if (atual.valor == valor) return true;
            atual = atual.proximo;
        } while (atual != inicio);

        return false;
    }

    // Remover elemento
    public void remover(int valor) {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        Node atual = inicio;
        Node anterior = fim;
        boolean encontrado = false;

        do {
            if (atual.valor == valor) {
                encontrado = true;
                break;
            }
            anterior = atual;
            atual = atual.proximo;
        } while (atual != inicio);

        if (!encontrado) {
            System.out.println("Elemento não encontrado.");
            return;
        }

        if (atual == inicio && atual == fim) { // único elemento
            inicio = fim = null;
        } else if (atual == inicio) { // remove o primeiro
            inicio = inicio.proximo;
            fim.proximo = inicio;
        } else if (atual == fim) { // remove o último
            fim = anterior;
            fim.proximo = inicio;
        } else { // remove do meio
            anterior.proximo = atual.proximo;
        }

        System.out.println("Elemento " + valor + " removido.");
    }

    // Exibir todos os elementos
    public void exibir() {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        Node atual = inicio;
        System.out.print("Lista Circular: ");
        do {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        } while (atual != inicio);
        System.out.println();
    }
}
