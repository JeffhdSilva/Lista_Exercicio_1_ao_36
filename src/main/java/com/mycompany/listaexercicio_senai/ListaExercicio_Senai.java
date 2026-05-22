package com.mycompany.listaexercicio_senai;

import java.util.Scanner;
import javax.swing.JOptionPane;
import java.util.Arrays;

/**
 *
 * @author Jefferson
 */

/* Exercicio - 1
public class ListaExercicio_Senai {

    public static void main(String[] args) {
        //V eh a tensão em Volts (V).
        int V = 220;
        
        //Chuveiro = Potencia em Watts(W) dividido pelos Volts.
        int Chuveiro1 = 8500 / V;
        int Chuveiro2 = 5000 / V;
        int Chuveiro3 = 7500 / V;
        
        //Saida para saber o valor em amperes dos disjuntores para proteger o chuveiro.
        System.out.println("Para um chuveiro de 8500 watts, disjuntor de " +Chuveiro1 +" amperes.");
        System.out.println("Para um chuveiro de 5000 watts, disjuntor de " +Chuveiro2 +" amperes.");
        System.out.println("Para um chuveiro de 7500 watts, disjuntor de " +Chuveiro3 +" amperes.");
    }
}
 */

 /*Exercicio - 2
public class ListaExercicio_Senai {

    public static void main(String[] args) {
        final int CONSTANTE1 = 13;
        final int CONSTANTE2 = 22;
        final int CONSTANTE3 = 75;
        final int CONSTANTE4 = 1974;
        
        int Resultado1 = CONSTANTE4 * CONSTANTE1;
        System.out.println("Resultado de " +CONSTANTE4 +" x " +CONSTANTE1 +" = " +Resultado1);
        int Resultado2 = CONSTANTE3 / CONSTANTE2;
        System.out.println("Resultado de " +CONSTANTE3 +" / " +CONSTANTE2 +" = " +Resultado2);
        int Resultado3 = CONSTANTE3 % CONSTANTE2;
        System.out.println("Resultado de " +CONSTANTE3 +" % " +CONSTANTE2 +" = " +Resultado3);
        int Resultado4 = CONSTANTE1 + CONSTANTE3;
        System.out.println("Resultado de " +CONSTANTE1 +" + " +CONSTANTE3 +" = " +Resultado4);
        int Resultado5 = CONSTANTE3 - CONSTANTE2;
        System.out.println("Resultado de " +CONSTANTE3 +" - " +CONSTANTE2 +" = " +Resultado5);
    }
}*/
//Exercicio - 3
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        //Valor dos tamanhos
        final int COMPRIMENTO = 7;
        final int LARGURA = 5;
        
        //Formula das operações 
        int AreaRetangulo = COMPRIMENTO * LARGURA;
        int PerimetroRetangulo = (COMPRIMENTO + LARGURA) * 2;
        
        //Resultado das operações
        System.out.println("Calculo de area " +AreaRetangulo);
        System.out.println("Perimetro do retangulo" +PerimetroRetangulo);
        
    }
}
 */
//Exercicio - 4
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args){
        
        int dia = 25;
        int mes = 04;
        int ano = 2002;
        String nome = "Jefferson";
        
        System.out.println("Nome: "+nome+", Nascimento:"+dia+"/"+mes+"/"+ano+".");
        
    }
}
 */
//Exercicio - 5
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        //Valores das notas
        double nota1 = 5;
        double nota2 = 7;
        double nota3 = 8;
        double nota4 = 6;
        
        //Calculo da media
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        
        //Saida no terminal
        System.out.println("Notas: "+nota1+","+nota2+","+nota3+","+nota4);
        System.out.println("Media: "+media);
    }
}
 */
//Exercicio - 6
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        String codigo = "J33f3r50n";
        String nome = "Caderno";
        double ValorCusto = 50;
        double ValorVenda = ValorCusto * 1.15;
        
        System.out.println("Codigo: "+codigo);
        System.out.println("Nome: "+nome);
        System.out.println("Valor de Custo: "+ValorCusto);
        System.out.printf("Valor de Venda: %.2f",ValorVenda);
        
    }
}
 */
//Exercicio - 7
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.println("Digite o seu nome: ");
        String nome = entradaDados.nextLine();
        System.out.println("Digite qual ano voce nasceu: ");
        int idade = entradaDados.nextInt();
        
        int idadeAproximada = 2026 - idade;
        
        System.out.println("Nome: "+nome);
        System.out.println("Idade aproximada: "+idadeAproximada);
     
    }
}
 */
//Exercicio - 8
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.print("Digite a tensao em volts: ");
        //(V) é a tensão.
        double V = entradaDados.nextDouble();
        System.out.print("Digite a corrente em amperes: ");
        //(I) é a corrente em amperes.
        double I = entradaDados.nextDouble();
        //(P) é a potencia em watts;
        double P = V * I;
        
        //Resultado do calculo da potencia (P).
        System.out.print("Potencia consumida: "+P+"W");
        
    }
}
 */
//Exercicio - 9
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.print("Digite a potencia: ");
        //(P) é a potencia.
        double P = entradaDados.nextDouble();
        System.out.print("Digite a tensao em volts: ");
        //(V) é a potencia em watts.
        double V = entradaDados.nextDouble();
        //(I) é a corrente em amperes.
        double I = P / V;
        
        //Resultado do calculo da potencia (P).
        System.out.printf("Corrente em amperes: %.0f",I);
        
    }
}
 */
//Exercicio - 10
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Sequencia para digitar os valores
        System.out.print("Digite o 1º numero: ");
        double numero1 = entradaDados.nextDouble();
        System.out.print("Digite o 2º numero: ");
        double numero2 = entradaDados.nextDouble();
        System.out.print("Digite o 3º numero: ");
        double numero3 = entradaDados.nextDouble();
        System.out.print("Digite o 4º numero: ");
        double numero4 = entradaDados.nextDouble();
        System.out.print("Digite o 5º numero: ");
        double numero5 = entradaDados.nextDouble();
        
        // Soma e media dos valores.
        double media = (numero1 + numero2 + numero3 + numero4 + numero5) / 5;
        
        // Saida da media.
        System.out.print("Média dos 5 valores: "+media);
        
    }
}
 */
//Exercicio - 11
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Entrada do valor em Real para a conversao.
        System.out.print("Digite o valor em real (BRL): ");
        double real = entradaDados.nextDouble();
        
        // Conversao de Real para Dolar e Euro - 06/04/2026.
        double dolar = real / 5.16;
        double euro = real / 5.95;
        
        // Saida da conversao.
        System.out.printf("Conversao para Dolar (USD): %.2f",dolar);
        System.out.printf("\nConversao para Euro (EUR): %.2f",euro);
    }    
}
 */
//Exercicio - 12
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Entrada do valor em Real para a conversao.
        System.out.print("Digite o valor em real (BRL): ");
        double real = entradaDados.nextDouble();
        
        // Conversao de Real para Dolar e Euro - 06/04/2026.
        double dolar = real / 5.16;
        double euro = real / 5.95;
        
        // Saida da conversao.
        System.out.printf("Conversao para Dolar (USD): %.2f",dolar);
        System.out.printf("\nConversao para Euro (EUR): %.2f",euro);
    }    
}
 */
//Exercicio - 13
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Coleta do valor em Celcius
        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = entradaDados.nextDouble();
        
        // F = Fahrenheit - formula para calcular o valor
        double f = (celsius * 1.8) + 32;
        
        // Saida da operacao
        System.out.printf("Valor convertido para Fahrenheit: %.2f",f);
    }    
}
 */
//Exercicio - 14
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Coleta do valor dos numeros.
        System.out.print("Digite o primeiro numero: ");
        double numero1 = entradaDados.nextDouble();
        System.out.print("Digite o segundo numero: ");
        double numero2 = entradaDados.nextDouble();
        
        // Operacoes com o primeiro e o segundo numero.
        double soma = numero1 + numero2;
        double subtracao = numero1 - numero2;
        double mult = numero1 * numero2;
        double divisao = numero1 / numero2;
        
        // Saida das operacoes.
        System.out.println("\nA soma do "+numero1+" + "+numero2+" = "+soma);
        System.out.println("A subtracao do "+numero1+" - "+numero2+" = "+subtracao);
        System.out.println("A multiplicacao do "+numero1+" x "+numero2+" = "+mult);
        System.out.printf("A divisao do "+numero1+" / "+numero2+" = %.2f",divisao);
        
    }    
}
 */
//Exercicio - 15
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Valor do saldo da conta.
        double saldo = 0;
        
        // Coleta de dados.
        System.out.print("Digite o nome da sua conta: ");
        String nome = entradaDados.nextLine();
        System.out.print("Digite o numero da sua conta: ");
        int numero = entradaDados.nextInt();
        
        // Apresentacao com saldo.
        System.out.println("\n\t\tBem Vindo! \nConta: "+nome+" | Numero da conta: "+numero);
        System.out.println("Saldo: R$ "+saldo);
        
        // Coleta do valor que deseja depositar.
        System.out.println("Digite o valor que deseja depositar: ");
        double deposito = entradaDados.nextDouble();
        saldo += deposito;
        
        // Saldo pos deposito.
        System.out.println("Saldo: R$ "+saldo);
        
        // Coleta do valor que deseja sacar.
        System.out.println("Digite o valor que deseja sacar: ");
        double saque = entradaDados.nextDouble();
        saldo -= saque;
        
        // Saldo pos saque
        System.out.println("Saldo: R$ "+saldo);
        
    }    
}
 */
//Exercicio - 16
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Coleta do valor da compra.
        System.out.println("Digite o valor da compra: ");
        double valor = entradaDados.nextDouble();
        
        // Se a compra for maior que 150, aplicar desconto
        if (valor > 150){
            double desconto = valor * 0.15;
            valor -= desconto;
            System.out.printf("Valor da compra: %.2f",valor);
            System.out.println("\nSua compra teve 15% de desconto.");
        }
        // Se não, sem desconto.
        else{
            System.out.printf("Valor da compra: %.2f",valor);
            System.out.println("\nSem desconto.");
        }
    }    
}
 */
//Exercicio - 17
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Coleta do valor numero.
        System.out.print("Digite um valor numerico: ");
        double numero = entradaDados.nextDouble();
        
        // Verifica se o numero for positivo.
        if (numero > 0){
            System.out.println("O numero "+numero+" eh positivo.");
        }
        // Verifica se o numero for negativo
        else if (numero < 0){
            System.out.println("O numero "+numero+" eh negativo.");
        }
        // O numero eh ZERO
        else{
            System.out.println("O numero eh ZERO.");
        }
    }    
}
 */
//Exercicio - 18
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Coleta da quantidade de macas.
        System.out.print("Digite a quantidade de macas que deseja comprar: ");
        double macas = entradaDados.nextDouble();
        
        // Se a quantidade de macas forem maior ou igual a 12, aplicar desconto.
        if (macas >= 12){
            macas *= 0.25;
            System.out.println("\nO valor da sua compra deu: R$ "+macas);
        }
        // Se não, vai ser o preco normal.
        else{
            macas *= 0.30;
            System.out.println("\nO valor da sua compra deu: R$ "+macas);
        }
    }    
}
 */
//Exercicio - 19
/*public class ListaExercicio_Senai {
    
    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        // Coleta da idade.
        System.out.print("Digite a sua idade: ");
        int idade = entradaDados.nextInt();
        
        // Se a idade for entre 18 a 70 anos, Obrigatorio.
        if (idade >= 18 && idade <= 70){
            System.out.println("O seu voto eh Obrigatorio.");
        }
        // Se a idade for 16 ou 17 ou acima de 70, Facultativo
        else if (idade >= 16 || idade > 70){
            System.out.println("O seu voto eh Facultativo.");
        }
        // Se a idade for menor que 16, calculcar quantos anos faltam.
        else{
            int RestIdade = 16 - idade;
            System.out.println("Faltam "+RestIdade+" anos para voce poder votar.");
        }
    }    
}
 */
//Exercicio - 20
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.print("Digite a primeira nota: ");
        double nota1 = entradaDados.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double nota2 = entradaDados.nextDouble();
        System.out.print("Digite a terceira nota: ");
        double nota3 = entradaDados.nextDouble();
        System.out.print("Digite a quarta nota: ");
        double nota4 = entradaDados.nextDouble();
        
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        
        if (media >= 7){
            System.out.println("Aluno aprovado.");
        }
        else{
            System.out.println("Aluno reprovado.");
        }
    }
}
 */
//Exercicio - 21
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.println("Digite o seu nome: ");
        String nome = entradaDados.nextLine();
        System.out.println("Digite a sua idade: ");
        int idade = entradaDados.nextInt();
        
        if (idade <= 10){
            System.out.println("Nome: "+nome+" Categoria: Infantil");
        }
        else if (idade <= 18){
            System.out.println("Nome: "+nome+" Categoria: Juvenil");
        }
        else if (idade > 18 && idade <= 40){
            System.out.println("Nome: "+nome+" Categoria: Profissional");
        }
        else{
            System.out.println("Nome: "+nome+" Categoria: Master");
        }
        
    }
}

 */
//Exercicio - 22
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        String percentual ="";
        double aumento = 0;
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.println("Digite o seu nome");
        String nome = entradaDados.nextLine();
        System.out.println("Digite a sua funcao: ");
        String funcao = entradaDados.nextLine();
        System.out.println("Digite o seu salario");
        double salario = entradaDados.nextDouble();
        
        
        if (salario <= 1280){
            aumento = salario * 1.2;
            percentual = "20%";
        }
        else if (salario >= 1280.01 && salario <= 1700){
            aumento = salario * 1.15;
            percentual = "15%";
        }
        else if (salario >= 1700.01 && salario <= 2500){
            aumento = salario * 1.1;
            percentual = "10%";
        }
        else{
            aumento = salario * 1.05;
            percentual = "5%";
        }
        
        System.out.println("Nome: "+nome+" Funcao: "+funcao);
        System.out.println("Percentual: "+percentual);
        System.out.println("Salario antes do reajuste: "+salario);
        System.out.printf("Salario pos reajuste: %.2f",aumento);
               
    }
}
 */
//Exercicio - 23
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);
        
        System.out.print("Digite o seu peso: ");
        double peso = entradaDados.nextDouble();
        System.out.print("Digite eh a sua altura: ");
        double altura = entradaDados.nextDouble();
        
        double imc = peso / (altura * altura);
        
        System.out.printf("\nO seu IMC eh: %.2f",imc);
        
        if (imc < 18.5){
            System.out.println("\nVoce esta abaixo do peso ideal");
        }
        else if (imc > 18.5 && imc <= 24.9){
            System.out.println("\nParabens, voce esta em seu peso normal");
        }
        else if (imc >= 25 && imc <= 29.9){
            System.out.println("\nVoce esta acima de seu peso(sobrepeso)");
        }
        else if (imc >= 30 && imc <= 34.9){
            System.out.println("\nObesidade grau I");
        }
        else if (imc >= 35 && imc <= 39.9){
            System.out.println("Obesidade grau II");
        }
        else{
            System.out.println("Obesidade grau III");
        }
               
    }
}

 */
//Exercicio - 24
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        Scanner ed = new Scanner(System.in);
        
        System.out.printf("\tBem vindo a Clinica Veterinaria!\n");
        
        System.out.println("\n1 - Clinica Geral: R$ 100,00");
        System.out.println("2 - Dermatologia: R$ 150,00");
        System.out.println("3 - Odontologia: R$ 120,00");
        System.out.println("4 - Banho e Tosa: R$ 120,00");
        
        System.out.print("Escolha um das opcoes: ");
        int numero = ed.nextInt();
        
        switch (numero){
            case 1 -> {
                System.out.println("Clinica Geral");
                System.out.println("Voce tem convenio?");
                System.out.println("Digite (1) - SIM ou (2) - NAO");
                int convenio = ed.nextInt();
                    if (convenio == 1){
                        System.out.println("Voce tem 20% de desconto");
                        System.out.println("Valor da consulta: R$ 80,00");
                    }
                    else{
                        System.out.println("Valor da consulta R$ 100,00");
                        System.out.println("Voce nao tem desconto");
                    }
            }
            case 2 -> {
                System.out.println("Dermatologia");
                System.out.println("Voce tem convenio?");
                System.out.println("Digite (1) - SIM ou (2) - NAO");
                int convenio = ed.nextInt();
                    if (convenio == 1){
                        System.out.println("Voce tem 20% de desconto");
                        System.out.println("Valor da consulta: R$ 120,00");
                    }
                    else{
                        System.out.println("Valor da consulta R$ 150,00");
                        System.out.println("Voce nao tem desconto");
                    }
            }
            case 3 -> {
                System.out.println("Odontologia");
                System.out.println("Voce tem convenio?");
                System.out.println("Digite (1) - SIM ou (2) - NAO");
                int convenio = ed.nextInt();
                    if (convenio == 1){
                        System.out.println("Voce tem 20% de desconto");
                        System.out.println("Valor da consulta: R$ 96,00");
                    }
                    else{
                        System.out.println("Valor da consulta R$ 120,00");
                        System.out.println("Voce nao tem desconto");
                    }
            }
            case 4 -> {
                System.out.println("Banho e Tosa");
                System.out.println("Voce tem convenio?");
                System.out.println("Digite (1) - SIM ou (2) - NAO");
                int convenio = ed.nextInt();
                    if (convenio == 1){
                        System.out.println("Voce tem 20% de desconto");
                        System.out.println("Valor do Banho e Tosa: R$ 96,00");
                    }
                    else{
                        System.out.println("Valor da consulta R$ 120,00");
                        System.out.println("Voce nao tem desconto");
                    }
            }
    }
    }
}
 */
//Exercicio - 25
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        Scanner entradaDados = new Scanner(System.in);

        String cidade = "";
        
        System.out.println("Digite um nome de cidade");
        cidade = entradaDados.nextLine();
        
        switch (cidade){
            case "Jundiai", "Santos", "Maua", "Diadema" ->{
            System.out.println("E uma cidade de Sao Paulo");
        }
            case "Monte Verde", "Camanducaia", "Pouso Alegre" ->{
            System.out.println("E uma cidade de Minas Gerais");
        }
            default -> {
            System.out.println("E uma cidade nao listada no programa");
        }
    }  
    }
}
 */
//Exercicio - 26
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        int i = 1;
        
        while(i != 0){
            i = Integer.parseInt(JOptionPane.showInputDialog(null,"Digite um numero"));
            if (i < 0){
                JOptionPane.showMessageDialog(null,"Numero digitado eh: Negativo");
            }
            else if (i > 0){
                JOptionPane.showMessageDialog(null,"Numero digitado eh: Positivo");
            }
            else{
                JOptionPane.showMessageDialog(null,"Você digitou o numero 0, Programa encerrado");
            }
        }
 }
}
 */
//Exercicio - 27
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {
        
        Scanner ed = new Scanner(System.in);
        
        int multi = 1;
        int resultado;
        int resp ;
        int numero ;
        
        System.out.println("Bem vindo a Calculadora!");        
        System.out.printf("Deseja comecar? SIM (1) | NAO (2): ");
        resp = ed.nextInt();
        
        if (resp != 1){
            System.out.print("Calculadora encerrando!");
            }
        
        while(resp == 1){
        System.out.print("Digite um numero INTEIRO que deseja multiplicar de 1 ate 10: ");
        multi = ed.nextInt();        
        
            for(numero = 1; numero <= 10; numero++) {
                resultado = numero * multi;
                System.out.println(multi+" X "+numero+" = "+resultado);
            }
            
        System.out.print("deseja continuar? SIM (1) | NAO (2): ");
        resp = ed.nextInt();
        
            if (resp != 1){
                System.out.print("Calculadora encerrando!");
                break;
            }
        }
}
}
 */
// Exercicio - 28
/*public class TesteScanner {

    public static void main(String[] args) {
        
        // Exercicio 10
        
        double soma,notas=0;
        double media;
        int numero;
        
        for (numero = 1; numero <= 5; numero++){
            soma = Double.parseDouble(JOptionPane.showInputDialog(null,"Digite o "+numero+"º numero: "));
            notas += soma;
            }
               
        media = notas / 5;
        
        JOptionPane.showMessageDialog(null,"A media da soma das 5 notas foram: "+media);
    }
}
 */
// Exercicio - 29
/*public class TesteScanner {

    public static void main(String[] args) {

        DecimalFormat df = new DecimalFormat("00.0");

        double peso = 0;
        double altura = 0;
        double imc = 0;
        int opcao;

        do {
            try {
                peso = Double.parseDouble(JOptionPane.showInputDialog(null, "Digite o seu peso: "));
                altura = Double.parseDouble(JOptionPane.showInputDialog(null, "Digite eh a sua altura: "));

                imc = peso / (altura * altura);

                JOptionPane.showMessageDialog(null, "Seu IMC eh: " + df.format(imc));

                System.out.printf("\nO seu IMC eh: %.2f\n", imc);

                if (imc < 18.5) {
                    JOptionPane.showMessageDialog(null, "Voce esta abaixo do peso ideal");
                } else if (imc > 18.5 && imc <= 24.9) {
                    JOptionPane.showMessageDialog(null, "Parabens, voce esta em seu peso normal");
                } else if (imc >= 25 && imc <= 29.9) {
                    JOptionPane.showMessageDialog(null, "Voce esta acima de seu peso(sobrepeso)");
                } else if (imc >= 30 && imc <= 34.9) {
                    JOptionPane.showMessageDialog(null, "Obesidade grau I");
                } else if (imc >= 35 && imc <= 39.9) {
                    JOptionPane.showMessageDialog(null, "Obesidade grau II");
                } else {
                    JOptionPane.showMessageDialog(null, "Obesidade grau III");
                }

            } catch (java.util.InputMismatchException e) {
                JOptionPane.showMessageDialog(null, "Erro: Texto usado.\n");
            } catch (java.lang.NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro: Texto usado.\n");
            }

            opcao = Integer.parseInt(JOptionPane.showInputDialog(null, "Gostaria de continuar? SIM(1) | NAO(2) "));

            if (opcao != 1) {
                JOptionPane.showMessageDialog(null, "Programa encerrando!");
                break;
            }

        } while (opcao == 1);
    }
}
 */
//Exercicio - 30
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {

        Scanner ed = new Scanner(System.in);

        int opcao;
        int opcaoCase = 1;
        double sacar;
        double saldo = 0;
        double depositar;
        double emprestimo;
        double juros;
        int debito = 0;

        System.out.println("BEM VINDO AO BANCO MASTER!!");
        do {
            try {
                System.out.print("""
        =============================                 
        Opcoes
        1 - SAQUE
        2 - DEPOSITO
        3 - SALDO
        4 - EMPRESTIMO
        5 - SAIR
        =============================                 
        Digite uma das opcoes
                         """);
                opcao = ed.nextInt();
                
                // SAIR
                if (opcao == 5) {
                    System.out.print("Banco encerrado!");
                    break;
                }

                switch (opcao) {

                    // SAQUE
                    case 1 -> {
                        System.out.print("Voce esta na opcao de SAQUE");
                        do {
                            try {
                                System.out.print("\nDigite o valor que deseja sacar: ");
                                sacar = ed.nextDouble();
                                while (sacar > saldo || sacar < 0) {
                                    System.out.print("\nSaldo insuficiente ou Saque negativo.\nDigite um outro valor: ");
                                    sacar = ed.nextDouble();
                                }
                                saldo -= sacar;
                                System.out.println("\nSaldo atual: R$" + saldo);
                                break;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\nErro: Voce digitou um texto");
                                System.out.print("Tente novamente! \n");
                                ed.nextLine();
                            }
                        } while (opcao == 1);
                        {
                            System.out.println("\nEscolha uma das opcoes.\n=============================");
                            System.out.println("(1)Voltar ao menu.\n(2)Encerrar");
                            opcaoCase = ed.nextInt();
                            if (opcaoCase != 1) {
                                System.out.println("Banco encerrando!");
                                break;
                            }
                        }
                    }

                    // DEPOSITO
                    case 2 -> {
                        System.out.print("Voce esta na opcao de DEPOSITO");
                        do {
                            try {
                                System.out.print("\nDigite o valor que deseja depositar: ");
                                depositar = ed.nextDouble();
                                while (depositar < 0) {
                                    System.out.print("\nValor irregular.\nDigite um outro valor: ");
                                    depositar = ed.nextDouble();
                                }
                                saldo += depositar;
                                System.out.println("\nSaldo atual: R$" + saldo);
                                break;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\nErro: Voce digitou um texto");
                                System.out.print("Tente novamente! \n");
                                ed.nextLine();
                            }
                        } while (opcao == 2);
                        {
                            System.out.println("\nEscolha uma das opcoes.\n=============================");
                            System.out.println("(1)Voltar ao menu.\n(2)Encerrar");
                            opcaoCase = ed.nextInt();
                            if (opcaoCase != 1) {
                                System.out.println("Banco encerrando!");
                                break;
                            }
                        }
                    }

                    // SALDO
                    case 3 -> {
                        System.out.println("Voce esta na opcao de SALDO");
                        System.out.println("\nSaldo atual: R$" + saldo);
                        System.out.println("\nEscolha uma das opcoes.\n=============================");
                        System.out.println("(1)Voltar ao menu.\n(2)Encerrar");
                        opcaoCase = ed.nextInt();
                        if (opcaoCase != 1) {
                            System.out.println("Banco encerrando!");
                            break;
                        }
                    }

                    // EMPRESTIMO
                    case 4 -> {
                        if(debito >= 1){
                            System.out.println("\nVoce ja possui debitos em aberto.\nEscolha uma outra opcao.\n");
                            break;
                        }
                        System.out.println("Voce esta na opcao de EMPRESTIMO");
                        System.out.print("Digite o valor que deseja simular o emprestimo: ");
                        emprestimo = ed.nextDouble();
                        debito += 1;
                        do {
                            while (emprestimo > (saldo * saldo) || emprestimo < 0) {
                                System.out.println("Emprestimo acima do permitido ou Emprestimo Negativo.");
                                System.out.print("Digite um valor permitido: ");
                                emprestimo = ed.nextDouble();
                            }
                            juros = emprestimo * 0.1;
                            saldo = saldo + emprestimo + juros;
                            System.out.println("\nValor dos juros: R$" + juros);
                            System.out.println("\nSaldo atual: R$" + saldo);
                            break;
                        } while (opcao == 4);
                        System.out.println("\nEscolha uma das opcoes.\n=============================");
                        System.out.println("(1)Voltar ao menu.\n(2)Encerrar");
                        opcaoCase = ed.nextInt();
                        if (opcaoCase != 1) {
                            System.out.println("Banco encerrando!");
                            break;
                        }
                    }
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("\nErro: Voce digitou um texto");
                System.out.println("Tente novamente!\n");
                ed.nextLine();
            }
        } while (opcaoCase == 1);

    }
}
 */
// Exercicio 31
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {

        Scanner ed = new Scanner(System.in);

        int opcao, opcaoCase, i;
        double numero = 0;
        double resultado = 0;

        System.out.println("BEM VINDO AO CALCULATOR!");

        do {
            try {

                System.out.println("""
                                   
                                   MENU
                                   ===============
                                   1 - SOMA
                                   2 - SUBTRACAO
                                   3 - MULTIPLICACAO
                                   4 - DIVISAO
                                   5 - POTENCIA
                                   6 - RAIZ QUADRADA
                                   7 - SAR
                                   ===============
                                   
                                   Escolha uma das opcoes acima: 
                                   """);

                opcao = ed.nextInt();

                switch (opcao) {

                    case 1 -> {
                        // SOMA
                        System.out.println("Voce escolheu a opcao SOMA\n");
                        do {
                            try {
                                for (i = 1; i <= 2; i++) {
                                    System.out.print("Digite o " + i + "* numero: ");
                                    numero = ed.nextDouble();
                                    resultado += numero;
                                }
                                System.out.println("\nResultado: " + resultado);
                                resultado = 0;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\nErro: Voce digitou um texto");
                                System.out.println("Tente novamente!\n");
                                ed.nextLine();
                            }
                            System.out.println("\nEscolha uma das opcoes.\n=============================");
                            System.out.println("(1)Realizar outra soma.\n(2)Voltar ao menu.");
                            opcaoCase = ed.nextInt();
                            if (opcaoCase == 2) {
                                break;
                            }
                        } while (opcaoCase == 1);
                    }
                    case 2 -> {
                        // SUBTRACAO
                        System.out.println("Voce escolheu a opcao SUBTRACAO\n");
                        do {
                            try {
                                for (i = 1; i <= 2; i++) {
                                    System.out.print("Digite o " + i + "* numero: ");
                                    numero = ed.nextDouble();
                                }
                                resultado -= numero;
                                System.out.println("\nResultado: " + resultado);
                                resultado = 0;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\nErro: Voce digitou um texto");
                                System.out.println("Tente novamente!\n");
                                ed.nextLine();
                            }
                            System.out.println("\nEscolha uma das opcoes.\n=============================");
                            System.out.println("(1)Realizar outra soma.\n(2)Voltar ao menu.");
                            opcaoCase = ed.nextInt();
                            if (opcaoCase == 2) {
                                break;
                            }
                        } while (opcaoCase == 1);
                    }
                    case 3 -> {
                        // MULTIPLICACAO
                        System.out.println("Voce escolheu a opcao MULTIPLICACAO\n");
                        do {
                            try {
                                for (i = 1; i <= 2; i++) {
                                    System.out.print("Digite o " + i + "* numero: ");
                                    numero = ed.nextDouble();
                                    resultado *= numero;
                                }
                                System.out.println("\nResultado: " + resultado);
                                resultado = 0;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\nErro: Voce digitou um texto");
                                System.out.println("Tente novamente!\n");
                                ed.nextLine();
                            }
                            System.out.println("\nEscolha uma das opcoes.\n=============================");
                            System.out.println("(1)Realizar outra soma.\n(2)Voltar ao menu.");
                            opcaoCase = ed.nextInt();
                            if (opcaoCase == 2) {
                                break;
                            }
                        } while (opcaoCase == 1);
                    }
                    case 4 -> {
                        // DIVISAO
                        System.out.println("Voce escolheu a opcao DIVISAO\n");
                        do {
                            try {
                                for (i = 1; i <= 2; i++) {
                                    System.out.print("Digite o " + i + "* numero: ");
                                    numero = ed.nextDouble();
                                    resultado /= numero;
                                }
                                System.out.println("\nResultado: " + resultado);
                                resultado = 0;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\nErro: Voce digitou um texto");
                                System.out.println("Tente novamente!\n");
                                ed.nextLine();
                            }
                            System.out.println("\nEscolha uma das opcoes.\n=============================");
                            System.out.println("(1)Realizar outra soma.\n(2)Voltar ao menu.");
                            opcaoCase = ed.nextInt();
                            if (opcaoCase == 2) {
                                break;
                            }
                        } while (opcaoCase == 1);
                    }

                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("\nErro: Voce digitou um texto");
                System.out.println("Tente novamente!\n");
                ed.nextLine();
            }
        } while (true);

    }
}
 */
//Exercicio 32
/*public class TesteScanner {

    public static void main(String[] args) {

        System.out.println("BEM VINDO A TELECENA!");

        Scanner ed = new Scanner(System.in);

        int i;
        int numero;
        int opcao = 1;

        do {
            String sorteio = "Numeros sorteados:";
            for (i = 1; i <= 6; i++) {
                numero = (int) (Math.random() * 100) + 1;
                sorteio += " " + numero;
            }

            System.out.println(sorteio);

            System.out.println("\nEscolha uma das opcoes.\n=============================");
            System.out.println("(1)Realizar outro sorteio.\n(2)Encerrar.");
            opcao = ed.nextInt();
            if (opcao != 1) {
                break;
            }
            ed.nextLine();
        } while (opcao == 1);
    }
}
 */
// Exercicio - 33
/*public class TesteScanner {

    public static void main(String[] args) {

        // ed = ENTRADA DE DADOS
        Scanner ed = new Scanner(System.in);

        double numero1, numero2, soma, h, opcao;
        double resultado1, resultado2;

        System.out.println("CALCULO DA HIPOTENUSA!");

        do {
            try {
                System.out.print("Digite o valor de (A): ");
                numero1 = ed.nextDouble();
                System.out.print("Digite o valor de (B): ");
                numero2 = ed.nextDouble();

                resultado1 = Math.pow(numero1, 2);
                resultado2 = Math.pow(numero2, 2);

                soma = resultado1 + resultado2;

                h = Math.sqrt(soma);

                System.out.println("\nA hipostenusa eh: " + h);

            } catch (java.util.InputMismatchException e) {
                System.out.println("\nErro: Voce digitou um texto");
                System.out.println("Tente novamente!\n");
                ed.nextLine();
            }
            System.out.println("\nEscolha uma das opcoes.\n=============================");
            System.out.println("\n(1)Realizar outra conta.\n(2)Encerrar.");
            opcao = ed.nextInt();
            if (opcao == 2) {
                System.out.print("Encerrando.");
                break;
            }
        } while (opcao == 1);
    }
}
 */
// Exercicio 34
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {

        // Varivale da Temperatura
        double[] temp = new double[7];
        double soma = 0;
        double maior = 0;
        int diasMaior = 0;
        double media = 0;
        int opcao = 1;

        // ed = Entrada de Dados
        Scanner ed = new Scanner(System.in);

        System.out.println("BEM VINDO AO CLIMA+");

        do {
            try {
                for (int i = 0; i < 7; i++) {
                    System.out.print("Digite a temperatura do dia " + (i + 1) + ": ");
                    temp[i] = ed.nextDouble();
                    soma += temp[i];

                    if (temp[i] > maior) {
                        maior = temp[i];
                    }

                }
                media = soma / 7;

                for (double n : temp) {
                    if (n > media) {
                        diasMaior++;
                    }
                }
                System.out.println("---Resultados---");
                System.out.printf("Media semanal: %.2f C", media);
                System.out.println("\nDias acima da media: " + diasMaior);
                System.out.println("Maior temperatura: " + maior + "C");

            } catch (java.util.InputMismatchException e) {
                System.out.println("\nErro: Voce digitou um texto");
                System.out.println("Tente novamente!\n");
                ed.nextLine();
            }
            System.out.println("\nEscolha uma das opcoes.\n=============================");
            System.out.println("\n(1)Realizar outra operacao.\n(2)Encerrar.");
            opcao = ed.nextInt();
            if (opcao != 1) {
                System.out.print("Encerrando.");
                break;
            }
        } while (opcao == 1);
    }
}
 */
// Exercicio - 35
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {

        int lista[] = new int[10];
        int invertido[] = new int[lista.length];
        int i;
        int opcao = 1;

        // sc = Entrada de Dados.
        Scanner sc = new Scanner(System.in);

        System.out.println("Numeros inteiros aleatorios\n");

        do {
            try {
                // Laço para coleta de numeros.
                for (i = 0; i < lista.length; i++) {
                    System.out.print("Digite o  numero " + (i + 1) + ": ");
                    lista[i] = sc.nextInt();
                }

                // Laço para inverter os numeros
                for (i = 0; i < lista.length; i++) {
                    invertido[i] = lista[lista.length - 1 - i];
                }

                // Laço para colocar os numeros na ordem que eles foram digitados
                System.out.print("\nVetor original: ");
                for (int n : lista) {
                    System.out.print(n + " ");
                }

                // Laço para colocar os numeros na ordem invertida
                System.out.print("\nVetor inverso: ");
                for (int valor : invertido) {
                    System.out.print(valor + " ");
                }

                // Coleta de numero para buscar no vetor
                System.out.print("\n\nDigite um numero para buscar: ");
                int pos = sc.nextInt();

                // Vai buscar no vetor o numero digitado com a "Pesquisa binaria"
                int p = Arrays.binarySearch(lista, pos);

                // Condicional para saber se o numero esta no vetor ou nao.
                if (p > 0) {
                    System.out.println("\nO valor " + pos + " esta na vetor " + p + ".");
                } else {
                    System.out.println("\nO valor " + pos + " nao esta na vetor.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("\nErro: Voce digitou um texto");
                System.out.println("Tente novamente!\n");
                sc.nextLine();
            }
            System.out.println("\nEscolha uma das opcoes.\n=============================");
            System.out.println("\n(1)Realizar outra operacao.\n(2)Encerrar.");
            opcao = sc.nextInt();
            if (opcao != 1) {
                System.out.print("Encerrando.");
                break;
            }
        } while (opcao == 1);
    }
}
 */
// Exercicio - 36
/*public class ListaExercicio_Senai {

    public static void main(String[] args) {

        double notaAluno[] = new double[4];
        double nota = 0;
        int opcao = 1;

        Scanner sc = new Scanner(System.in);

        do {
            
            System.out.println("NOTAS DO ALUNO\n");
            
            System.out.print("Digite o nome do aluno: ");
            String nome = sc.nextLine();
            
            try {

                for (int i = 0; i < notaAluno.length; i++) {
                    System.out.print("Digite a " + (i + 1) + " nota:");
                    notaAluno[i] = sc.nextDouble();
                    while (notaAluno[i] < 0 || notaAluno[i] > 10) {
                        System.out.println("Valor invalido. Tente novamente.");
                        System.out.print("Digite a " + (i + 1) + " nota:");
                        notaAluno[i] = sc.nextDouble();
                    }
                }

                for (double n : notaAluno) {
                    nota += n;
                }

                nota /= 4;

                System.out.println("\nNome: " + nome);
                System.out.printf("Media: %.2f \n", nota);
                
            } catch (java.util.InputMismatchException e) {
                System.out.println("\nErro: Voce digitou um texto");
                System.out.println("Tente novamente!\n");
                sc.nextLine();
            }
            System.out.println("\nEscolha uma das opcoes.\n=============================");
            System.out.println("\n(1)Realizar outra operacao.\n(2)Encerrar.");
            opcao = sc.nextInt();
            sc.nextLine();
            if (opcao != 1) {
                System.out.print("Encerrando.");
                break;
            }
        } while (opcao == 1);
    }
}
*/