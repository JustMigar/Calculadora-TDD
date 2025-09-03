package ar.edu.unlam.dominio;
import ar.edu.unlam.dominio.Pase;
import ar.edu.unlam.dominio.Vehiculo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

import ar.edu.unlam.dominio.GestorPeaje;

public class GestorPeaje {

	HashSet<Pase> peaje; 
	
	private HashSet <Tarifa> tarifas;

	public GestorPeaje() {
		this.peaje = new HashSet<>();
		this.tarifas = new HashSet<>();
	}

	public Boolean agregarPase(Pase pase) {
		return peaje.add(pase);
		
		}

	public HashSet<Vehiculo> obtenerTodosLosVehiculos() {
		
		HashSet <Vehiculo> vehiculos = new HashSet<>();
		for (Pase pase : peaje) {
			//if(!vehiculos.contains(pase.getVehiculo())) {
			vehiculos.add(pase.getVehiculo());
			}
		
		return vehiculos;
	}
	public Double obtenerMontoAABonarDeUnVehiculoParaUnMesDado(String patente, int anio, int meses) {
		
		return null;
	}
	
	public Tarifa ObtenerTarifaVigente() {
		for (Tarifa tarifa : this.tarifas) {
			if(tarifa.getHasta() == null) {
				return tarifa;
			}
		}
		return null;
	}
}
