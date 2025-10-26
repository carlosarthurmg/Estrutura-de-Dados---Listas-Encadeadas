public class ListaDupla {
    private Node inicio;
    private Node fim;

    public ListaDupla() {
        this.inicio = null;
        this.fim = null;
    }

    // Inserir no início
    public void inserirInicio(int valor) {
        Node novo = new Node(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    // Inserir no final
    public void inserirFim(int valor) {
        Node novo = new Node(valor);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    // Buscar elemento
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

        Node atual = inicio;

        while (atual != null && atual.valor != valor) {
            atual = atual.proximo;
        }

        if (atual == null) {
            System.out.println("Elemento não encontrado.");
            return;
        }

        if (atual == inicio) {
            inicio = inicio.proximo;
            if (inicio != null) inicio.anterior = null;
        } else if (atual == fim) {
            fim = fim.anterior;
            if (fim != null) fim.proximo = null;
        } else {
            atual.anterior.proximo = atual.proximo;
            atual.proximo.anterior = atual.anterior;
        }

        System.out.println("Elemento " + valor + " removido.");
    }

    // Exibir lista do início ao fim
    public void exibirInicioFim() {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        Node atual = inicio;
        System.out.print("Lista (início → fim): ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

    // Exibir lista do fim ao início
    public void exibirFimInicio() {
        if (fim == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        Node atual = fim;
        System.out.print("Lista (fim → início): ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.anterior;
        }
        System.out.println();
    }
}
