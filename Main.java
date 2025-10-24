    // Classe que representa um nó da lista duplamente encadeada
class No {
    String nome;
    No anterior;
    No proximo;

    public No(String nome) {
        this.nome = nome;
        this.anterior = null;
        this.proximo = null;
    }
}

// Classe da Lista Duplamente Encadeada
class ListaDuplamenteEncadeada {
    No inicio;
    No fim;
    int tamanho;

    public ListaDuplamenteEncadeada() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    // Adiciona no fim
    public void adicionar(String nome) {
        No novo = new No(nome);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    // Adiciona no início
    public void adicionarInicio(String nome) {
        No novo = new No(nome);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
        tamanho++;
    }

    // Adiciona em uma posição específica
    public void adicionarPosicao(int posicao, String nome) {
        if (posicao < 0 || posicao > tamanho) {
            System.out.println("Posição inválida!");
            return;
        }
        if (posicao == 0) {
            adicionarInicio(nome);
        } else if (posicao == tamanho) {
            adicionar(nome);
        } else {
            No novo = new No(nome);
            No atual = inicio;
            for (int i = 0; i < posicao - 1; i++) {
                atual = atual.proximo;
            }
            novo.proximo = atual.proximo;
            novo.anterior = atual;
            atual.proximo.anterior = novo;
            atual.proximo = novo;
            tamanho++;
        }
    }

    // Remove do início
    public void removerInicio() {
        if (inicio == null) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        tamanho--;
    }

    // Remove do fim
    public void removerFim() {
        if (fim == null) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
        tamanho--;
    }

    // Remove pela posição
    public void removerPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            System.out.println("Posição inválida!");
            return;
        }
        if (posicao == 0) {
            removerInicio();
        } else if (posicao == tamanho - 1) {
            removerFim();
        } else {
            No atual = inicio;
            for (int i = 0; i < posicao; i++) {
                atual = atual.proximo;
            }
            atual.anterior.proximo = atual.proximo;
            atual.proximo.anterior = atual.anterior;
            tamanho--;
        }
    }

    // Verifica se contém um nome
    public boolean contem(String nome) {
        No atual = inicio;
        while (atual != null) {
            if (atual.nome.equalsIgnoreCase(nome)) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    // Esvaziar lista
    public void esvaziar() {
        inicio = fim = null;
        tamanho = 0;
    }

    // Imprimir lista
    public void imprimir() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        No atual = inicio;
        System.out.print("[ ");
        while (atual != null) {
            System.out.print(atual.nome);
            if (atual.proximo != null) System.out.print(" <-> ");
            atual = atual.proximo;
        }
        System.out.println(" ]");
    }

    public int tamanho() {
        return tamanho;
    }
}

// Classe principal
public class Main {
    public static void main(String[] args) {

        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();

        // 1) Homer e Marge
        lista.adicionar("Homer");
        lista.adicionar("Marge");
        System.out.print("\n1) Homer e Marge adicionados: ");
        lista.imprimir();
        System.out.println();

        // 2) Esvazia
        lista.esvaziar();
        System.out.print("2) Lista esvaziada: ");
        lista.imprimir();
        System.out.println();

        // 3) Homer, Bart (0), Moll (1)
        lista.adicionar("Homer");
        lista.adicionarPosicao(0, "Bart");
        lista.adicionarPosicao(1, "Moll");
        System.out.print("3) Homer, Bart e Moll: ");
        lista.imprimir();
        System.out.println();

        // 4) Esvazia
        lista.esvaziar();
        System.out.print("4) Lista esvaziada: ");
        lista.imprimir();
        System.out.println();

        // 5) Homer e Bart, Lisa no início
        lista.adicionar("Homer");
        lista.adicionar("Bart");
        lista.adicionarInicio("Lisa");
        System.out.print("5) Homer, Bart e Lisa: ");
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 6) Esvazia
        lista.esvaziar();
        System.out.print("6) Lista esvaziada: ");
        lista.imprimir();
        System.out.println();

        // 7) Homer e Maggie, Bart(0), Marge(1)
        lista.adicionar("Homer");
        lista.adicionar("Maggie");
        lista.adicionarPosicao(0, "Bart");
        lista.adicionarPosicao(1, "Marge");
        System.out.print("7) Lista com Bart, Marge, Homer, Maggie:");
        lista.imprimir();
        System.out.println("\nLisa está na lista? " + lista.contem("Lisa"));
        System.out.println();

        // 8) Esvazia
        lista.esvaziar();
        System.out.print("8) Lista esvaziada: ");
        lista.imprimir();
        System.out.println();

        // 9) Homer e Bart
        lista.adicionar("Homer");
        lista.adicionar("Bart");
        System.out.print("9) Homer e Bart: ");
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 10) Verifica nomes
        System.out.println("10) Verificações:");
        System.out.println("Marge? " + lista.contem("Marge"));
        System.out.println("Homer? " + lista.contem("Homer"));
        System.out.println("Bart? " + lista.contem("Bart"));
        System.out.println("Maggie? " + lista.contem("Maggie"));
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 11) Esvazia
        lista.esvaziar();
        System.out.print("11) Lista esvaziada: ");
        lista.imprimir();
        System.out.println();

        // 12) Homer e Bart no começo, depois Marge, Maggie(1), Ned(início), Burns(final)
        lista.adicionarInicio("Bart");
        lista.adicionarInicio("Homer");
        lista.adicionar("Marge");
        lista.adicionarPosicao(1, "Maggie");
        lista.adicionarInicio("Ned Flanders");
        lista.adicionar("Sr. Burns");
        System.out.print("12) Lista final: ");
        lista.imprimir();
        System.out.println();

        // 13) Remove do fim
        lista.removerFim();
        System.out.print("13) Após remover do fim: ");
        lista.imprimir();
        System.out.println();


        // 14) Remove posição 1
        lista.removerPosicao(1);
        System.out.print("14) Após remover posição 1: ");
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 15) Verificações
        System.out.println("15) Verificações:");
        System.out.println("Marge? " + lista.contem("Marge"));
        System.out.println("Homer? " + lista.contem("Homer"));
        System.out.println("Bart? " + lista.contem("Bart"));
        System.out.println("Maggie? " + lista.contem("Maggie"));
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 16) Remove do começo
        lista.removerInicio();
        System.out.print("16) Após remover do começo: ");
        lista.imprimir();
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 17) Verificações novamente
        System.out.println("17) Verificações: ");
        System.out.println("Marge? " + lista.contem("Marge"));
        System.out.println("Homer? " + lista.contem("Homer"));
        System.out.println("Bart? " + lista.contem("Bart"));
        System.out.println("Maggie? " + lista.contem("Maggie"));
        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println();

        // 18) Esvazia
        lista.esvaziar();
        System.out.print("18) Lista esvaziada: ");
        lista.imprimir();
        System.out.println();
}
}

