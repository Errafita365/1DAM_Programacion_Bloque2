public class ejercicio28 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(System.console().readLine("dime el numero en el que deseas detenerte"));

        for (int i = 0; i<=100; i++){
            System.out.println(i);
            if (numero == i) {
                i += 100;              
            }
        }
        
    }
}
