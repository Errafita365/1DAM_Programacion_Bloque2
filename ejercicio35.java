/*
 Programa hucha,al que le dices cuanto quieres ahorrar y luego cuanto vas metiendo y te avisa cuando tienes suficiente.
 */
public class ejercicio35 {
    public static void main(String[] args) {
        int hucha = 0;
        System.out.println("¿Cuánto quieres ahorrar?");
        int objetivo = Integer.parseInt(System.console().readLine());
        while (hucha < objetivo) {
            System.out.println("¿Cuánto vas a meter en la hucha?");
            int cantidad = Integer.parseInt(System.console().readLine());
            hucha += cantidad;
            System.out.println("Llevas " + hucha + " euros en la hucha.");
        }
        System.out.println("¡ Muchas felicidades! Has podido alcanzar tu objetivo de ahorro de " + objetivo + " euros.");
    }
}
