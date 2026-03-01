package controller;

public class Controller{
    public Controller(){
        super();
    }

    /*
    6. Criar uma aplicação em Java que tenha uma função recursiva que, recebendo um número
    inteiro (N), apresente a saída da somatória:
        SS = 1 + (1 / 2!) + (1 / 3!) + (1 / 4!) + ... +  (1 / N!)
    • O Código deve apresentar, em formato de comentário, como foi definida a condição
    de parada;
    • O Código deve apresentar, em formato de comentário, como foi definida a relação de
    chamada dos passos;
    */

    public double calcularSerie(int n){
        if(n == 1){
            return 1;
            // Condição de parada: caso N seja 1
            // começa a voltar as chamadas no 1 + F(1 / N!) + ...
        }

        // Passo recursivo, chamando a função de calcular serie e de fatorial
        return calcularSerie(n-1) + (1.0 / calcularFatorial(n));
    }

    // Ex: N = 3
    /*
        calcularSerie(3-1) + (1.0 / calcularFatorial(3))
        calcularSerie(2-1) + (1.0 / calcularFatorial(2))
        calcularSerie(1-1) + (1.0 / calcularFatorial(1))
        N = 1 | retorna 1

        retorne 1
        1 + (1 / 2) = 1.5
        1.5 + (1 / 6) = 1.6666666
        1.6666666 + 
    */

    public double calcularFatorial(int numero){
        if(numero == 1){
            return 1;
            // Condição de parada: caso N seja 1
            // começa a voltar as chamadas no 1 * (N+1)
        }

        // Passo recursivo chamando N * (N-1);
        return numero * calcularFatorial(numero-1);
    }
}