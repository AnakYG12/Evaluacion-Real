import java.util.Scanner;

public abstract class PersonajeReal {
    private String name;
    private String reino;    //Utizacion de la palabra reservada abstract que nos indica que es la clase padre
    private int age;
    private boolean mayorEdad;

//CONSTRUCTOR PARAMETRIZADO

public PersonajeReal(String name, String reino, int age, boolean mayorEdad){
this.name = name;
this.reino = reino;
this.age = age;
this.mayorEdad = mayorEdad;
 }
 //METODOS ACCESORES 

    public String getName() { 
        return name;
    }
    public void setName(String name) { 
        this.name = name;
    }
    public String getReino(){
        return reino;
    }
    public void setReino(String reino){
        this.reino = reino;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public boolean getMayorEdad(){
        return mayorEdad;
    }
    public void actualizarMayorEdad() {
    if (age >= 18) {
        this.mayorEdad = true;
    } else {
        this.mayorEdad = false;
    }
}

 public void obtenerDatosGenerales(){
    Scanner entrada = new Scanner(System.in);

    System.out.print("Ingrese el nombre: ");
    setName(entrada.nextLine());

    System.out.print("Ingrese el reino: ");
    setReino(entrada.nextLine());

    System.out.print("Ingrese la edad: ");
    setAge(entrada.nextInt()); 
    actualizarMayorEdad();
 
    entrada.nextLine(); 
 }



}
