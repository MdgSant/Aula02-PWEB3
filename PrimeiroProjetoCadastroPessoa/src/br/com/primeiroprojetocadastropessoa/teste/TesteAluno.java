package br.com.primeiroprojetocadastropessoa.teste;

import javax.swing.JOptionPane;

import br.com.primeiroprojetocadastropessoa.model.Aluno;

public class TesteAluno {

	public static void main(String[] args) 
	{
		//Método inicial instanciando o objeto
		Aluno aluno = new Aluno();
		aluno.setNome("Marildovintedois Pereira");
		aluno.setIdade(25);
		aluno.setRM(232425);
		
		System.out.println("O nome do aluno é: " + aluno.getNome() + "\nA idade do aluno é: " + aluno.getIdade() + "\nO RM do aluno é: " + aluno.getRM());
		
		//Método com entrada de dados instânciando o objeto e retornando o que foi digitado
		Aluno alunoe = new Aluno();
		alunoe.setNome(JOptionPane.showInputDialog("Digite seu nome: "));
		alunoe.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade: ")));
		alunoe.setRM(Integer.parseInt(JOptionPane.showInputDialog("Digite seu RM: ")));
		
		System.out.println("O nome do aluno é: " + alunoe.getNome() + "\nA idade do aluno é: " + alunoe.getIdade() + "\nO RM do aluno é: " + alunoe.getRM());
		
	}

}
