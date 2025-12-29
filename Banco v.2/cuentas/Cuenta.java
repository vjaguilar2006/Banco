package cuentas;
//@author Víctor
//@version 1.0
//@since 2025-12-29
public class Cuenta {
// Comentario añadido para el segundo commit

	private String nombre;
	private String cuenta;
	private double saldo;

	//@param nombre Nombre del titular.
	//@param cuenta Número de cuenta.
	//@param saldo Saldo inicial.

	public Cuenta() {

	}

	public Cuenta(String nombre, String cuenta, double saldo) {
		this.nombre = nombre;
		this.cuenta = cuenta;
		this.saldo = saldo;
	}
	//@param cantidad Cantidad a ingresar.
	//@throws Exception Si la cantidad es negativa.
	@Override
	public String toString() {
		return "Titular: " + nombre + "\nCuenta: " + cuenta;
	}

	//Getter
	public double getSaldo() {
		return saldo;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCuenta() {
		return cuenta;
	}

	//Setter
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void ingresar(double cantidad) throws Exception {
		if (cantidad < 0)
			throw new Exception("No se puede ingresar una cantidad negativa");
		saldo = saldo + cantidad;
	}

	public void retirar(double cantidad) throws Exception {

		if (cantidad <= 0)
			throw new Exception("No se puede retirar una cantidad negativa");

		if (saldo < cantidad)
			throw new Exception("No se hay suficiente saldo");

		saldo = saldo - cantidad;
	}
}