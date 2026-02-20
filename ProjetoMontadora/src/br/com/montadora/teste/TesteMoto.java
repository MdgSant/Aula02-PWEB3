package br.com.montadora.teste;

import javax.swing.JOptionPane;

import br.com.montadora.model.Moto;

public class TesteMoto {

	public static void main(String[] args) 
	{
	//Instanciar objeto e suas variaveis
		Moto moto1 = new Moto();
		moto1.setFabricante("Suzuki");
		moto1.setModelo("Hayabusa");
		moto1.setAdesivo("Relampago MCqueen");
		
		System.out.println("O Fabricante do carro 1 é: " + moto1.getFabricante() + 
				"\nO modelo da moto 1 é: " + moto1.getModelo() + 
				"\nO adesivo da moto 1 é do: " + moto1.getAdesivo());
		
		//Instanciando objetos com entradas de dados
		Moto moto2 = new Moto();
		moto2.setFabricante(JOptionPane.showInputDialog("Digite o fabricante da moto: "));
		moto2.setModelo(JOptionPane.showInputDialog("Digite o modelo da moto: "));
		moto2.setAdesivo(JOptionPane.showInputDialog("Digite de que é o adesivo da moto: "));
		
		System.out.println("O Fabricante do carro 2 é: " + moto2.getFabricante() + 
				"\nO modelo da moto 2 é: " + moto2.getModelo() + 
				"\nO adesivo da moto 2 é do: " + moto2.getAdesivo());
		

	}

}
