/* Programa que calcula la media de todas las notas de una asignatura para calcular la media.
         
De primeras no se sabe cuántas notas se van a introducir, así que se le van preguntando
notas de forma indefinida. Cuando el usuario introduzca un número negativo finaliza el bucle,
mostrando entonces el resultado (la media de todas las notas).*/
public class ejercicio34 {
    public static void main(String[] args) {
        int sumaNotas =0;
        int contadorNotas =0;
        while (true) {
            int nota = Integer.parseInt(System.console().readLine("Introduce una nota (número negativo para poder finalizar): "));
            if (nota < 0) {
                break;
            }
            sumaNotas += nota;
            contadorNotas++;
        }
        if (contadorNotas > 0) {
            double media = (double) sumaNotas / contadorNotas;
            System.out.println("La media de las notas introducidas es: " + media);
        } else {
            System.out.println("No se han introducido notas válidas.");
        }

    }
}
