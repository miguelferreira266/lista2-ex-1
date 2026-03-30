    package view;

    import pilha.PilhaInt;

    public class Simulacao {
        public static void main(String[] args) {
            PilhaInt p = new PilhaInt();
            int[] vetor = {100, 200, 1, 50, 39, 44, 25, 16, 99, 45, 33, 18, 102, 92};
            int tamanhoVetor = vetor.length;
            System.out.println("Início da simulação do Ex.1 (Lista 2)");
            for (int i = 0; i < tamanhoVetor; i++) {
                int val = vetor[i];
                if (p.isEmpty()) {
                    p.push(val - 10);
                    System.out.println("i=" + i + ", val=" + val + " -> push(" + (val - 10) + ") [pilha vazia]");
                } else if (val % 5 == 0) {
                    p.push(val / 5);
                    System.out.println("i=" + i + ", val=" + val + " -> push(" + (val / 5) + ") [val % 5 == 0]");
                } else if (val % 3 == 0) {
                    p.push(val * 3);
                    System.out.println("i=" + i + ", val=" + val + " -> push(" + (val * 3) + ") [val % 3 == 0]");
                } else {
                    int v1 = p.pop();
                    System.out.println("i=" + i + ", val=" + val + " -> pop()=" + v1 + ", saída=" + (v1 / 2));
                }
            }
            System.out.println("
Estrutura final da pilha: " + p);
            System.out.println("Tamanho final: " + p.size());
        }
    }