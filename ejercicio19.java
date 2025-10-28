//Realiza un programa que muestre al azar el nombre de una carta de la baraja de póquer.
//Esta baraja está dividida en cuatro palos: picas, corazones, diamantes y tréboles. Cada palo
//está formado por 13 cartas, de las cuales 9 cartas son numerales y 4 literales: 2, 3, 4, 5, 6,
//7, 8, 9, 10, J, Q, K y A (que sería el 1). Tu programa deberá mostrar aleatoriamente algo
//como “4 de picas”, “J de tréboles”, etc

public class ejercicio19 {
    public static void main(String[] args) {
        int carta = (int)(Math.random()*13 + 1);
        int palo = (int)(Math.random()*4 + 1);
        String nombreCarta = "";
        String nombrePalo = "";


        switch(palo) {
            case 1:
                nombrePalo = "picas";
                break;
            case 2:
                nombrePalo = "corazones";
                break;
            case 3:
                nombrePalo = "diamantes";
                break;
            case 4:
                nombrePalo = "tréboles";
                break;
        }

        switch(carta) {
            case 1:
                nombreCarta = "2";
                break;
                case 2:
                nombreCarta = "3";
                break;
            case 3:
                nombreCarta = "4";
                break;
            case 4:
                nombreCarta = "5";
                break;
                case 5:
                nombreCarta = "6";
                break;
                case 6:
                nombreCarta = "7";
                break;
            case 7:
                nombreCarta = "8";
                break;
            case 8:
                nombreCarta = "9";
                break;
            case 9:
                nombreCarta = "10";
                break;
                case 10:
                nombreCarta = "A";
            case 11:
                nombreCarta = "J";
                break;
            case 12:
                nombreCarta = "Q";
                break;
            case 13:
                nombreCarta = "K";
                break;
            default:
                nombreCarta = Integer.toString(carta);
                break;
                
        }
        System.out.println("La carta seleccionada es: " + nombreCarta + " de " + nombrePalo);
        
    }
    
}
