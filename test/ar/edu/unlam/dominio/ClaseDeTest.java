package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class ClaseDeTest {

	private  Banco banco;
	
	/*
	 * cajas ahorro            saldo id cbu propietario
	 * cuentaCorriente         saldo id cbu propietario limiteDescibierto
	 *
	 *
	 * CA depo consultar saldo  - extraer (NO PUEDO EXTRAR MAS QUE LO QUE TIENE EL SALDO)
	 * CC depo consultar saldo  - extraer ( puedo tener un saldo negativo igual al LD)
	 */

	@Before
	public void instanciaBanco() {
		banco = new Banco();
	}
	@Test
	public void dadoQueExisteUnaCajaAhorroPuedoConsultarSualdoInicial() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		
	
		Double valorEsperado=0.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	
	@Test
	public void dadoQueExisteUnaCajaAhorroYRealizoUndepositode1000AlConsultarSualdoObtngounValorDe1000() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		Double monto=1000.0;
		ca.depositar(monto);
	
		Double valorEsperado=1000.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}

	@Test
	public void dadoQueExisteUnaCajaAhorroConSaldo1000AlExtraer400ObtngounSaaldode600() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		Double monto=1000.0;
		ca.depositar(monto);
	
		monto=400.0;
		ca.extraer(monto);
		Double valorEsperado=600.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	
	@Test
	public void dadoQueExisteUnaCajaAhorroConSaldo1000AlExtraer1400ONoMePermiteExtraer() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		Double monto=1000.0;
		ca.depositar(monto);
	
		monto=1400.0;
		assertFalse(ca.extraer(monto));
		Double valorEsperado=1000.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	@Test
	public void dadoQueExisteUnaCuentaCorrienteConSaldo1000YUnDescubiertoDe500AlExtraer1400ObtengounSaldodeMenos400() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		Double limiteDescubierto=500.0;
		CuentaCorriente ca = new CuentaCorriente (cbu,cliente,limiteDescubierto);
		Double monto=1000.0;
		ca.depositar(monto);
	
		monto=1400.0;
		assertTrue(ca.extraer(monto));
		Double valorEsperado=-400.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	
	/*
	 *  
	 *  Banco CrearClientes 
 
		No Ue haber 2 clientes con el mismo DNI
		
 		Craer Cuentas Corrientes 
 
		crear CajasDeAhorro
 
		No se puede crear UnaCuenta Si El ClienteNo fue dado de alta previamente
 
		Para crear Una cuenta se debe pasar por parametro el dni del clente
 
		hacer Transferica entre cuentas (id_Origen, cbuDestino)
 		
 		
 		Si algunas no existen las cuentas no se realiza la transferencias


		no se puede realizar una transferencia si de la cuenta origen no hay sufiente dinero
	 */
	
	
	
	@Test
	public void dadoQueExisteUnClienteDebeSerRegistradoConExitoEnElBanco() {
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		banco.agregarCliente(cliente);
		
		Integer valorEsperado = 1;
		Integer valorObtenido = banco.getClientes().size();
		
		assertEquals(valorEsperado, valorObtenido);
	}
	
	@Test
	public void dadoQueExistenClientesQueDebenSerRegistradosConExitoEnElBancoYNoPuedenRepetirSuDni() {
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		Cliente cliente2 = new Cliente(dni,apellido);
	
		
		banco.agregarCliente(cliente);
		banco.agregarCliente(cliente2);
		
		
		Integer valorEsperado = 1;
		Integer valorObtenido = banco.getClientes().size();
		
		assertEquals(valorEsperado, valorObtenido);
	}
	
	
	@Test
	public void dadoQueUnBancoRequiereCrearUnaCajaDeAhorroDeManeraExitosa() {
		
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		banco.agregarCliente(cliente); // se agrega el cliente
		
		Integer cbu = 112233;
		CajaAhorro ca = banco.agregarCajaAhorro(cbu, dni);
		
		assertNotNull(ca); 
		assertTrue(banco.getCuentas().contains(ca));
		
	}
	
	@Test
	public void dadoQueUnBancoRequiereCrearUnaCuentaCorrienteDeManeraExitosa() {
		
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		banco.agregarCliente(cliente); // se agrega el cliente
		
		Integer cbu = 112233;
		Double limiteDescubierto = 500.0;
		CuentaCorriente cc = banco.agregarCuentaCorriente(cbu, dni, limiteDescubierto);
		
		assertNotNull(cc); 
		assertTrue(banco.getCuentas().contains(cc));
		
	}
	@Test
	public void dadoQueUnBancoNoDebeCrearCuentasSiUnClienteNoEsDadoDeAlta() {
		
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		//el cliente no ha sido agregado
		
		Integer cbu = 112233;
		Double limiteDescubierto = 500.0;
		CuentaCorriente cc = banco.agregarCuentaCorriente(cbu, dni, limiteDescubierto);
		CajaAhorro ca = banco.agregarCajaAhorro(cbu, dni);
		
		assertFalse(banco.getCuentas().contains(cc));
		assertFalse(banco.getCuentas().contains(ca));
		
	}
	
	@Test
	public void dadoQueUnBancoNoDebeCrearCuentasConUnMismoCbu() {
		
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		banco.agregarCliente(cliente);
		
		Integer cbu = 112233;
		Double limiteDescubierto = 500.0;
		CuentaCorriente cc = banco.agregarCuentaCorriente(cbu, dni, limiteDescubierto);
		CajaAhorro ca = banco.agregarCajaAhorro(cbu, dni);
		
		assertTrue(banco.getCuentas().contains(cc)); // se verifica si se registra la primera cuenta
		assertFalse(banco.getCuentas().contains(ca)); // verifica si se registra la segunda cuenta;
		
		assertEquals(1,banco.getCuentas().size()); // verifica que se haya creado solo 1 cuenta
		
	}
	
		@Test
		public void dadoQueUnClienteNecesitaRealizarUnaTransferenciaEntreCuentasMedianteElIdOrigenAlCbuDestino() {
		//cliente origen.
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		banco.agregarCliente(cliente);
		//cliente destino.
		Integer dni2 = 6789;
		String apellido2 = "Parra";
		Cliente cliente2 = new Cliente(dni2,apellido2);
		banco.agregarCliente(cliente2);
		
		//cuenta 1
		Integer cbu = 112233;
		Double limiteDescubierto = 500.0;
		CuentaCorriente cc = banco.agregarCuentaCorriente(cbu, dni, limiteDescubierto);
		
		//cuenta 2
		Integer cbu2 = 445566;
		CajaAhorro ca = banco.agregarCajaAhorro(cbu2, dni2);
		Integer idOrigen = banco.obtenerIdCuenta(dni);
		banco.transferir(idOrigen, dni2);
		
		
	}
		@Test
		public void dadoQueUnClienteNecesitaRealizarUnaTransferenciaEntreCuentasMedianteElIdOrigenAlCbuDestinoDebenExistirLas2Cuentas() {
		//cliente origen.
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		banco.agregarCliente(cliente);
		//cliente destino.
		Integer dni2 = 6789;
		String apellido2 = "Parra";
		Cliente cliente2 = new Cliente(dni2,apellido2);
		banco.agregarCliente(cliente2);
		
		//cuenta 1
		Integer cbu = 112233;
		Double limiteDescubierto = 500.0;
		CuentaCorriente cc = banco.agregarCuentaCorriente(cbu, dni, limiteDescubierto);
		
		//cuenta 2
		Integer cbu2 = 445566;
		CajaAhorro ca = banco.agregarCajaAhorro(cbu2, dni2);
		
		assertTrue(banco.getCuentas().contains(cc)); // se verifica si se registra la primera cuenta
		assertTrue(banco.getCuentas().contains(ca)); // verifica si se registra la segunda cuenta;
	
		Integer valorEsperado = 2;
		Integer valorObtenido = banco.getCuentas().size();
		assertEquals(valorEsperado, valorObtenido); // verifica que se hayan creado las 2  cuentas
		
	}
		
		@Test
		public void dadoQueUnClienteNecesitaRealizarUnaTransferenciaEntreCuentasMedianteElIdOrigenAlCbuDestinoDebeTenerSaldoParaPoderTransferir() {
		//cliente origen.
		Integer dni = 12345;
		String apellido = "Perez";
		Cliente cliente = new Cliente(dni,apellido);
		banco.agregarCliente(cliente);
		//cliente destino.
		Integer dni2 = 6789;
		String apellido2 = "Parra";
		Cliente cliente2 = new Cliente(dni2,apellido2);
		banco.agregarCliente(cliente2);
		
		//cuenta 1
		Integer cbu = 112233;
		Double limiteDescubierto = 500.0;
		CuentaCorriente cc = banco.agregarCuentaCorriente(cbu, dni, limiteDescubierto);
		
		//cuenta 2
		Integer cbu2 = 445566;
		CajaAhorro ca = banco.agregarCajaAhorro(cbu2, dni2);
		
		
		
		
		
		
		
		
		assertTrue(banco.getCuentas().contains(cc)); // se verifica si se registra la primera cuenta
		assertTrue(banco.getCuentas().contains(ca)); // verifica si se registra la segunda cuenta;
	
		Integer valorEsperado = 2;
		Integer valorObtenido = banco.getCuentas().size();
		assertEquals(valorEsperado, valorObtenido); // verifica que se hayan creado las 2  cuentas
		
	}
	
	
	
	
}

