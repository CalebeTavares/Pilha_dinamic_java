import java.util.Scanner;

class No {
    char dado;
    No proximo;

    public No(char dado) {
        this.dado = dado;
        this.proximo = null;
    }
}

class Pilha {
    private No topo;

    public Pilha() {
        topo = null;
    }

    public void empilhar(char c) {
        No novo = new No(c);
        novo.proximo = topo;
        topo = novo;
    }

    public char desempilhar() {
        if (vazia()) {
            return '\0';
        }
        char valor = topo.dado;
        topo = topo.proximo;
        return valor;
    }

    public boolean vazia() {
        return topo == null;
    }
}

public class VerificaExpressao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma expressão: ");
        String expressao = sc.nextLine();

        if (verificaExpressao(expressao))
            System.out.println("Expressão CORRETA!");
        else
            System.out.println("Expressão INCORRETA!");

        sc.close();
    }

    public static boolean verificaExpressao(String exp) {
        Pilha pilha = new Pilha();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pilha.empilhar(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pilha.vazia()) {
                    return false;
                }

                char topo = pilha.desempilhar();

                if (!combina(topo, c)) {
                    return false;
                }
            }
        }

        return pilha.vazia();
    }

    private static boolean combina(char abre, char fecha) {
        return (abre == '(' && fecha == ')') ||
               (abre == '[' && fecha == ']') ||
               (abre == '{' && fecha == '}');
    }
}