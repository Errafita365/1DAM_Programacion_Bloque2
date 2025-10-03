public class ejercicio2 {
    public static void main(String[] args) {
        int hora = Integer.parseInt (System.console().readLine("Ponga una hora"));

        if (hora>=6 && hora <=12 ) {
            System.out.println("Buenos dias");
             } else if (hora>=0 && hora <=5 ) {
                System.out.println("Buenas noches");
                } else if (hora >=13 && hora<=23) {  
                  System.out.println("Buenas tardes");
                 } else {  
                    System.out.println("Hora incorrecta");
                    
                  
        }
    }
}
