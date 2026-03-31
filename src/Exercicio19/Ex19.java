package Exercicio19;

import java.util.Scanner;

public class Ex19 {

	
	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		
		System.out.println("digite sua nota");
		int num1=receba.nextInt();
		
		if (num1 <7)
			System.out.println("reprovado");
		if (num1 >=7)
		System.out.println("aprovado");
		
	if (num1 >=9) 
		System.out.println("excelente");
		}
		
		
	}


