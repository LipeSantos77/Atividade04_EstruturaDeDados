import java.util.Scanner;

//classe que representa uma pilha estática de inteiros
class Pilha {
    private int[] elementos;
    private int topo;
    private int tamanhoMax;

    public Pilha(int capacidade) {
        tamanhoMax = capacidade;
        elementos = new int[tamanhoMax];
        topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == tamanhoMax - 1;
    }

    public void empilhar(int valor) {
        if (estaCheia()) {
            System.out.println(" A pilha está cheia! Não é possível adicionar mais elementos.");
        } else {
            topo++;
            elementos[topo] = valor;
        }
    }

    public int desempilhar() {
        if (estaVazia()) {
            System.out.println(" A pilha está vazia!");
            return -1;
        } else {
            int valor = elementos[topo];
            topo--;
            return valor;
        }
    }

    public int topo() {
        if (estaVazia()) {
            System.out.println(" A pilha está vazia!");
            return -1;
        }
        return elementos[topo];
    }

    public void exibirPilha() {
        if (estaVazia()) {
            System.out.println("[vazia]");
        } else {
            for (int i = topo; i >= 0; i--) {
                System.out.println("| " + elementos[i] + " |");
            }
            System.out.println("-----");
        }
    }
}

//classe principal com meus testes
public class Main {
    public static void main(String[] args) {
        // 🔹 Teste 1: Interativo
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos números deseja inserir? ");
        int qtd = sc.nextInt();

        Pilha pilha = new Pilha(qtd);

        for (int i = 0; i < qtd; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            int num = sc.nextInt();
            pilha.empilhar(num);
        }

        System.out.println("\n Pilha atual (do topo para a base):");
        pilha.exibirPilha();

        System.out.println("\n Números na ordem inversa:");
        while (!pilha.estaVazia()) {
            System.out.print(pilha.desempilhar() + " ");
        }

        //teste 2 Automatico
        System.out.println("\n\n===== TESTE AUTOMÁTICO =====");
        Pilha teste = new Pilha(5);

        System.out.println("Empilhando: 10, 20, 30");
        teste.empilhar(10);
        teste.empilhar(20);
        teste.empilhar(30);
        teste.exibirPilha();

        System.out.println("\nTopo atual: " + teste.topo());
        System.out.println("Desempilhando: " + teste.desempilhar());
        System.out.println("Desempilhando: " + teste.desempilhar());
        System.out.println("\nPilha após desempilhar dois elementos:");
        teste.exibirPilha();

        System.out.println("\nEmpilhando novamente: 40, 50, 60");
        teste.empilhar(40);
        teste.empilhar(50);
        teste.empilhar(60); //esse deve mostrar que a pilha está cheia
        teste.exibirPilha();

        sc.close();
    }
}
