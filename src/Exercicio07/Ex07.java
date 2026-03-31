package Exercicio07;

import java.util.Scanner;

public class Ex07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba= new Scanner(System.in);
		int idade;
		
		System.out.println("digite sua idade");
		idade=receba.nextInt();
		
		if(idade>18) {
			System.out.println("maior de idade");
		}else {
			System.out.println("menor de idade");
		}
		
		
		
		
		
		
	}

}
