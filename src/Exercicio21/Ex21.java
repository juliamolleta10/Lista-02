package Exercicio21;

import java.util.Scanner;

public class Ex21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);

		System.out.println("digite sua idade");
		int num1 = receba.nextInt();

		if (num1 >= 18 && num1 <=70) {
			System.out.println("pode tirar carteira de motorista");
		}else {
			System.out.println("nao pode tirar carteira de motorista");
		}

	}

}
