package br.com.montadora.teste;

import javax.swing.JOptionPane;

import br.com.montadora.model.Carro;
import br.com.montadora.model.Moto;

public class TesteCarro {

	public static void main(String[] args) 
	{
		//Instanciar objeto e suas variaveis
		Carro carro1 = new Carro();
		carro1.setFabricante("Fiat");
		carro1.setModelo("Siena");
		carro1.setModeloVolante("Fiat Redondo");
		
		System.out.println("O Fabricante do carro 1 é: " + carro1.getFabricante() + 
				"\nO modleo do carro 1 é: " + carro1.getModelo() + 
				"\nO modelo do volante do carro 1 é: " + carro1.getModeloVolante());
		
		//Instanciando com entrada de dados
		Carro carro2 = new Carro();
		carro2.setFabricante(JOptionPane.showInputDialog("Digite o fabricante do carro: "));
		carro2.setModelo(JOptionPane.showInputDialog("Digite o modelo do carro: "));
		carro2.setModeloVolante(JOptionPane.showInputDialog("Digite o modelo do volante do carro: "));
		
		System.out.println("O Fabricante do carro 2 é: " + carro2.getFabricante() + 
				"\nO modelo da carro 2 é: " + carro2.getModelo() + 
				"\nO adesivo da carro 2 é do: " + carro2.getModeloVolante());

	}

}
