package br.com.primeiroprojetocadastropessoa.teste;

import javax.swing.JOptionPane;

import br.com.primeiroprojetocadastropessoa.model.Professor;

public class TesteProfessor {

	public static void main(String[] args) 
	{
		//Método inicial instanciando o objeto
				Professor professor = new Professor();
				professor.setNome("Serjo Takian");
				professor.setIdade(45);
				professor.setSalario(5300.00);
				
				System.out.println("O nome do professor é: " + professor.getNome() + 
						"\nA idade do professor é: " + professor.getIdade() + 
						"\nO salario do professor é: " + professor.getSalario());
				
				//Método com entrada de dados instânciando o objeto e retornando o que foi digitado
				Professor professora = new Professor();
				professora.setNome(JOptionPane.showInputDialog("Digite seu nome: "));
				professora.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade: ")));
				professora.setSalario(Double.parseDouble(JOptionPane.showInputDialog("Digite seu salario: ")));
				
				System.out.println("O nome da professora é: " + professora.getNome() + 
						"\nA idade da professora é: " + professora.getIdade() + 
						"\nO RM da professora é: " + professora.getSalario());
		
		
	}

}
