package cuentas;


/**
 * Clase que representa una cuenta bancaria
 * 
 * Permite realizar operaciones básicas como consultar saldo,
 * ingresar y retirar dinero
 */
public class CCuenta {

	/**
	 * Nombre del titular de la cuenta
	 */
    private String nombre;
    /**
     * Número de cuenta bancaria
     */
    private String cuenta;
    /*
     * Saldo actual de la cuenta
     */
    private double saldo;
    /**
     * Tipo de interés aplicado a la cuenta
     */
    private double tipoInterés;

    /**
     * Constructor por defecto
     * Crea una cuenta sin inicializar sus atributos
     */
    public CCuenta()
    {
    }
    
    /**
     * Constructor con parámetros
     *
     * @param nom Nombre del titular
     * @param cue Número de cuenta
     * @param sal Saldo inicial
     * @param tipo Tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        setNombre(nom);
        setCuenta(cue);
        setSaldo(sal);
    }

    /**
     * Devuelve el saldo actual de la cuenta
     *
     * @return saldo actual
     */
    public double estado()
    {
        return getSaldo();
    }

    
/**
 * Ingresa una cantidad de dinero en la cuenta
 * @param cantidad importe a ingresar
 * @throws Exception si la cantidad es negativa
 */
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        setSaldo(getSaldo() + cantidad);
    }

    /**
     * Retira una cantidad de dinero de la cuenta.
     *
     * @param cantidad importe a retirar
     * @throws Exception si la cantidad es negativa o no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        setSaldo(getSaldo() - cantidad);
    }

    /**
     * Devuelve el nombre del titular.
     *
     * @return nombre del titular
     */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Modifica el nombre del titular.
	 *
	 * @param nombre nuevo nombre del titular
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Devuelve el número de cuenta.
	 *
	 * @return número de cuenta
	 */
	public String getCuenta() {
		return cuenta;
	}

	/**
	 * Modifica el número de cuenta.
	 *
	 * @param cuenta nuevo número de cuenta
	 */
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	/**
	 * Devuelve el saldo actual.
	 *
	 * @return saldo
	 */
	private double getSaldo() {
		return saldo;
	}

	/**
	 * Modifica el saldo de la cuenta.
	 *
	 * @param saldo nuevo saldo
	 */
	private void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	/**
	 * Devuelve el tipo de interés.
	 *
	 * @return tipo de interés
	 */
	public double getTipoInterés() {
		return tipoInterés;
	}

	/**
	 * Modifica el tipo de interés.
	 *
	 * @param tipoInterés nuevo tipo de interés
	 */
	public void setTipoInterés(double tipoInterés) {
		this.tipoInterés = tipoInterés;
	}
}
