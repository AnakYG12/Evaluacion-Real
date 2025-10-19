import java.util.Scanner;

public class EscuelaReal {
    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);
     Princesa princess = new Princesa("", "", 0, false, "", 0, "", 0);
     Principe prince = new Principe();
     int op ;

do{
     System.out.println("-----------REGISTRO DE PRINCIPES Y PRINCESAS--------");
     System.out.println("1. Principe ");
     System.out.println("2. Princesa ");
     System.out.println("3.Salir del sistema de evaluacion ");
     System.out.print("Escoja: ");
    op = entrada.nextInt();
     
switch (op) {
    case 1:
    prince.ingresarDatosPrincipe();
    prince.evaluarDesempenioPrincipe();
        
        break;
    case 2: 
        princess.ingresarDatosPrincesa();
        princess.mostrarDesempeño();
        break;
    case 3: 
    System.out.println("Saliendo del programa........");
    break;
    default:
    System.out.println("--OPCION INVALIDA--");
}
}while (op!=3);
entrada.close();
}
 }
    

