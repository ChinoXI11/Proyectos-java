public class a03_operadores {
    public static void main(String[] args) {
        // operadores

     // aritmeticos: son los que se utilizan para realizar problemas matematicos

     var a = 5;
     var b = 3;

     System.out.println(a + b);
     System.out.println(a - b);
     System.out.println(a * b);
     System.out.println(a / b);
     System.out.println(a % b);    

     // asignacion: Sirven para darle nuevos valores a las variables y el resultado sera el nuevo valor
    
     a += 1; // a = a + 1
     System.out.println(a);

     a -= 1; // a = a - 1
     System.out.println(a);

     a *= 1; // a = a * 1
     System.out.println(a);

     a /= 1; // a = a / 1
     System.out.println(a);

     a %= 1; // a = a % 1
     System.out.println(a);

     // comparacion: Sirven para comparar valores que nos van a devolver verdadero(true) o falso(false)
     
     var x = 5;
     var y = 3;

     System.out.println(x == y); // igual ==
     System.out.println(x == 1); 
     System.out.println(x != y); // distinto !=
     System.out.println(x < y);  // menor <
     System.out.println(x <= y); // menor o igual <=
     System.out.println(x > y);  // mayor >
     System.out.println(x >= y); // mayor o igual >=
     
     // logicos: Sirven para combinar expresiones boolean
     
     // Y (AND)  con que alguno sea falso dara falso
     System.out.println(false && false);
     System.out.println(false && true);
     System.out.println(true && false);
     System.out.println(true && true);

     System.out.println(3 > 2 && 5 == 2 );

     // O (OR) con que alguno sea verdadero dara verdadero
     System.out.println(false || false);
     System.out.println(false || true);
     System.out.println(true || false);
     System.out.println(true || true);

     System.out.println(3 > 2 || 5 == 2 );

     // NO (NOT) gira el resultado

     // con &&
     System.out.println(!(false) && false);
     System.out.println(false && !(false));
     System.out.println(!(false && false));

     System.out.println(!(false) && true);
     System.out.println(false && !(true));
     System.out.println(!(false && true));

     System.out.println(!(true) && false);
     System.out.println(true && !(false));
     System.out.println(!(true && false));

     System.out.println(!(true) && true);
     System.out.println(true && !(true));
     System.out.println(!(true && true));

     System.out.println(!(3 > 2) && 5 == 2 );
     System.out.println(3 > 2 && !(5 == 2));
     System.out.println(!(3 > 2 && 5 == 2));


     // con ||
     System.out.println(!(false) || false);
     System.out.println(false || !(false));
     System.out.println(!(false || false));

     System.out.println(!(false) || true);
     System.out.println(false || !(true));
     System.out.println(!(false || true));

     System.out.println(!(true) || false);
     System.out.println(true || !(false));
     System.out.println(!(true || false));

     System.out.println(!(true) || true);
     System.out.println(true || !(true));
     System.out.println(!(true || true));

     System.out.println(!(3 > 2) || 5 == 2 );
     System.out.println(3 > 2 || !(5 == 2));
     System.out.println(!(3 > 2 || 5 == 2));

     // unarios: los que trabajan sobre unn solo operando

     System.out.println(b);
     System.out.println(+b);
     System.out.println(-b);
     System.out.println(++b);
     System.out.println(b);
     System.out.println(b++);
     System.out.println(--b);
     System.out.println(b--);
    }
}
