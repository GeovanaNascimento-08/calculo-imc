package com.teste.view;

import com.teste.controller.Imc;
import java.util.Scanner;

public class PrintCLI {

    Imc imc;
    Scanner lerScanner = new Scanner(System.in);

    double altura, peso;

    public PrintCLI(Imc imc) {
        this.imc = imc;
    }

    public static void printMessage(String message) {
        System.out.println(message);
    }

    public double printIMC(double peso, double altura) {
        double valueImc = imc.calcularIMC(peso, altura);
        System.out.println("Seu IMC é: " + valueImc);
        return valueImc;
    }

    public void printClassification(double valueImc) {
        String classificacao = this.imc.classificarIMC(valueImc);
        System.out.println("Classificação: " + classificacao);
    }

    public void exec(){
        printMessage("Digite seu peso em kg:");
        this.peso = lerScanner.nextDouble(); // aqui o programa lê o peso, lerScanner.nextDouble()
        printMessage("Digite sua altura em metros:");
        this.altura = lerScanner.nextDouble();
        double valueImc = printIMC(this.peso, this.altura);
        printClassification(valueImc);
        System.out.println("Encerrando sistema...");
        lerScanner.close(); // fechando o objeto Scanner para liberar recursos

    }
}
