public class ejercicio14 {
    public static void main(String[] args) {
        String santo =(System.console().readLine("Cuando es tu santo"));
        int cumpleaños = Integer.parseInt(System.console().readLine("Cuantos años cumples"));
        int aniversario =Integer.parseInt(System.console().readLine("De que es el aniversario"));
        int respuesta = Integer.parseInt(System.console().readLine("Cual eliges (santo, cumpleaños, aniversario)"));
        int nombre = Integer.parseInt(System.console().readLine("Cual es tu nombre"));



        
        switch (respuesta) {
          case "santo":
          System.out.println(nombre);
          System.out.println("Feliz santo" + santo );
          break;



        }
    }
}
