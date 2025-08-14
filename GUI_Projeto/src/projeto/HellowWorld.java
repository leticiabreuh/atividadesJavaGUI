package projeto;

import java.util.Scanner;

import Classes.Pessoa;

public class HellowWorld {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		Pessoa p1 = new Pessoa("Letícia", 20);
		// TODO Auto-generated method stub
		System.out.println("Olá Mundo!");
	
		System.out.println("Nome: "+p1.getNome());
		System.out.println("Idade: "+p1.getIdade());
		
	}

}
 