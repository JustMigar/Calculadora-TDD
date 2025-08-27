package ar.edu.unlam.testing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

import ar.edu.unlam.dominio.Calculadora;

import org.junit.Before;

public class CalculadoraTest {
	private Calculadora calculadoraUno;
	@Before
	public void inicializacion() {
		this.calculadoraUno = new Calculadora();
	}
	
	@Test
	public void dadoQueExisteUnaCalculadoraQueCuandoConsultoMeDevuelveLaSumaDeDosNumeros() {
		//preparacion: 
		int numeroUno = 2;
		int numeroDos = 3;
		
		//ejecucion:
		int numeroDeLaCalculadoraObtenido = calculadoraUno.sumar(numeroUno, numeroDos);
		//verificacion:
		
		int numeroDeCalculadoraEsperado = 5;
		
		assertEquals(numeroDeLaCalculadoraObtenido,numeroDeCalculadoraEsperado);
	}
	
	@Test
	public void dadoQueExisteUnaCalculadoraQueCuandoConsultoMeDevuelveLaRestaDeDosNumeros() {
		//preparacion: 
		int numeroUno = 2;
		int numeroDos = 3;
		
		//ejecucion:
		int numeroDeLaCalculadoraObtenido = calculadoraUno.restar(numeroUno, numeroDos);
		//verificacion:
		
		int numeroDeCalculadoraEsperado = -1;
		
		assertEquals(numeroDeLaCalculadoraObtenido,numeroDeCalculadoraEsperado);
	}
	@Test
	public void dadoQueExisteUnaCalculadoraQueCuandoConsultoMeDevuelveLaMultiplicacionDeDosNumeros() {
		//preparacion: 
		int numeroUno = 2;
		int numeroDos = 3;
		
		//ejecucion:
		int numeroDeLaCalculadoraObtenido = calculadoraUno.multiplicar(numeroUno, numeroDos);
		//verificacion:
		
		int numeroDeCalculadoraEsperado = 6;
		
		assertEquals(numeroDeLaCalculadoraObtenido,numeroDeCalculadoraEsperado);
	}
	@Test
	public void dadoQueExisteUnaCalculadoraQueCuandoConsultoMeDevuelveLaDivisionDeDosNumeros() {
		//preparacion: 
		int numeroUno = 30;
		int numeroDos = 3;
		
		//ejecucion:
		int numeroDeLaCalculadoraObtenido = calculadoraUno.dividir(numeroUno, numeroDos);
		//verificacion:
		
		int numeroDeCalculadoraEsperado = 10;
		
		assertEquals(numeroDeLaCalculadoraObtenido,numeroDeCalculadoraEsperado);
		
	}
	
}
