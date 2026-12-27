public class condicionalesejercicios {
    public static void main(String[] args) {
        
        int age = 18;
        if (age >= 18) {
            System.out.println("Si puede votar");
        } else {
            System.out.println("No puede votar");
        }


        int num1 = 1;
        int num2 = 2;
        if (num1 < num2) {
            System.out.println("el numero 1 es menor que el numero 2");
        } else if (num1 > num2) {
            System.out.println("el numero 1 es meyor que el numero 2");
        } else {
            System.out.println("el numero 1 es igual al numero 2");
        }


        int entero = 1;
        if (entero > 0) {
            System.out.println("El nuemro es positivo");
        } else if (entero < 0) {
            System.out.println("El numero es negativo");
        } else {
            System.out.println("El numero es cero");
        }

        int poi = 1;
        int pi = poi % 2;
        if (pi > 0 || poi == 7) {
            System.out.println("el numero es impar");
        } else if (poi == 0) {
            System.out.println("Cero no es ni par ni impar");
        } else {
            System.out.println("El numero es par");
        }

        int rango = 50;
        if (rango >= 1 && rango <= 100) {
            System.out.println("El numero se encuentra en el rango 1 a 100");
        } else {
            System.out.println("El numero no se encuentra en el rango 1 a 100");
        }

        int day = 1;
        switch (day) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
                default:
                System.out.println("No pertenece a ningun dia de la semana");
        }

        int nota = 57;
        if (nota >= 90 && nota <= 100) {
            System.out.println("Sobresaliente");
        } else if (nota >= 60 && nota <= 89) {
            System.out.println("Aprobado");
        } else if (nota >= 0 && nota <= 59) {
            System.out.println("Suspenso");
        } else {
            System.out.println("No es una nota valida");
        }


        int edad = 14;
        String acompañante = "Si";
        if (edad >= 15 || acompañante.equalsIgnoreCase("si")) {
            System.out.println("Puedes entrar al cine");
        } else {
            System.out.println("No puedes entrar al cine");
        }

        char vocal = 'a';
        switch (vocal) {
            case 'a':
                System.out.println("Es vocal");
                break;
            case 'e':
                System.out.println("Es vocal");
                break;
            case 'i':
                System.out.println("Es vocal");
                break;
            case 'o':
                System.out.println("Es vocal");
                break;
            case 'u':
                System.out.println("Es vocal");
                break;
            default:
                System.out.println("Es consonante");

        }


    }
}
