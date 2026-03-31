package Exercicio23;

import java.util.Scanner;

public class Ex23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);

		System.out.println("digite sua idade");
		int num = receba.nextInt();

		if (num >= 60 || num < 10) {
			System.out.println("pode usar o atendimento prioritario");

		} else {
			System.out.println("nao pode usar");

		}
	}

}
