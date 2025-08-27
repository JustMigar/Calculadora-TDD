package ar.edu.unlam.dominio;

public class Calculadora {
	
	public Calculadora() {
		
	}
	
	//methods
	
	public int sumar(int numeroUno, int numeroDos) {
		return numeroUno+numeroDos;
	}
	
	public int restar(int numeroUno, int numeroDos) {
		return numeroUno-numeroDos;
	}
	
	public int multiplicar(int numeroUno, int numeroDos) {
		return numeroUno*numeroDos;
	}
	
	public int dividir(int numeroUno, int numeroDos) {
		if(numeroDos == 0) {
			return 0;
		}
		return numeroUno/numeroDos;
	}
	
}
