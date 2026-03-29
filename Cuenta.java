// Ariel Rodriguez Trejos
// Fecha de entrega: 28/03/26

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Representa una cuenta bancaria con saldo, titular, código único,
 * fecha de creación y registro de operaciones.
 */
public class Cuenta {

  private String codCuenta = "cta-";
  private double saldo;
  private String nombreCuentaHabiente;
  private String fechaCreacion;

  private int cantDepositosRealizados;
  private int cantRetirosExitososRealizados;
  private static int cantCuentasCreadas = 0; // Subrayado en el diagrama, es estático

  /**
   * Crea una nueva cuenta asignando titular y saldo inicial.
   * También genera un código único y guarda la fecha de creación.
   */
  public Cuenta(String pNombreCuentaHabiente, double pSaldo) {
    this.nombreCuentaHabiente = pNombreCuentaHabiente;
    this.saldo = pSaldo;

    cantCuentasCreadas++;
    this.codCuenta = "cta-" + cantCuentasCreadas;

    this.fechaCreacion = fechaActual();
    this.cantDepositosRealizados = 0;
    this.cantRetirosExitososRealizados = 0;
  }

  /**
   * Crea una cuenta con saldo inicial, sin especificar titular.
   */
  public Cuenta(double pSaldo) {
    this("", pSaldo);
  }

  /**
   * Devuelve la fecha actual
   */
  private String fechaActual() {
    DateFormat df = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
    return df.format(new Date());
  }

  /**
   * Cambia el nombre del titular de la cuenta.
   */
  public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
    this.nombreCuentaHabiente = pNombreCuentaHabiente;
  }

  /**
   * Obtiene el código único de la cuenta.
   */
  public String getCodCuenta() {
    return codCuenta;
  }

  /**
   * Obtiene el saldo actual de la cuenta.
   */
  public double getSaldo() {
    return saldo;
  }

  /**
   * Deposita dinero en la cuenta si el monto es válido.
   */
  public double depositar(double monto) {
    if (monto > 0) {
      saldo += monto;
      cantDepositosRealizados++;
    }
    return saldo;
  }

  /**
   * Retira dinero de la cuenta si el monto es válido
   * y no excede el saldo disponible.
   */
  public double retirar(double monto) {
    if (validarRetiro(monto)) {
      saldo -= monto;
      cantRetirosExitososRealizados++;
    }
    return saldo;
  }

  /**
   * Verifica si un retiro es válido.
   */
  private boolean validarRetiro(double monto) {
    return monto > 0 && monto <= saldo;
  }

  /**
   * Devuelve la cantidad de cuentas creadas.
   */
  public static int getCantCuentasCreadas() {
    return cantCuentasCreadas;
  }

  /**
   * Devuelve una representación en texto de la cuenta,
   * incluyendo código, titular, saldo, fecha y operaciones.
   */
  public String toString() {
    return "===== Cuenta =====\n"
         + "Código: " + codCuenta + "\n"
         + "Titular: " + nombreCuentaHabiente + "\n"
         + "Saldo: " + String.format("%.2f", saldo) + "\n"
         + "Fecha creación: " + fechaCreacion + "\n"
         + "Depósitos realizados: " + cantDepositosRealizados + "\n"
         + "Retiros exitosos realizados: " + cantRetirosExitososRealizados + "\n";
  }
}
