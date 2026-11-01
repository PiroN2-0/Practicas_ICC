import java.util.Scanner;

public class CabanaDelMisterio {
    public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
    //Declaracion de variables
    final int AN = 12;
    char tipoClient1 = 'N';
    char preferente = 'P';
	char estandar = 'E';
	char riesgosos = 'R';
    double saldoComFin = 0.0;
    boolean todoBien = true;
    String Client1 = "";
    double precioCl1 = 0.0;
    int periodopago= 0;
    double interesAn = 0.0;
    int tipoClientUs = 0;
    int seleccionUs = -1;
    double interesCom = 0.0;
    double interesSim = 0.0;
    double difInteres = 0.0;
    double tiempoAn = 0.0;
    double interesTotl = 0.0;
    double pagoTotl = 0.0;
    int operacionesEf = 0;
    int erroresUs = 0;
    String motivo ="";
    //Variables que declra el usuario y vereficacion  de cada una
    System.out.println("==========================================================================");
    System.out.println("|                    Bienvenido al CotizadorPines                        |");
    System.out.println("==========================================================================");
    System.out.print("Itroduce tu nombre: ");
        Client1= sc.nextLine();
    while (true) {
            System.out.println("Para Preferente 1, Para Estandar 2, Para Riesgoso 3");
            System.out.print("Introduce el número de tipo de cliente que es: ");
            if (sc.hasNextInt()) {
             tipoClientUs = sc.nextInt();
            if (tipoClientUs==1||tipoClientUs==2||tipoClientUs==3) {
             break;
            }else{
                System.out.println("No es un número de tipo de cliente válido");
            }
            }else{
                sc.next();
                System.out.println("No es un número entero");
            }
    }
        while (true) {
        System.out.print("Ingresa el capital que se va a financiar: ");
        if (sc.hasNextDouble()) {
            precioCl1 = sc.nextDouble();
        if (precioCl1>0) {
            break;
        }else{
            System.out.println("No es un número positivo");
        }
        }else{
            sc.next();
            System.out.println("No es un número con decimales");
        }
    }
    while (true) {
        System.out.print("Ingresa la tasa anual: ");
    if (sc.hasNextDouble()) {
        interesAn = sc.nextDouble();
    if (interesAn>0) {
        break;
    }else{
        System.out.println("No es una tasa positiva: ");
    }
    }else{
        sc.next();
        System.out.println("No es un número entero");
    }
    }
    while (todoBien) {
        System.out.print("Ingrese el plazo en meses en el que pagará la deuda: ");
        if (sc.hasNextInt()) {
            periodopago = sc.nextInt();
        if (periodopago>0) {
            break;
        }else{
            System.out.println("El plazo tiene que ser positivo");
        }
        }else{
            sc.next();
            System.out.println("No es un número entero");
        }
    }
    System.out.println("==========================================================================");
    
    //Evaluacion del tipo de cliente
    if (tipoClientUs==1) {
        tipoClient1 = preferente;     
    }
    if (tipoClientUs==2) {
        tipoClient1 = estandar;
    }
    if (tipoClientUs==3) {
       tipoClient1 = riesgosos;
    }
    //declaracion de deuda 
    double deuda = precioCl1;

        if (tipoClient1==preferente) {
            interesAn -=2; 
        }else if(tipoClient1==riesgosos){
            interesAn += 3;
		}
    //para que el if afecte al interes compuesto tambien
    double interesMen = interesAn/100.0/AN;
    //menu interactivo
    while (todoBien) {
    System.out.println("==========================================================================");
    System.out.println("Sistema de prestamos de la Cabaña del misterio");
    System.out.println("Operaciones disponibles");
    System.out.println("1) Cotizar con interes simple.");
    System.out.println("2) Cotizar con interes compuesto.");
    System.out.println("3) Comapara interes simple y compuesto");
    System.out.println("4) Cambiar el capital del prestamo");
    System.out.println("0) Salir");
    System.out.println("==========================================================================");
        System.out.print("Por favor, elige una opcion: ");
        seleccionUs = -1; //actualizacion de variable en cada ciclo
        if (sc.hasNextInt()) {
        seleccionUs = sc.nextInt();
        if (seleccionUs<0||seleccionUs>4) {
            System.out.println("No es número de eleccion valido");
            seleccionUs = -1;
            erroresUs +=1;
        }
    }else{
        sc.next();
        System.out.println("No es un número");
        erroresUs += 1;
    }
    //contador de errores
        if (erroresUs==3) {
        seleccionUs=-1;
        todoBien = false;
        motivo = "Se alcanzo el limnite de errores";
    }
    //Switch para que se ejecuten las opciones del menu
    switch (seleccionUs) {
        case 0:
        motivo = "El usuario eligió salir";
        todoBien = false;
        break;
        case 1:
        tiempoAn = (double) periodopago / AN;
        interesTotl= ((((double)precioCl1 * interesAn) / 100 ) * tiempoAn);
		pagoTotl = (double) precioCl1 + interesTotl;
        System.out.println("==========================================================================");
        System.out.println("Opción 1: Cotización de interés simple");
        System.out.println("Nombre : "+Client1);
        System.out.println("Tipo de cliente : "+tipoClient1);
        System.out.printf("Capital del préstamo: %.2f%n",precioCl1);
        System.out.println("Tasa anual: "+interesAn);
        System.out.println("Plazo en meses : "+periodopago);
        System.out.printf("Interés simple = %.2f%n",interesTotl);
        System.out.printf("Toatl a pagar = %.2f%n",pagoTotl);
        System.out.println("==========================================================================");
        operacionesEf +=1;//Actualizacion de operacion efectiva
            break;
        case 2:
        deuda = precioCl1;
        System.out.println("==========================================================================");
        System.out.println("Opción 2: Cotizacion de interés compuesto");
        System.out.println("Nombre : "+Client1);
        System.out.println("Tipo de cliente : "+tipoClient1);
        System.out.println("Capital del préstamo: "+precioCl1);
        System.out.println("Tasa anual: "+interesAn);
        System.out.println("Plazo en meses : "+periodopago);
        for(int i=1; i<=periodopago; i++){
        deuda = deuda*(1.0+interesMen);
        System.out.printf("Mes %d = %.2f%n", i, deuda);
        }
        System.out.printf("Interés compuesto = %.2f%n",(deuda-precioCl1));
        System.out.printf("Total a pagar = %.2f%n",deuda);
        System.out.println("==========================================================================");
        operacionesEf +=1;//Actualizacion de operacion efectiva
            break;
        case 3:
        tiempoAn = (double) periodopago / AN;
        interesTotl= ((((double)precioCl1 * interesAn) / 100 ) * tiempoAn);
        saldoComFin = precioCl1*Math.pow((1.0+interesMen), periodopago);
        interesCom = saldoComFin-precioCl1;
        interesSim = interesTotl;
        if (interesCom>interesSim) {
            difInteres = interesCom-interesSim;
        }
        if (interesCom<interesSim) {
            difInteres = interesSim-interesCom;
        }
        System.out.println("==========================================================================");
        System.out.println("Opción 3 : Comparación de intereses");
        System.out.printf("Interés simple = %.2f%n",interesTotl);
        System.out.printf("Interés compuesto = %.2f%n",interesCom);
        System.out.printf("La diferencia entre ellos es de %.2f%n",difInteres);
        if (interesCom>interesSim) {
            System.out.println("El interés compuesto es mayor.");
        }
        if (interesCom<interesTotl) {
            System.out.println("El interés simple es mayor.");
        }
        System.out.println("==========================================================================");
        operacionesEf +=1;//Actualizacion de operacion efectiva
            break;
        case 4:
        while (true) {
        System.out.println("==========================================================================");
        System.out.print("Ingresa el nuevo capital a cotizar: ");
        if(sc.hasNextDouble()){
            precioCl1 = sc.nextDouble();
            deuda = precioCl1;
        if (precioCl1>0) {
            break;
        }else{
            System.out.println("Tiene que ser un capital positivo");   
        }
        }else{
            sc.next();
            System.out.println("No es un número");
        }
        }
        tiempoAn = (double) periodopago / AN;
        interesTotl= ((((double)precioCl1 * interesAn) / 100 ) * tiempoAn);
		pagoTotl = (double) precioCl1 + interesTotl;
        saldoComFin = deuda*Math.pow((1.0+interesMen), periodopago);
        interesSim = interesTotl;
        interesCom = saldoComFin-precioCl1;
        if (interesCom>interesSim) {
            difInteres = interesCom-interesSim;
        }
        if (interesCom<interesSim) {
            difInteres = interesSim-interesCom;
        }
        System.out.println("==========================================================================");
        System.out.printf("Interés simple = %.2f%n",interesSim);
        System.out.printf("Total con interés simple = %.2f%n",pagoTotl);
        System.out.printf("Interés compuesto = %.2f%n",interesCom);
        System.out.printf("Total con interés compuesto = %.2f%n",saldoComFin);
        System.out.printf("Diferencia = %.2f%n",difInteres);
        System.out.println("==========================================================================");
        operacionesEf +=1;//Actualizacion de operacion efectiva
    }
    //Verificador de acciones efectivas
    if (operacionesEf==5) {
        motivo = "Se alcanzo el limite de operaciónes efectivas";
        todoBien = false;
    }
    }
    //Resumen del progrma
        System.out.println("==========================================================================");
        System.out.println("RESUMEN");
        System.out.println("Cliente: " + Client1);
        System.out.println("Operaciones efectivas: " + operacionesEf);
        System.out.println("Errores en el menú: " + erroresUs);
        System.out.printf("Capital final del préstamo: $%.2f%n", precioCl1);
        System.out.println("Motivo de término: " + motivo);
        System.out.println("==========================================================================");
        }
    }