package ebac;

import java.util.Scanner;
public class Main {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        double nota1;
	        double nota2;
	        double nota3;
	        double nota4;
	        double media;

	        System.out.println("Digite a primeira nota:");
	        nota1 = sc.nextDouble();

	        System.out.println("Digite a segunda nota:");
	        nota2 = sc.nextDouble();

	        System.out.println("Digite a terceira nota:");
	        nota3 = sc.nextDouble();

	        System.out.println("Digite a quarta nota:");
	        nota4 = sc.nextDouble();

	        media = (nota1 + nota2 + nota3 + nota4) / 4;

	        System.out.println("Média: " + media);

	        sc.close();

	    }

	}
