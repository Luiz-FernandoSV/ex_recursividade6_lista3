package view;

import javax.swing.*;
import controller.*;

public class Main{
    public static void main(String args[]){
        Controller controller = new Controller();
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Insira um valor: "));
        double resultado = controller.calcularSerie(numero);
        System.out.println("Resultado: "+resultado);
    }
}