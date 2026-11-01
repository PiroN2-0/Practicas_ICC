import java.util.Scanner;

public class BinarioInteractivo {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        //Bnadera de confirmacion de datos validos
        boolean repProg = true;
        char validRep;
        int binarioUs = 0;
        int residuo;
        //Primero pregunta y luego se ejecuta
    do {
        String binario = "";
        while (repProg) {
        System.out.print("Ingresa un número que quieras convertir a binario: ");
        //Revisa el dato enviado por el usuario
        if (sc.hasNextInt()) {
            binarioUs = sc.nextInt();
        if (binarioUs==0) {
            binario = "0";
            break;
        }
        if (binarioUs>=0) {
            repProg = false;
            }else{
                System.out.println("No es un número positivo");
            }
        }else{
                sc.next();
                System.out.println("no es número entero");
        }
    }
        int binarioOp = binarioUs;

        while (binarioOp>0) {
        residuo = binarioOp % 2; //residuo
        binario = residuo+binario; //concatenación
        binarioOp = binarioOp/2;//actualización
        }
        System.out.println("El numero "+binarioUs+" en binario es "+binario);
        System.out.println("(Para repetir S/s)");
        System.out.print("Deseas repetir:");
        validRep = sc.next().charAt(0);
        //Verificacion del usuario si quiere repetir el progrma
        if (validRep=='s'||validRep=='S') {
            repProg = true;
        }else{
            System.out.println("ADIOOOOOS"); 
        }
        } while (validRep=='s'||validRep=='S');
    }
}