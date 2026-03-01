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
        }

        return calcularSerie(n-1) + (1.0 / calcularFatorial(n));
    }

    public double calcularFatorial(int numero){
        if(numero == 1){
            return 1;
        }

        return numero * calcularFatorial(numero-1);
    }
}