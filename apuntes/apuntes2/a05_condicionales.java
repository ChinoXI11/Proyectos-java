public class a05_condicionales {
    public static void main(String[] args) {
        

    // condicionales = nos permite tomar desiciones en el codigo, java va a ejecutar diferentes lineas de codigo, segun si la condicion se cumple o no

     // sentencia if , el se y else if
     // if: es para ejecutar el bloque si cumple una condicion
     // else: es por si se cumplio lo contrario de esa condicion
     // else if: es para agregar una segunda condicion despues de if

     var age = 18; // la condicion es si o no eres meyor de edad
     if (age > 18) {
      System.out.println("El usuario es mayor de edad"); // si age3 > 18 imprimira este
     } else if (age == 18) {
      System.out.println("El usuario acaba de cumplir la mayoria de edad"); // si age3 == 18 imprimira este
     } else {
      System.out.println("El usuario es menor de edad"); // si age3 < 18 imprimira este
     } 

     // sentencia switch , case , break y default
     // switch: al igual que if sirve para establecer una condicion, sirve para acabar revisando el valor de la variable
     // case: sirve para establecer cual es el valor que queremos saber si aplica a la condicion del switch
     // break: a diferencia del if que al cumplir una condicion no sigue revisando las otras, switch sigue imprimiendo sin importar el valor
     //        por eso se utiliza el break para romper esa ejecucion
     // default: sirve como un else, por si el valor dado no cumple con ningun case
     
     var day = 2;
     switch (day) {
      case 1:                         // si no colocamos break imprimira todos sin importar el valor
        System.out.println("Lunes");  // si day vale 1 imprimira Lunes
        break;                       
      case 2:
        System.out.println("Martes"); // si day vale 2 imprimira Martes
        break;
      case 3:
        System.out.println("Miercoles"); // si day vale imprimira Miercoles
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
        System.out.println("No es ni ningun dia de la semana"); // defauel sirve como un else, si day no vale ni 1, 2 o 3 etc, imprimira este
     }

    }
}
