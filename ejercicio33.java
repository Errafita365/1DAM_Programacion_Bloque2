/* Crea un programa que simule un saldo bancario.
         
El usuario puede introducir un importe positivo para ingresar dinero y uno negativo para retirarlo.
El programa sigue ejecutándose hasta que el saldo sea inferior a cero euros.*/

public class ejercicio33 {
    public static void main(String[] args) {
        int salario = Integer.parseInt(System.console().readLine("Introduce un salario inicial de tu cuenta bancaria: "));
        while (salario >= 0) {
            int importe = Integer.parseInt(System.console().readLine("Introduce un importe (positivo para ingresar, negativo para retirar): "));
            salario += importe;
            System.out.println("Saldo actual: " + salario + " euros.");
        }
        System.out.println("Saldo insuficiente. La cuenta está en negativo.");
    }
}
