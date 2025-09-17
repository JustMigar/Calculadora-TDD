package ar.edu.unlam.dominio;

import java.util.ArrayList;
import java.util.List;


public class Banco {
	private List<Cliente> clientes = new ArrayList<>();
	private List<Cuenta> cuentas = new ArrayList<>();
	
	public void agregarCliente(Cliente cliente) {
		
		for (Cliente c : clientes) {
			if(c.getDni().equals(cliente.getDni())) {
				return;
			}
		}
		this.clientes.add(cliente);
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void setClientes(List<Cliente> clientes) {
		
		this.clientes = clientes;
	}

	
	public List<Cuenta> getCuentas() {
		return cuentas;
	}

	public void setCuentas(List<Cuenta> cuentas) {
		this.cuentas = cuentas;
	}

	public Cliente buscarClientePorDni(Integer dni) {
		
		for (Cliente c : clientes) {
			if(c.getDni().equals(dni)) {
			return c;
			}
		}
		return null;
	}
	public Cuenta buscarCuentaPorCbu(Integer cbu) {
		for (Cuenta c : cuentas) {
			if(c.getCbu().equals(cbu)) {
				return c;
			}
		}
		
		return null;
	}
	
	public CajaAhorro agregarCajaAhorro(Integer cbu, Integer dni) {
		CajaAhorro ca;
		
		Cliente cliente1 = buscarClientePorDni(dni);
		Cuenta cuenta1 = buscarCuentaPorCbu(cbu);
			if(cliente1 != null && cuenta1== null) {
				ca = new CajaAhorro(cbu, cliente1);
			cuentas.add(ca);
			return ca;
			}
		return null;
	}
	

	public CuentaCorriente agregarCuentaCorriente(Integer cbu, Integer dni, Double limiteDescubierto) {
		CuentaCorriente cc;
		
		Cliente cliente1 = buscarClientePorDni(dni);
		Cuenta cuenta1 = buscarCuentaPorCbu(cbu);
		if(cliente1 != null && cuenta1== null) {
			cc = new CuentaCorriente(cbu, cliente1, limiteDescubierto);
			cuentas.add(cc);
			return cc;
		}
		return null;
	}

	public Integer obtenerIdCuenta(Integer dni) {
		Integer id;
		for (Cuenta c : cuentas) {
			if(c.getCliente().getDni().equals(dni)) {
				 id = c.getProximoId();
				 return id;
			}
		}
		return null;
	}

	public void transferir(Integer idOrigen, Integer dni2) {
		for (Cuenta c : cuentas) {
			if(c.getProximoId().equals(idOrigen));
		}
		
	}


}
