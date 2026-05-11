import java.util.Scanner;

public class Salario {
    public static void main(String[] args){
        Scanner sc =new  Scanner(System.in);

        System.out.println("ingresa tu nombre");
        String nombre = sc.nextLine();

        System.out.println("Ingresa tus horas trabajadas");
       int horas = sc.nextInt();

        System.out.println("ingresa salario por hora");
          int salario = sc.nextInt();

          int pago = (horas * salario);
           Double pagoisr = pago- (pago * .10);

          if(pago>12000){
              System.out.println("usted no es clase baja");

          }
        System.out.println(nombre);
        System.out.println("salario bruto="+pago);
        System.out.println("salario ISR="+pagoisr);
    }
}