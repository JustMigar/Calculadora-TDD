package ar.edu.unlam.dominio;

import java.util.Objects;

public class Vehiculo {
	
	private String patente;
	private String modelo;
	private String marca;
	
	
	public Vehiculo(String patente2, String modelo2, String marca2) {
		this.patente = patente2;
		this.modelo = modelo2;
		this.marca = marca2;
	}


	@Override
	public int hashCode() {
		return Objects.hash(patente);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Vehiculo other = (Vehiculo) obj;
		return Objects.equals(patente, other.patente);
	}



	
	
}
