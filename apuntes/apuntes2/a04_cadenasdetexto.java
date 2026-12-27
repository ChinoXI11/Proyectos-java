public class a04_cadenasdetexto {
    public static void main(String[] args) {

     // Cadenas de texto (String)

     // declaracion

     // una variable es de texto al momento de colocarle las comillas ""

     String texto1 = "texto"; // esta es la forma mas rapida de escribir una variables de texto

     String texto2 = new String("Texto");
     var texto3 = new String("texto");
     
     // Concatenacion (operaciones basicas)

     //  para imprimir mi nombre y apellido y que no los imprima pegados puedo hacer el espacio en una variable

     String name = "Andres"; // String name = "Andres "
     String surname = "castro"; // o String surname = " castro"

     System.out.println(name + surname);
     System.out.println(name + " " + surname); // o tambien puedo hacer el espacio a la hora de imprimir

     // Lenght o longitud: directamente retorna la longitud de String (dice la cantidad de caracteres que tiene)

     System.out.println(name.length()); //como Andres tiene 6 caracteres, esto imprimira el numero 6

     // charAt: sirve si solo quiero un caracter que esta en una posicion escrita en un numero entero
     // los caracteres empiezan en la posicion 0

     System.out.println(name.charAt(0)); // imprimira la A

     System.out.println(name.charAt(5)); // ahora quiero la s
     System.out.println(name.charAt(name.length() - 1)); // tambien puedo pedir un caracter haciendo una resta con lenght dentro de charAt
     System.out.println(name.charAt(name.length() - 2));

     // substring o sub cadena: Es un trozo de la cadena, puedes hacer una subcadena desde el indice o posicion en el que comienza
     // o desde el indice o posicion en el que comienza hasta el que termina

     System.out.println(name.substring(0)); // Andres
     System.out.println(name.substring(0, 5)); // Andre

     // toUpperCase/toLowerCase o mayusculas y minusculas
     // Sirven para transformar una variable de texto en toda mayuscula o en toda minuscula

     System.out.println(name.toUpperCase()); // dara ANDRES
     System.out.println(name.toLowerCase()); // dara andres

     // tambien puedo cambiar el valor de la variable por una de estas dos operaciones

     // name2 = name2.toUpperCase();
     // System.out.println(name2); // ahora name vale ANDRES

     // Contains o comprobar si contiene algo: para saber si una cadena de texto contiene algo

     System.out.println("Hola".contains("ola")); // dara true
     System.out.println("Hola".contains("e")); // dara false

     // Tambien se puede combinar con toUpperCase/toLowerCase
     System.out.println("Hola".toUpperCase().contains("A")); // dara true
     System.out.println("Hola".toLowerCase().contains("h")); // dara true

     // equals o comparacion: sirve para comparar dos cadenas de texto
     
     System.out.println(name.equals("Andres")); // dara true
     System.out.println(name.equals("andres")); // dara false porque no ignora las mayusculas y minusculas

     // si queremos que ignore las mayusculas y minusculas usamos ,equalsIgnoreCase()
     System.out.println(name.equalsIgnoreCase("andres")); // dara true

     // == vs equals
              
     var a = "Andres";
     var b = "Andres"; // a3 y b3 son objetos identicos
     var c = new String("Andres"); // al colocar new String estoy creando un nuevo o diferente objeto

     System.out.println(a == b); // dara true
     System.out.println(a == c); // dara false
     System.out.println(a.equals(c)); // dara true
     
     // trim/replace

     // trim: sirven para limpiar las cadenas de texto de los espacios en blanco al principio y al final
     System.out.println(" Hola, soy Andres ".trim()); // dara Hola, soy Andres sin espacios al principio y al final

     // replace: sirve para reemplazar carecteres en concreto o si quiero acabar eliminado espacios
     System.out.println("Hola, soy Andres".replace(" ", "")); // dara Hola,soyAndres
     System.out.println("Hola, soy Andres".replace("Andres", "Castro")); // dara Hola, soy Castro

     // format: sirve para sustituir texto o numeros dentro de una cadena de texto
     // %s sirve para texto, %d sirve para numeros y %f sirve para los decimales

     System.out.println("Hola, soy Andres, tengo 18 años"); // esta es la manera normal

     var name2 = "Andres";
     var age2 = 18;
     System.out.println(String.format("Hola, soy %s, tengo %d años", name2, age2)); 
    }
}
