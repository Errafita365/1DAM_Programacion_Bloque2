public class ejercicio31 {
    public static void main (String[] args) {
        int numero = (int)(Math.random() *100);
        int adivinar = Integer.parseInt(System.console().readLine("Adivina en que numero estoy pensando del(0 al 100) "));
        while (numero != adivinar) {
            System.out.println("Ese numero no es en el que estoy pensando");

            if (numero > adivinar) {
                System.out.println("El numero en el que estoy pensando es mayor");
            } else if (numero < adivinar) {
                System.out.println("El numero en el que estoy pensando es menor");
            }
            adivinar = Integer.parseInt(System.console().readLine());
        }
        System.out.println("Felicidades, acertaste el numero en el que pensaba");

    }
}
