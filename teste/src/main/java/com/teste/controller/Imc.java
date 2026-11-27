package com.teste.controller;

public class Imc {
    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    } 

    public static String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Você está abaixo do peso.";
        } else if (imc >= 18.5 && imc < 24.9) {
            return "Você está com o peso normal.";
        } else if (imc >= 25 && imc < 29.9) {
            return "Você está com sobrepeso.";
        } else if (imc >= 30 && imc < 34.9) {
            return "Você está com obesidade grau I.";
        } else if (imc >= 35 && imc < 39.9) {
            return "Você está com obesidade grau II.";
        } else {
            return "Você está com obesidade grau III.";
        }
    }
}