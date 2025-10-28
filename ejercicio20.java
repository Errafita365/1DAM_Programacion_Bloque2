/*
Desarrolla un juego por consola en el que pueda jugar a piedra, papel o tijera el usuario
contra el PC. Primero el usuario introduce su elección, después el programa genera
aleatoriamente la suya y la muestra, y por último el programa indica quién ha ganado.
 */

public class ejercicio20 {
    public static void main(String[] args) {
      int usuario = Integer.parseInt(System.console().readLine("Elige: 1 piedra, 2 papel, 3 tijera")); 
        int pc = (int)(Math.random()*3 + 1);
        
        System.out.println("El PC ha elegido: " + pc);
        if ((usuario == 1 && pc == 3) || (usuario == 2 && pc == 1) || (usuario == 3 && pc == 2)) {
          System.out.println("¡Has ganado!");
        } else if (usuario == pc) {
          System.out.println("Empate");
        } else {
          System.out.println("Ha ganado el PC, has perdido");

        }
        System.out.println("Fin del juego");
    }
    
}
