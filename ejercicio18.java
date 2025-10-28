public class ejercicio18 {
  public static void main(String[] args) {

    
    int edad = Integer.parseInt(System.console().readLine("¿Cuantos años tiene?"));
    if (edad < 18) {
      System.out.println("No puedes acceder a la ruleta");
      return;
    }
    
    int seccionAleatorio = (int) (Math.random() * 3 + 1);

    System.out.println("Bienvenido a la ruleta, elige una de las siguientes opciones para poder jugar:");
    int respuesta = Integer.parseInt(System.console().readLine("Elige una opción del 1 al 4"));

    switch (respuesta) {
      case 1: 
          int colorAleatorio = (int) (Math.random() * 3 + 1);
          System.out.println("El color aleatorio es: " + colorAleatorio);
          if (colorAleatorio == 1) {
            System.out.println("El color es rojo");
          } else if (colorAleatorio == 2) {
            System.out.println("El color es negro");
          } else {
            System.out.println("El color es verde");
          }
          break;
        
          case 2:
          int numeroAleatorio = (int) (Math.random() * 36 + 1);
          System.out.println("El número aleatorio es: " + numeroAleatorio);
          break;

          case 3:
          int parImparAleatorio = (int) (Math.random() * 2 + 1);
          System.out.println("El par o impar aleatorio es: " + parImparAleatorio);
          if (parImparAleatorio == 1) {
            System.out.println("El número es par");
          } else {
            System.out.println("El número es impar");
          }
          break;
          case 4:
          System.out.println("La sección aleatoria es: " + seccionAleatorio);
          if (seccionAleatorio == 1) {
            System.out.println("La sección es 1");
          } else if (seccionAleatorio == 2) {
            System.out.println("La sección es 2");
          } else {
            System.out.println("La sección es 3");
          }
          




        
          
          

       
            


      }
          }
        }
            