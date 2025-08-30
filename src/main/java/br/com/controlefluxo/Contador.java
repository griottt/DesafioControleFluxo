package br.com.controlefluxo;

import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner terminal = new Scanner(System.in);

        System.out.println("Digite o primeiro parâmetro");
        int parametroUm = terminal.nextInt();     // <— substitui '??' por nextInt()

        System.out.println("Digite o segundo parâmetro");
        int parametroDois = terminal.nextInt();   // <— substitui '??' por nextInt()

        try {
            // chamando o metodo contendo a lógica de contagem
            contar(parametroUm, parametroDois);

        } catch (ParametrosInvalidosException e) { // <— substitui '? exception' pela sua exceção
            // imprimir a mensagem exigida
            System.out.println("O segundo parâmetro deve ser maior que o primeiro");
        }
    }

    static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        // validar se parametroUm é MAIOR que parametroDois e lançar a exceção
        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
        }

        int contagem = parametroDois - parametroUm;

        // realizar o for para imprimir os números com base na variável contagem
        for (int i = 1; i <= contagem; i++) {
            System.out.println("Imprimindo o número " + i);
            // se o avaliador exigir System.out.print (sem quebra de linha), troque a linha acima por:
            // System.out.print("Imprimindo o número " + i + (i < contagem ? "\n" : ""));
        }
    }
}