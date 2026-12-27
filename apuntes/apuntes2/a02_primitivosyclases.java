public class a02_primitivosyclases {
    public static void main(String[] args) {
        
     // tipos de datos primitivos

     // el int sirve para numeros enteros
     int myInt = 18;
     System.out.println(myInt);

     // el double sirve para decimales
     double myDouble = 1.8;
     System.out.println(myDouble);

     // el char sirve para caracteres unicos y se usa la comilla simple''
     char myChar = 'a';
     System.out.println(myChar);

     // el boolean los tipos de datos booleanos siguen la logica comun, es decir verdadero o falso,
     // se pueden convinar para dar resultados verdaderos o falsos 
     boolean myBoolean = true;
     myBoolean = false;
     System.out.println(myBoolean);

     // clases: nos dicen si el tipo de variable clase .getClass() y .getSimpleName

     Integer myInteger = 18; // clase entero
     System.out.println(myInteger.getClass()); // dara class java.lang.Integer
     System.out.println(myInteger.getClass().getSimpleName()); // dara Integer

     Double myDouble2 = 1.8; // clase decimal
     System.out.println(myDouble2.getClass()); // dara class java.lang.Double
     System.out.println(myDouble2.getClass().getSimpleName()); // dara Double

     Boolean myBoolean2 = true;
     myBoolean2 = false;
     System.out.println(myBoolean2.getClass()); // dara class java.lang.Boolean
     System.out.println(myBoolean2.getClass().getSimpleName()); // dara Boolean

     Character myCharacter = 'a';
     System.out.println(myCharacter.getClass()); // dara class.lang.Character
     System.out.println(myCharacter.getClass().getSimpleName()); // dara Character

     String myString = "texto";
     System.out.println(myString.getClass()); // dara class.lang.String
     System.out.println(myString.getClass().getSimpleName()); // dara String
    }
}
