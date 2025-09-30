//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String nombre = "Marcos";
    System.out.println("Hola " + nombre);

    double lado1 = 10;
    double lado2 = 12;
    double area = (lado1 * lado2);
    System.out.println("mostrar resultado del area " + area);

    int Edad1 = 25;
    int Edad2 = 19;
    if (Edad1 > Edad2) {
        System.out.println("la edad mayor es la " + Edad1);
    } else {
        System.out.println("La edad mayor es la " + Edad2);
    }

    int nota = 50;
    if (nota > 60) {
        System.out.println("aprobado" + nota);
    } else
        System.out.println("reaprobado " + nota);

    int temperatura = 40;
    if (temperatura > 30) {
        System.out.println("hace calor");
    } else
        System.out.println("clima agradable");

    int numero = 0;
    if (numero > 0) {
        System.out.println("positivo");
    } else if  (numero<0) {
        System.out.println("negativo");
    } else {
        System.out.println("cero");

        int numero1 = 8;
        int numero2 = 5;
        int numero3 = 3;
        if (numero1 > numero2 && numero1 > numero3){
            System.out.println("El numero 1 es mayor");

        } else if (numero2 > numero1 && numero2 > numero3) {
            System.out.println("El numero 2 es el mayor");

        }else
            System.out.println("El numero 3 es mayor");



        }


    }






