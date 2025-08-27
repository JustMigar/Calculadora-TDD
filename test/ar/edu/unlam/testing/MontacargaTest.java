package ar.edu.unlam.testing;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import ar.edu.unlam.dominio.Carga;
import ar.edu.unlam.dominio.MontaCarga;

public class MontacargaTest {

	
	@Test
	public void dadoQueNoExisteUnaCargaAlCrearLaMismaSePuedeObtenerSuPeso() {
		
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Double valorEsperado = 100.0;
		Double valorObtenido = carga.getPeso();
		
		assertEquals(valorEsperado,valorObtenido);
	}
	
	@Test
	public void dadoQueNoExisteUnMontacargaAlCrearLaMismaSePuedeObtenerSuPesoMaximoPermitido() {
		
		Double pesoMaximoPermitido = 1000.0;
		MontaCarga MontaCarga = new MontaCarga(pesoMaximoPermitido);
		Double valorEsperado = 1000.0;
		Double valorObtenido = MontaCarga.getPeso();
		
		assertEquals(valorEsperado,valorObtenido);
	}
	
	@Test
	public void dadoQueExisteUnMontaCargaVerificarQueSePuedaSubirUnaCarga() {
		
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Double pesoMaximoPermitido = 1000.0;
		MontaCarga MontaCarga = new MontaCarga(pesoMaximoPermitido);

		
		MontaCarga.cargar(carga);
		Integer valorEsperado = 1;
		Integer valorObtenido = MontaCarga.obtenerCantidadDeCargas();
		assertEquals(valorEsperado,valorObtenido);
		
	}
	
	@Test
	public void dadoQueExisteUnMontaCargaYCuandoSuboLaCargaAlMismoVerificarElPesoCargado() {
		
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Carga carga2 = new Carga(200.0);
		Double pesoMaximoPermitido = 100.0;
		MontaCarga MontaCarga = new MontaCarga(pesoMaximoPermitido);
		
		MontaCarga.cargar(carga);	
		MontaCarga.cargar(carga2);	
		Double valorEsperado = 300.0;
		Double valorObtenido = MontaCarga.obtenerPesoCargado();
		assertEquals(valorEsperado,valorObtenido);
		
	}
	
	@Test
	public void dadoQueExisteUnMontaCargaConVariasCargasAlVaciarloObtengoComoPesoCargadoIgualACero() {
		
		Double peso = 100.0;
		Carga carga = new Carga(peso);
		Carga carga2 = new Carga(200.0);
		Double pesoMaximoPermitido = 100.0;
		MontaCarga montaCarga = new MontaCarga(pesoMaximoPermitido);
		
		montaCarga.cargar(carga);	
		montaCarga.cargar(carga2);
		
		montaCarga.vaciar();
		
		Double valorEsperado = 0.0;
		Double valorObtenido = montaCarga.obtenerPesoCargado();
		assertEquals(valorEsperado,valorObtenido);
		
		Integer valorEsperado2 = 0;
		Integer valorObtenido2 = montaCarga.obtenerCantidadDeCargas();
		assertEquals(valorEsperado2,valorObtenido2);
		
	}
	
	
	
	
}
