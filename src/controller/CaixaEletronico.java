/*	Um banco deve controlar Saques e Depósitos.
	O sistema pode permitir um Saque e um Depósito Simultâneos, mas nunca 2 Saques ou 2
	Depósitos Simultâneos. 
	
	Para calcular a transação (Saque ou Depósito), o método deve receber
	o código da conta, 
	o saldo da conta 
	e o valor a ser transacionado. 
	
	Deve-se montar 	um sistema que considera 20 transações simultâneas enviadas ao sistema 
	(aleatoriamente, essas transações podem ser qualquer uma das opções) e tratar todas as 
	transações. Como são transações aleatórias, podem ser 20 saques e 0 depósitos ou 19 saques
 	e 1 depósito ou 18 saques e 2 depósitos ou .... ou 1 saque e 19 depósitos ou 0 saque e
 	20 depósitos.  
*/

package controller;

import java.util.concurrent.Semaphore;

public class CaixaEletronico extends Thread {
	
	private int codConta;
	private Semaphore sDeposito;
	private Semaphore sSaque;
	private boolean saque;
	private double saldo;
	private double valor;
	private int tempo = (int)((Math.random() * 1000) + 500);
	
	public CaixaEletronico(int codConta, double saldo, double valor, boolean saque, Semaphore sSaque, Semaphore sDeposito) {
		this.codConta = codConta;
		this.saldo = saldo;
		this.valor = valor;
		this.saque = saque;
		this.sSaque = sSaque;
		this.sDeposito = sDeposito;
	}

	@Override
	public void run() {
		try {
			if (saque) {
				sSaque.acquire();
				Saque();
			} else {
				sDeposito.acquire();
				Deposito();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (saque) {
				sSaque.release();
			} else {
				sDeposito.release();
			}
		}
	}

	private void Saque() {
		System.out.println("Conta " + codConta + " solicitou saque de R$" + valor);
		try {
			sleep(tempo);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		if (saldo >= valor) {
			saldo -= valor;
			System.out.println("Conta " + codConta + " realizou saque de R$ " + valor + "\nSaldo restante: " + saldo);
		} else {
			System.out.println("Conta " + codConta + " tentou sacar R$ " + valor + "\nSaldo insuficiente: R$ " + saldo);
		}
	}

	private void Deposito() {
		System.out.println("Conta " + codConta + " solicitou depósito de R$ " + valor);
		try {
			sleep(tempo);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		saldo += valor;
		System.out.println("Conta " + codConta + " realizou depósito de R$ " + valor + "\nSaldo total: R$ " + saldo);
	}
}
