package br.com.setimoprojeto.teste;

import javax.swing.JOptionPane;

public class Teste {

	public static void main(String[] args) {
		//System.out.println("Oi");
				String nome = JOptionPane.showInputDialog("Digite seu nome: ");
				System.out.println("O nome digitado foi " + nome);		
				
				int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade: "));
				System.out.println("A idade digitada foi " + idade);
				System.out.println("Nome: " + nome + "\nQue tem: " + idade + " anos");
				
				//Aula dedicada a lembrar o básico de Java e o que foi visto na Aula 1
				
	}

}
