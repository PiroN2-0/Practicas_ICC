import java.util.Scanner;

public class PiInteractivo {
    public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    //Variables que quiero que actualice el while
    double cantidadDards = 0.0;
    double dardos = 0.0;
    int cantidadDardUs = 0;
    boolean datoNoValido = true;
    
    while (datoNoValido) {
    System.out.println("(Solo se valen números enteros)");
    System.out.print("Ingresa el numero de dardos que quieres lanzar para estimar Pi: ");
    //Verificacion de que el dato ingresado sea válido
        if (sc.hasNextInt()) {
            cantidadDardUs = sc.nextInt();
        if (cantidadDardUs>0) {
            datoNoValido = false;
        }else{ System.out.println("no es numero positivo");

        }
        }else{
            sc.next();
            System.out.println("No es un número entero");
        }

    }
    //while que no va a parar hasta que llegue al num de dardos que quieres
    while (cantidadDards<cantidadDardUs) {
        double cordenadaX = Math.random();
        double cordenadaY = Math.random();
        if ((cordenadaX*cordenadaX)+(cordenadaY*cordenadaY)<=1) {
            dardos++;
        }
        cantidadDards++;   
    }
    //Sacar la estimacion de Pi
    double estimPi = 4 * (dardos / cantidadDards);
    //Impresion de texto y variables
    System.out.printf("La estiamcion de Pi es: %.6f%n",estimPi);
    System.out.println("Total de dardos lanzados: "+(int)cantidadDards);
    System.out.println("Cantidad de dardos que cayeron dentro del circulo: "+(int)dardos);
    }
}
