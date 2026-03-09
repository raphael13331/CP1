package br.com.fiapride.model;

public class model { 
	
    public String individuo; 
    public String placa; 
    public int gasolina; 

    public void adicionarsaldo(int valor) {
    	if (valor <= 0) {
    		System.out.println("erro: o valor de recarga deve ser maior que zero.");
    		return;
    	}
    	this.gasolina += valor;
        gasolina = gasolina + valor;
    	System.out.println("recarga realizada. Novo saldo: + this.gasolina ");
    }

    public void gastar(double valor) {
        gasolina = (int)(gasolina - valor);
    }
}