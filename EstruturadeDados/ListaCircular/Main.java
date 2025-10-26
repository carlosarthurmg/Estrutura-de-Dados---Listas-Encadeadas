import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaCircular lista = new ListaCircular();

        int opcao, valor;

        do {
            System.out.println("\n--- LISTA ENCADEADA CIRCULAR ---");
            System.out.println("1 - Inserir no início");
            System.out.println("2 - Inserir no final");
            System.out.println("3 - Buscar elemento");
            System.out.println("4 - Remover elemento");
            System.out.println("5 - Exibir lista");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor: ");
                    valor = sc.nextInt();
                    lista.inserirInicio(valor);
                    break;
                case 2:
                    System.out.print("Digite o valor: ");
                    valor = sc.nextInt();
                    lista.inserirFim(valor);
                    break;
                case 3:
                    System.out.print("Digite o valor para buscar: ");
                    valor = sc.nextInt();
                    System.out.println(lista.buscar(valor)
                        ? "Elemento encontrado!"
                        : "Elemento não encontrado.");
                    break;
                case 4:
                    System.out.print("Digite o valor para remover: ");
                    valor = sc.nextInt();
                    lista.remover(valor);
                    break;
                case 5:
                    lista.exibir();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
