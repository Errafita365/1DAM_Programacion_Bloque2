public class ejercicio17 {
    public static void main(String[] args) {
        int dado1 = (int) (Math.random()*6 + 1);
        int dado2 = (int) (Math.random()*6 + 1);
        int dado3 = (int) (Math.random()*6 + 1);
        int totalSuma = (dado1 + dado2 + dado3);
        System.out.println("El total de la suma de los tres dados es:" + (totalSuma));

    }
}
