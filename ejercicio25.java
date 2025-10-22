public class ejercicio25 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(System.console().readLine("Elije un numero"));
        if (numero >=2) {  
        for (int i =2 ; i <numero; i+=2 ) {
            System.out.println(i);
            }
        }
    }
}
