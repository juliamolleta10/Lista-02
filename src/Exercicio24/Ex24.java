package Exercicio24;

import java.util.Scanner;

public class Ex24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		int num;
		System.out.println("digite um numero e veja se ele é especial");
		num=receba.nextInt();
		
		if(num==20 || num==10) {
			System.out.println("o numero é especial");
			
		}else {
			System.out.println("o numero nao é especial");
		}
		
	}

}
