package ar.edu.unlam.testing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import org.junit.Test;
import org.junit.Before;

import ar.edu.unlam.dominio.Pase;
import ar.edu.unlam.dominio.GestorPeaje;
import ar.edu.unlam.dominio.Vehiculo;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;

public class PeajeTesting {

	
	
//	Una empresa de peajes registra cada paso de vehículos,
//	lo que resulta en una colección con múltiples entradas duplicadas 
//	(un vehiculo puede pasar varias veces). Es necesario poder registrar la pasada de un vehiculo (vehiculo y fecha con hora),
//	obtener un listado de todas las pasadas realizadas (todos los vehiculos) 
//	y obtener un listado de vehiculos (solo vehiculos) sin duplicados.
//	Para identificar a cada vehiculo debemos usar la patente.
	
	
	@Test
	public void dadoQueUnGestorDePeajeAlRegistrarUnPaseObtengoUnResultadoExitoso() {
		
		GestorPeaje telepase = new GestorPeaje();
		String patente = "AB123CD";
		String modelo = "R8";
		String marca = "audi";
		Vehiculo auto = new Vehiculo(patente, modelo, marca);
		LocalDateTime fechaHora = LocalDateTime.of(2025,9,3,9,14,0);
		Pase pase = new Pase(auto, fechaHora);
		
		Boolean seAgrego = telepase.agregarPase(pase);
		assertTrue(seAgrego);
		
		
	}
	
	@Test
	public void dadoQueUnGestorDePeajeQuiererRegistrarUnpaseIgualNoMeRegistra() {
		
		GestorPeaje telepase = new GestorPeaje();
		String patente = "AB123CD";
		String modelo = "R8";
		String marca = "audi";
		
		//instancia 1
		Vehiculo auto = new Vehiculo(patente, modelo, marca);
		LocalDateTime fechaHora = LocalDateTime.of(2025,9,3,9,14,0);
		Pase pase = new Pase(auto, fechaHora);
		
		//instancia 2
		Vehiculo auto2 = new Vehiculo(patente, modelo, marca);
		LocalDateTime fechaHora2 = LocalDateTime.of(2025,9,3,9,14,0);
		Pase pase2 = new Pase(auto2, fechaHora2);
		
		Boolean seAgrego = telepase.agregarPase(pase);
		Boolean seAgregoNuevo = telepase.agregarPase(pase2);
		
		assertTrue(seAgrego);
		assertFalse(seAgregoNuevo);
	}
	
	@Test
	public void dadoQueAlObtener2PasesDeUnvehiculoObtengoUnListadoDeTodasLasPasadasRealizadas(){
			GestorPeaje telepase = new GestorPeaje();
			String patente = "AB123CD";
			String modelo = "R8";
			String marca = "audi";
			
			//instancia 1
			Vehiculo auto = new Vehiculo(patente, modelo, marca);
			LocalDateTime fechaHora = LocalDateTime.of(2025,9,3,9,12,0);
			Pase pase = new Pase(auto, fechaHora);
			
			//instancia 2
			String patente2 = "AB456CD";
			String modelo2 = "R8";
			String marca2 = "audi";
			
			Vehiculo auto2 = new Vehiculo(patente2, modelo2, marca2);
			LocalDateTime fechaHora2 = LocalDateTime.of(2025,9,3,9,13,0);
			Pase pase2 = new Pase(auto2, fechaHora2);
			//instancia 2
			LocalDateTime fechaHora3 = LocalDateTime.of(2025,9,3,9,14,0);
			Pase pase3 = new Pase(auto, fechaHora2);
			
			Boolean seAgrego = telepase.agregarPase(pase);
			Boolean seAgregoNuevo = telepase.agregarPase(pase2);
			
			
			HashSet <Vehiculo> vehiculos = telepase.obtenerTodosLosVehiculos();
			Integer valorEsperado = 2;
			Integer valorObtenido = vehiculos.size();
			
			assertEquals(valorEsperado, valorObtenido);
		}
			
		
		
}
	

