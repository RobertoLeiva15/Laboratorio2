package laboratorio;
import java.util.Scanner;
import java.util.Random;

public class Main {

    // pongo el scanner aqui arriba para que todos los metodos lo puedan usar
    // si lo pusiera dentro del main solo funcionaria ahi y los demas metodos no lo verian
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion = 0;

        // uso do-while para que el menu aparezca minimo una vez
        // y siga apareciendo hasta que el usuario elija la opcion 11 que es salir
        do {
            // muestro todas las opciones del menu
            System.out.println("\nMENU PRINCIPAL");
            System.out.println("1. Calculadora basica");
            System.out.println("2. Validacion de contrasena");
            System.out.println("3. Numeros primos");
            System.out.println("4. Suma de numeros pares");
            System.out.println("5. Conversion de temperatura");
            System.out.println("6. Contador de vocales");
            System.out.println("7. Calculo de factorial");
            System.out.println("8. Juego de adivinanza");
            System.out.println("9. Intercambio de numeros");
            System.out.println("10. Tabla de multiplicar");
            System.out.println("11. Salir");
            System.out.print("Elige una opcion: ");

            try {
                // intento leer lo que escribe el usuario y convertirlo a numero
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                // si escribe una letra o algo raro el programa no se rompe
                // solo muestra el mensaje y vuelve a mostrar el menu
                System.out.println("Eso no es un numero, intenta de nuevo.");
                continue; // regresa al inicio del do-while sin ejecutar el switch
            }

            // segun el numero que eligio llamo al metodo de ese ejercicio
            // cada case llama a un metodo diferente que esta mas abajo
            switch (opcion) {
                case 1:  ejercicioCalculadora(); break;
                case 2:  ejercicioContrasena();  break;
                case 3:  ejercicioPrimos();      break;
                case 4:  ejercicioSumaPares();   break;
                case 5:  ejercicioTemperatura(); break;
                case 6:  ejercicioVocales();     break;
                case 7:  ejercicioFactorial();   break;
                case 8:  ejercicioAdivinanza();  break;
                case 9:  ejercicioIntercambio(); break;
                case 10: ejercicioTabla();       break;
                case 11: System.out.println("Saliendo..."); break;
                // si el numero no esta en el menu aviso y vuelve a mostrar las opciones
                default: System.out.println("Numero no valido, elige entre 1 y 11.");
            }

        } while (opcion != 11); // el ciclo se repite hasta que elija salir

        sc.close(); // cierro el scanner al terminar para liberar memoria
    }


    // ejercicio 1 - calculadora basica
    // pide dos numeros y deja elegir entre suma resta multiplicacion y division
    static void ejercicioCalculadora() {

        double num1 = 0, num2 = 0;

        // pido el primer numero
        // el while se repite si el usuario escribe algo que no es numero
        boolean valido = false;
        while (!valido) {
            System.out.print("Primer numero: ");
            try {
                // Double.parseDouble convierte el texto que escribe el usuario a numero decimal
                num1 = Double.parseDouble(sc.nextLine());
                valido = true; // si llego aqui es porque si era numero, entonces salgo del while
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un numero, intenta de nuevo.");
            }
        }

        // hago lo mismo para el segundo numero
        valido = false;
        while (!valido) {
            System.out.print("Segundo numero: ");
            try {
                num2 = Double.parseDouble(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un numero, intenta de nuevo.");
            }
        }

        // muestro las operaciones disponibles
        System.out.println("Que operacion quieres hacer?");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.print("Opcion: ");

        int op = 0;
        try {
            op = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Opcion no valida.");
            return; // si la opcion no es numero salgo del metodo de una vez
        }

        // dependiendo de la operacion elegida llamo al metodo correspondiente
        // cada operacion esta en su propio metodo aqui abajo
        switch (op) {
            case 1:
                System.out.println("Resultado: " + sumar(num1, num2));
                break;
            case 2:
                System.out.println("Resultado: " + restar(num1, num2));
                break;
            case 3:
                System.out.println("Resultado: " + multiplicar(num1, num2));
                break;
            case 4:
                // antes de dividir reviso que el segundo numero no sea cero
                // porque matematicamente no se puede dividir entre cero
                if (num2 == 0) {
                    System.out.println("No se puede dividir entre cero.");
                } else {
                    System.out.println("Resultado: " + dividir(num1, num2));
                }
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }

    // metodos de las operaciones, cada uno recibe los dos numeros y devuelve el resultado
    static double sumar(double a, double b)       { return a + b; }
    static double restar(double a, double b)      { return a - b; }
    static double multiplicar(double a, double b) { return a * b; }
    static double dividir(double a, double b)     { return a / b; }


    // ejercicio 2 - validacion de contrasena
    // le sigue pidiendo la contrasena al usuario hasta que la escriba correcta
    static void ejercicioContrasena() {

        String contrasena;

        // uso do-while porque quiero pedir la contrasena al menos una vez
        // y seguir pidiendo si es incorrecta
        do {
            System.out.print("Ingresa la contrasena: ");
            contrasena = sc.nextLine(); // leo lo que escribe el usuario

            // comparo con .equals() porque en Java los textos no se comparan con ==
            // con == solo compararia la direccion en memoria no el contenido real
            if (!contrasena.equals("1234")) {
                System.out.println("Contrasena incorrecta, intenta de nuevo.");
            }

        } while (!contrasena.equals("1234")); // mientras no sea correcta sigue pidiendo

        System.out.println("Acceso concedido!");
    }


    // ejercicio 3 - numeros primos
    // pide un numero al usuario y dice si es primo o no
    static void ejercicioPrimos() {

        int numero = 0;
        boolean valido = false;

        // pido el numero con validacion para que no falle si escribe letras
        while (!valido) {
            System.out.print("Ingresa un numero: ");
            try {
                numero = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }

        // mando el numero al metodo esPrimo que devuelve true o false
        // segun lo que devuelva muestro el mensaje correcto
        if (esPrimo(numero)) {
            System.out.println(numero + " SI es un numero primo.");
        } else {
            System.out.println(numero + " NO es un numero primo.");
        }
    }

    // este metodo recibe un numero y devuelve true si es primo o false si no lo es
    static boolean esPrimo(int n) {
        // los numeros menores a 2 no se consideran primos por definicion
        if (n < 2) return false;

        // reviso si algun numero entre 2 y la raiz cuadrada de n lo divide exactamente
        // si el residuo de la division es 0 significa que tiene un divisor y no es primo
        // uso la raiz cuadrada porque no necesito revisar mas alla de ese punto, es mas eficiente
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false; // encontre un divisor, no es primo
            }
        }
        return true; // si ninguno lo dividio entonces si es primo
    }


    // ejercicio 4 - suma de numeros pares
    // el usuario va ingresando numeros y cuando escribe 0 termina
    // al final muestra la suma de solo los numeros pares que ingreso
    static void ejercicioSumaPares() {

        int suma = 0;
        int numero = -1; // lo inicio en -1 para que el while empiece a correr

        System.out.println("Ingresa numeros enteros (escribe 0 para terminar):");

        // el while sigue mientras el usuario no escriba 0
        while (numero != 0) {
            boolean valido = false;
            while (!valido) {
                System.out.print("Numero: ");
                try {
                    numero = Integer.parseInt(sc.nextLine());
                    valido = true;
                } catch (NumberFormatException e) {
                    System.out.println("Ingresa un numero entero valido.");
                }
            }

            // el operador % saca el residuo de dividir entre 2
            // si el residuo es 0 el numero es par y lo sumo
            // tambien me fijo que no sea el 0 porque ese es para salir no para sumar
            if (numero != 0 && numero % 2 == 0) {
                suma += numero; // sumo el numero par al total acumulado
            }
        }

        System.out.println("La suma de los numeros pares es: " + suma);
    }


    // ejercicio 5 - conversion de temperatura
    // el usuario elige si quiere convertir de celsius a fahrenheit o al reves
    static void ejercicioTemperatura() {

        System.out.println("Que conversion quieres hacer?");
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");
        System.out.print("Opcion: ");

        int op = 0;
        try {
            op = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Opcion no valida.");
            return; // salgo si la opcion no es valida
        }

        // pido la temperatura con validacion
        double temp = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print("Ingresa la temperatura: ");
            try {
                temp = Double.parseDouble(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }

        // llamo al metodo de conversion que corresponde y muestro el resultado
        if (op == 1) {
            System.out.println("Resultado: " + celsiusAFahrenheit(temp) + " F");
        } else if (op == 2) {
            System.out.println("Resultado: " + fahrenheitACelsius(temp) + " C");
        } else {
            System.out.println("Opcion no valida.");
        }
    }

    // formula matematica para convertir celsius a fahrenheit
    static double celsiusAFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    // formula matematica para convertir fahrenheit a celsius
    static double fahrenheitACelsius(double f) {
        return (f - 32) * 5 / 9;
    }


    // ejercicio 6 - contador de vocales
    // recibe una palabra o frase y cuenta cuantas vocales tiene
    static void ejercicioVocales() {

        System.out.print("Ingresa una palabra o frase: ");
        String texto = sc.nextLine(); // leo el texto que escribe el usuario

        // mando el texto al metodo contarVocales y muestro lo que devuelve
        System.out.println("Cantidad de vocales: " + contarVocales(texto));
    }

    // este metodo recorre el texto letra por letra y cuenta las vocales
    static int contarVocales(String texto) {
        int contador = 0;

        // paso todo a minusculas para no tener que revisar A E I O U por separado
        // asi con solo revisar a e i o u ya cubro los dos casos
        String textoMinusculas = texto.toLowerCase();

        // recorro el texto letra por letra usando el for
        // length() me dice cuantas letras tiene el texto
        for (int i = 0; i < textoMinusculas.length(); i++) {
            char letra = textoMinusculas.charAt(i); // saco la letra en la posicion i
            // reviso si esa letra es una vocal
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                contador++; // si es vocal le sumo 1 al contador
            }
        }
        return contador; // devuelvo el total de vocales encontradas
    }


    // ejercicio 7 - calculo de factorial
    // el factorial de un numero es ese numero multiplicado por todos los anteriores
    // ejemplo: factorial de 5 = 5 x 4 x 3 x 2 x 1 = 120
    static void ejercicioFactorial() {

        int numero = -1;
        boolean valido = false;

        while (!valido) {
            System.out.print("Ingresa un numero entero positivo: ");
            try {
                numero = Integer.parseInt(sc.nextLine());
                // el factorial no existe para numeros negativos asi que lo valido aparte
                if (numero < 0) {
                    System.out.println("El numero no puede ser negativo, intenta de nuevo.");
                } else {
                    valido = true; // si es positivo o cero si puedo calcular el factorial
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }

        System.out.println("El factorial de " + numero + " es: " + calcularFactorial(numero));
    }

    // este metodo calcula el factorial multiplicando desde 2 hasta n
    static long calcularFactorial(int n) {
        long resultado = 1;

        // si n es 0 o 1 el resultado ya es 1 y el for no se ejecuta
        // uso long en vez de int porque los factoriales crecen muy rapido
        // con numeros grandes un int normal se quedaria corto y daria resultados incorrectos
        for (int i = 2; i <= n; i++) {
            resultado *= i; // esto es lo mismo que resultado = resultado * i
        }
        return resultado;
    }


    // ejercicio 8 - juego de adivinanza
    // genera un numero al azar entre 1 y 100 y el usuario tiene que adivinarlo
    // le da pistas si el numero secreto es mayor o menor
    static void ejercicioAdivinanza() {

        Random random = new Random();
        // nextInt(100) genera un numero entre 0 y 99
        // le sumo 1 para que el rango sea entre 1 y 100
        int numeroSecreto = random.nextInt(100) + 1;
        int intento = 0;

        System.out.println("Adivina el numero entre 1 y 100!");

        // uso do-while porque el usuario debe intentar al menos una vez antes de revisar
        do {
            boolean valido = false;
            while (!valido) {
                System.out.print("Tu numero: ");
                try {
                    intento = Integer.parseInt(sc.nextLine());
                    valido = true;
                } catch (NumberFormatException e) {
                    System.out.println("Ingresa un numero valido.");
                }
            }

            // comparo el intento con el numero secreto y doy una pista
            if (intento < numeroSecreto) {
                System.out.println("El numero secreto es mayor, intenta de nuevo.");
            } else if (intento > numeroSecreto) {
                System.out.println("El numero secreto es menor, intenta de nuevo.");
            }
            // si son iguales el do-while se detiene y muestra el mensaje de felicidades

        } while (intento != numeroSecreto); // sigo pidiendo mientras no adivine

        System.out.println("Felicidades! Lo adivinaste, el numero era " + numeroSecreto);
    }


    // ejercicio 9 - intercambio de numeros
    // en Java los numeros simples no se pueden pasar por referencia
    // para simularlo uso un arreglo porque los arreglos si se pasan por referencia
    // eso quiere decir que los cambios que hago dentro del metodo si afectan al original
    static void ejercicioIntercambio() {

        // uso un arreglo de 2 posiciones para guardar los dos numeros
        // posicion 0 es el primer numero y posicion 1 es el segundo
        int[] valores = new int[2];
        boolean valido = false;

        // pido el primer numero
        while (!valido) {
            System.out.print("Primer numero: ");
            try {
                valores[0] = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }

        valido = false;

        // pido el segundo numero
        while (!valido) {
            System.out.print("Segundo numero: ");
            try {
                valores[1] = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }

        // muestro los valores antes de intercambiarlos
        System.out.println("Antes del intercambio:   a = " + valores[0] + ", b = " + valores[1]);

        // llamo al metodo que hace el intercambio pasandole el arreglo
        intercambiar(valores);

        // muestro los valores despues del intercambio para ver que si cambio
        System.out.println("Despues del intercambio: a = " + valores[0] + ", b = " + valores[1]);
    }

    // este metodo intercambia los dos valores dentro del arreglo
    static void intercambiar(int[] valores) {
        // necesito una variable temporal para no perder el primer valor
        // si no la usara al momento de pisar el primer valor con el segundo lo perderia
        // es como cuando quieres cambiar dos vasos de lugar y necesitas un tercer vaso de apoyo
        int temporal = valores[0];  // guardo el primero en temporal para no perderlo
        valores[0] = valores[1];    // piso el primero con el valor del segundo
        valores[1] = temporal;      // pongo en el segundo lo que guarde en temporal
    }


    // ejercicio 10 - tabla de multiplicar
    // pide un numero y muestra su tabla completa del 1 al 10
    static void ejercicioTabla() {

        int numero = 0;
        boolean valido = false;

        // pido el numero con validacion
        while (!valido) {
            System.out.print("Ingresa un numero para ver su tabla: ");
            try {
                numero = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }

        // llamo al metodo que genera e imprime la tabla
        mostrarTabla(numero);
    }

    // este metodo recibe el numero y muestra su tabla del 1 al 10 usando un for
    static void mostrarTabla(int n) {
        System.out.println("\nTabla de multiplicar del " + n + ":");
        // el for va desde 1 hasta 10 y en cada vuelta multiplica n por i
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}