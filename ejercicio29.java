public class ejercicio29 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(System.console().readLine("Dime el numero que quieres excluir"));
        for (int i =0; i<=100; i++){
            if (i == numero) {
                continue;
            }
            System.out.println(i);
        }
    }
}
