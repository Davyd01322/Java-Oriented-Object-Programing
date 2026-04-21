package br.caelum.contas.modelo;

import br.com.caelum.contas.main.Conta;
public class Teste {

	public static void main(String[] args) {
		Conta minhaConta = new Conta();
		minhaConta.nome = "Banco do Brasil";
		
		System.out.println(minhaConta.nome);
	}
}
