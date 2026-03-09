package br.com.fiapride.main;

import br.com.fiapride.model.*;

public class main { 
    public static void main(String[] args) {
        
        model v1 = new model();
        v1.individuo = "Carlos";
        v1.placa = "ABC-1234";
        v1.gasolina = -10;
        v1.adicionarsaldo(50);
        v1.gastar(100); 
        System.out.println("Dono: " + v1.individuo + " | Placa: " + v1.placa + " | Gasolina: " + v1.gasolina);
    }
}
