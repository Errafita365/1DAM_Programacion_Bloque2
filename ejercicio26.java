public class ejercicio26 {
    public static void main(String[] args) {
        String frase;
        for (int i =0; i <100; i ++) {
            frase =System.console().readLine("Dime una frase");
            System.out.println(frase);
          if   (frase.equalsIgnoreCase("stop")) {
            break;
          }
        }
    }
}
