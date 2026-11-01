# Práctica 6 --- Entrada de datos y cierre de la Cabaña del Misterio

## Programas

- **PiInteractivo**: estima el valor de pi con el método Monte Carlo. El usuario elige cuántos dardos lanzar.
- **BinarioInteractivo**: convierte a binario un entero no negativo que escribe el usuario y pregunta si quiere convertir otro.
- **CabanaDelMisterio**: programa final del señor Pines. Registra al cliente y el préstamo, y muestra un menú para cotizar con interés simple, compuesto, compararlos o cambiar el capital. Termina con la opción 0, a la quinta operación o al tercer error en el menú, y muestra un resumen.

## Cómo compilar y ejecutar

Desde la carpeta `Practica06`:

```
javac -d bin src/*.java
java -cp bin PiInteractivo
java -cp bin BinarioInteractivo
java -cp bin CabanaDelMisterio
```

## Ejemplos de ejecución

**PiInteractivo**

```
Ingresa el numero de dardos que quieres lanzar para estimar Pi: hola
No es un número entero
Ingresa el numero de dardos que quieres lanzar para estimar Pi: 100000
La estiamcion de Pi es: 3.131560
```

**BinarioInteractivo**

```
Ingresa un número nque quieras convertir a binario: 26
El numero 26 en binario es 11010
Deseas repetir:n
ADIOOOOOS
```

**CabanaDelMisterio** (datos de Robbie: estándar, 12899, 15 %, 21 meses)

```
Por favor, elige una opcion: 3
Opción 3 : Comparación de intereses
Interés simple = 3385.99
Interés compuesto = 3844.71
La diferencia entre ellos es de 458.72
El interés compuesto es mayor.
```
