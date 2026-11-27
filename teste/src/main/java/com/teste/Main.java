package com.teste;

import com.teste.controller.Imc;
import com.teste.view.PrintCLI; // importando a classe Scanner para ler a entrada do usuário

public class Main { 

    public static void main(String args[]) {
        Imc imc = new Imc();
        PrintCLI print = new PrintCLI(imc);
        print.exec(); // chamando o método exec() da classe PrintCLI para iniciar a execução do programa
    }
}
