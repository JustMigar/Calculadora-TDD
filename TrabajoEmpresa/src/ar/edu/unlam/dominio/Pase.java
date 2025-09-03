package ar.edu.unlam.dominio;

import java.time.LocalDateTime;
import java.util.Objects;

public class Pase {
	
	
	private Vehiculo vehiculo;
	private LocalDateTime fechayHora;
	
	public Pase(Vehiculo auto, LocalDateTime fechaHora) {
		this.vehiculo = auto;
		this.fechayHora = fechaHora;
	}

	@Override
	public int hashCode() {
		return Objects.hash(fechayHora, vehiculo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pase other = (Pase) obj;
		return Objects.equals(fechayHora, other.fechayHora) && Objects.equals(vehiculo, other.vehiculo);
	}

	public Vehiculo getVehiculo() {
		
		return this.vehiculo;
	}
	
}
