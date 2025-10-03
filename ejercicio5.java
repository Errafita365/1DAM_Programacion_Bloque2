public class ejercicio5 {
        public static void main(String[] args) {
        int nota = Integer.parseInt(System.console().readLine("Ingresa una nota de tu asignatura"));

        if (nota >=0 && nota <=4) {
            System.out.println("Ha sacado una nota insuficiente");
            } else if (nota >=4 && nota <=5) {
                System.out.println("Ha sacado una nota suficiente");
                 } else if (nota >=5 && nota <=8) {
                    System.out.println("Ha sacado una nota  notable");
                  }  else if (nota >=8 && nota <=10) { 
                    System.out.println("Ha sacado una nota sobresaliente");
                }
            }
        }
        
          
