import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase principal que gestiona un menú interactivo
 * para administrar múltiples cuentas bancarias.
 */
public class PrincipalCuenta {

  /**
   * Método principal que ejecuta el programa.
   * Permite crear, seleccionar, consultar y eliminar cuentas.
   */
  public static void main(String[] args) {
    ArrayList<Cuenta> cuentas = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    Cuenta cuentaActual = null;
    int opcion;

    do {
      // Menú principal de opciones
      System.out.println("\nMenú principal");
      System.out.println("1) Crear Cuenta");
      System.out.println("2) Conocer la cantidad de Cuentas Creadas");
      System.out.println("3) Listar Cuentas");
      System.out.println("4) Seleccionar Cuenta actual");
      System.out.println("5) Cambiar nombre del titular");
      System.out.println("6) Depositar");
      System.out.println("7) Retirar");
      System.out.println("8) Consultar Saldo");
      System.out.println("9) Consultar Estado");
      System.out.println("10) Eliminar cuenta");
      System.out.println("0) Salir");
      System.out.print("Opción: ");
      opcion = sc.nextInt();
      sc.nextLine(); // limpiar buffer

      switch (opcion) {
        case 1:
          // Crear una nueva cuenta
          System.out.print("Digite nombre del titular (o deje vacío): ");
          String nombre = sc.nextLine();
          System.out.print("Digite saldo inicial: ");
          double saldo = sc.nextDouble();
          sc.nextLine();

          Cuenta nueva;
          if (nombre.isEmpty()) {
            nueva = new Cuenta(saldo);
            System.out.print("Luego puede asignar titular con setNombreCuentaHabiente.\n");
          } else {
            nueva = new Cuenta(nombre, saldo);
          }

          cuentas.add(nueva);
          System.out.println("Cuenta creada: " + nueva.getCodCuenta());
          break;

        case 2:
          // Mostrar cantidad de cuentas creadas
          System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
          break;

        case 3:
          // Listar todas las cuentas existentes
          if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas creadas.");
          } else {
            for (int i = 0; i < cuentas.size(); i++) {
              System.out.println((i + 1) + ") " + cuentas.get(i).getCodCuenta());
            }
          }
          break;

        case 4:
          // Seleccionar una cuenta para operar
          if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas para seleccionar.");
          } else {
            System.out.print("Digite el número de la cuenta: ");
            int idx = sc.nextInt();
            sc.nextLine();
            if (idx >= 1 && idx <= cuentas.size()) {
              cuentaActual = cuentas.get(idx - 1);
              System.out.println("Seleccionada la cuenta: " + cuentaActual.getCodCuenta());
            } else {
              System.out.println("Número inválido.");
            }
          }
          break;

          case 5:
          // Cambiar el nombre del titular
          if (cuentaActual == null) {
            System.out.println("Primero seleccione una cuenta.");
          } else {
            System.out.print("Digite el nuevo nombre del titular: ");
            String nuevoNombre = sc.nextLine();
            cuentaActual.setNombreCuentaHabiente(nuevoNombre);
            System.out.println("Nombre actualizado correctamente.");
          }
          break;
          
        case 6:
          // Depositar en la cuenta seleccionada
          if (cuentaActual == null) {
            System.out.println("Primero seleccione una cuenta.");
          } else {
            System.out.print("Monto a depositar: ");
            double dep = sc.nextDouble();
            sc.nextLine();
            double nuevoSaldo = cuentaActual.depositar(dep);
            System.out.println("Depósito realizado. Saldo actual: " + nuevoSaldo);
          }
          break;

        case 7:
          // Retirar de la cuenta seleccionada
          if (cuentaActual == null) {
            System.out.println("Primero seleccione una cuenta.");
          } else {
            System.out.print("Monto a retirar: ");
            double ret = sc.nextDouble();
            sc.nextLine();
            double saldoAntes = cuentaActual.getSaldo();
            double nuevoSaldo = cuentaActual.retirar(ret);
            if (nuevoSaldo < saldoAntes) {
              System.out.println("Retiro exitoso. Saldo actual: " + nuevoSaldo);
            } else {
              System.out.println("Fondos insuficientes. Saldo actual: " + nuevoSaldo);
            }
          }
          break;

        case 8:
          // Consultar saldo actual
          if (cuentaActual == null) {
            System.out.println("Primero seleccione una cuenta.");
          } else {
            System.out.println("Saldo disponible: " + cuentaActual.getSaldo());
          }
          break;

        case 9:
          // Consultar estado completo de la cuenta
          if (cuentaActual == null) {
            System.out.println("Primero seleccione una cuenta.");
          } else {
            System.out.println(cuentaActual.toString());
          }
          break;

        case 10:
          // Eliminar la cuenta seleccionada
          if (cuentaActual == null) {
            System.out.println("Primero seleccione una cuenta.");
          } else {
            cuentas.remove(cuentaActual);
            System.out.println("Cuenta " + cuentaActual.getCodCuenta() + " eliminada correctamente.");
            cuentaActual = null;
          }
          break;

        case 0:
          System.out.println("¡Hasta luego!");
          break;

        default:
          System.out.println("Opción inválida.");
      }
    } while (opcion != 0);

    sc.close();
  }
}

