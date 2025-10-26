public class ListaSimples {
    private Node inicio;

    public ListaSimples() {
        this.inicio = null;
    }

    // Inserir no início
    public void inserirInicio(int valor) {
        Node novo = new Node(valor);
        novo.proximo = inicio;
        inicio = novo;
    }

    // Inserir no final
    public void inserirFim(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = novo;
        } else {
            Node atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
    }

    // Buscar elemento pelo valor
    public boolean buscar(int valor) {
        Node atual = inicio;
        while (atual != null) {
            if (atual.valor == valor) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    // Remover elemento
    public void remover(int valor) {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        if (inicio.valor == valor) {
            inicio = inicio.proximo;
            System.out.println("Elemento " + valor + " removido do início.");
            return;
        }

        Node atual = inicio;
        Node anterior = null;

        while (atual != null && atual.valor != valor) {
            anterior = atual;
            atual = atual.proximo;
        }

        if (atual == null) {
            System.out.println("Elemento não encontrado.");
        } else {
            anterior.proximo = atual.proximo;
            System.out.println("Elemento " + valor + " removido.");
        }
    }

    // Exibir todos os elementos
    public void exibir() {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        Node atual = inicio;
        System.out.print("Lista: ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}
