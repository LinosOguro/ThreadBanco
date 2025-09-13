package view;

import java.util.concurrent.Semaphore;

import controller.CaixaEletronico;

public class Principal {

	public static void main(String[] args) {
		int permissao = 1;
		
		Semaphore sSaque = new Semaphore(permissao);
		Semaphore sDeposito = new Semaphore(permissao);
		
		double saldoInicial = 1000.0;
		
		System.out.println("Saldo disponível: " + saldoInicial + "\n");
		
		for (int codConta = 1; codConta < 21; codConta++) {
			boolean saque = Math.random() < 0.5;
			double valor = (int)((Math.random() * 451) + 50);
			Thread tECaixa = new CaixaEletronico(codConta, saldoInicial, valor, saque, sSaque, sDeposito);
			tECaixa.start();
		}
	}

}
