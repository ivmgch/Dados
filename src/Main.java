import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int suma1 = 0;
        int suma2 = 0;
        int suma3 = 0;
        Random aleatorio = new Random();
        for(int i = 1; i <= 20; ++i) {
            int dado1 = aleatorio.nextInt(6) + 1;
            System.out.println("Dado uno: " + dado1);
            int dado2 = aleatorio.nextInt(6) + 1;
            System.out.println("Dado dos: " + dado2);
            int dado3 = aleatorio.nextInt(6) + 1;
            System.out.println("Dado tres: " + dado3);
            suma1 += dado1;
            System.out.println("Resultado de la suma parcial del dado1: " + suma1);
            suma2 += dado2;
            System.out.println("Resultado de la suma parcial del dado2: " + suma2);
            suma3 += dado3;
            System.out.println("Resultado de la suma parcial del dado3: " + suma3);
        }
        System.out.println("----------RESULTADOS FINALES----------");
        System.out.println("Resultado suma de dado1: " + suma1);
        System.out.println("Resultado suma de dado2: " + suma2);
        System.out.println("Resultado suma de dado3: " + suma3);
        if (suma1 > suma2 && suma1 > suma3) {
            System.out.println("Dado 1 gana");
            if (suma2 > suma3){
                System.out.println("Dado 2 es el intermedio");
                System.out.println("Dado 3 es el mas bajo");
            }else {
                System.out.println("Dado 3 es el intermedio");
                System.out.println("Dado 2 es el mas bajo");
            }
        } else if (suma1 < suma2 && suma3 < suma2) {
            System.out.println("Dado 2 gana");
            if (suma1 > suma3){
                System.out.println("Dado 1 es el intermedio");
                System.out.println("Dado 3 es el mas bajo");
            }else {
                System.out.println("Dado 3 es el intermedio");
                System.out.println("Dado 1 es el mas bajo");
            }
        } else if (suma1 < suma3 && suma2 < suma3) {
            System.out.println("Dado 3 gana");
            if (suma1 > suma2){
                System.out.println("Dado 1 es el intermedio");
                System.out.println("Dado 2 es el mas bajo");
            }else {
                System.out.println("Dado 2 es el intermedio");
                System.out.println("Dado 1 es el mas bajo");
            }
        } else{
            System.out.println("la suma de dos o mas dados son iguales");
        }
        System.out.println("Fin");
    }
}