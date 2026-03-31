package Exercicio16;

import java.util.Scanner;

public class Ex16 {
	
	public static void main(String[] args) {
		
		Scanner receba = new Scanner(System.in);
		int num; 
		
		System.out.println("digite um numero");
		num= receba.nextInt();
		
		if(num >0) {
			if( num>50) {
				System.out.println("o numero é positivo e maior que 50");
			}else {
				System.out.println("o numero é positivo mas menor que 50");
			    }
			} else { 
				System.out.println("o numero é negativo");
				
				
			}
		}
		
	
		
	}
	
	
	
	
	
	
	
