import java.util.Scanner;

public class Principe extends PersonajeReal {
    private String areaEntreno;
    private int levelLiderazgo;
    private String desempenioFisio;
    Scanner entrada = new Scanner(System.in);
    
    //CONSTRUCTOR POR DEFECTO

     public Principe(){
        super("","",0,false);
        this.areaEntreno = "";
        this.levelLiderazgo = 0;
        this.desempenioFisio = "";
     }

//METODOS ACCESORES

public void setAreaEntreno( String areaEntreno){
this.areaEntreno = areaEntreno;
}

public String getAreaEntreno(){
    return areaEntreno;
}
public void setLevelLiderazgo(int levelLiderazgo){
    this.levelLiderazgo = levelLiderazgo;
}
public int getLevelLiderazgo(){
    return levelLiderazgo;
}

public void setDesempenioFisico(String desempenioFisico){
    this.desempenioFisio =desempenioFisico;
}
public String getDesempenioFisico(){
    return desempenioFisio;
}

//METODOS PROPIOS DE LA CLASE PRINCIPE

public void seleccionaAreaEntreno(){

    System.out.println("Seleccione el area de entrenamiento:");
    System.out.println("1. Diplomacia");
    System.out.println("2. Estrategia Militar");
    System.out.println("3. Caballeria");
    System.out.print("Escoja: ");
    int op = entrada.nextInt();
    
     switch (op) {
        case 1:
            setAreaEntreno("Diplomacia");
            break;
        case 2:
            setAreaEntreno("Estrategia Militar");
            break;
        case 3: 
            setAreaEntreno("Caballeria");
            break;
     
        default:
        System.out.println("OPCION INVALIDA...");
          
     }
}

public void seleccioneDesempenio(){
    System.out.println("Seleccione su desempeño fisco:");
    System.out.println("1. Esgrima");
    System.out.println("2. Natacion");
    System.out.println("3. Atletismo");
    System.out.print("Escoja: ");
    int op = entrada.nextInt();
    
     switch (op) {
        case 1:
            setDesempenioFisico("Esgrima");
            break;
        case 2:
            setDesempenioFisico("Natacion Militar");
            break;
        case 3: 
            setDesempenioFisico("Atletismo");
            break; 
        default:
        System.out.println("OPCION INVALIDA...");     
     }
} 

public void ingresarDatosPrincipe(){
        System.out.println("===============================================");
        System.out.println("   REGISTRO DEL PRÍNCIPE EN LA ESCUELA REAL    ");
        System.out.println("===============================================");
super.obtenerDatosGenerales();
seleccionaAreaEntreno();
System.out.print("Ingrese su nivel de liderazgo: ");
setLevelLiderazgo(entrada.nextInt());
seleccioneDesempenio();

    }

public void evaluarDesempenioPrincipe() {
    System.out.println("\n=== Evaluación del Príncipe " + getName() + " ===");
    System.out.println("Reino: " + getReino());
    System.out.println("Edad: " + getAge() + (getMayorEdad() ? " (Mayor de edad)" : " (Menor de edad)"));
    System.out.println("Área de entrenamiento: " + getAreaEntreno());
    System.out.println("Nivel de liderazgo: " + getLevelLiderazgo() + "%");
    System.out.println("Desempeño físico: " + getDesempenioFisico());
    System.out.println("-----------------------------------------------");

 if (!getMayorEdad()) {
        System.out.println(getName() + " no eres mayor de edad para el ingreso a la capacitación en el reino de " + getReino());
        return; // Sale del método si es menor de edad
    }

    switch (getAreaEntreno()) {
        //DIPLOMACIA
        case "Diplomacia":
            if (getLevelLiderazgo() >= 80) {
                System.out.println("Excelente " + getName() + "! Eres un príncipe destacado en Diplomacia.");
                System.out.println("Tus habilidades de liderazgo y negociación fortalecerán tu reino.");
            } else if (getLevelLiderazgo() >= 60) {
                System.out.println("Buen esfuerzo " + getName() + ". Tu liderazgo en Diplomacia puede mejorar más.");
            } else {
                System.out.println("Necesitas mejorar ese "+getLevelLiderazgo()+" % liderazgo para tus habilidades diplomáticas para  tu reino. Te esperamos el proximo periodo......");
            }
            break;

        //ESTRATEGIA MILITAR

        case "Estrategia Militar":
            if (getLevelLiderazgo() >= 80) {
                System.out.println("Excelente " + getName() + "! Eres un príncipe destacado en Estrategia Militar.");
                System.out.println("Tu liderazgo y desempeño físico son clave para la defensa del reino.");
            } else if (getLevelLiderazgo() >= 60) {
                System.out.println("Buen esfuerzo " + getName() + ". Aumenta tu liderazgo y fuerza física para la estrategia militar.");
            } else {
                System.out.println("Necesitas mejorar tu desempeño fisico y liderazgo para sobresalir en Estrategia Militar, podras tomara clases de natacion u otro deporte que te exiga mas que el "+getDesempenioFisico()+". BIENVENIDO ");
            }
            break;

            //CABALLERIA

        case "Caballeria":
            if (getLevelLiderazgo() >= 70) {
                System.out.println(getName() + "! Eres un príncipe que esta listo para un puesto tan exigente como "+getAreaEntreno());
                System.out.println("Tu destreza física y liderazgo te ayudaran como lider del reino "+getReino()+ ". Te encuentras listo para tu capacitacion final, BIENVENIDO....");
            } else if (getLevelLiderazgo() >= 50) {
                System.out.println("Buen esfuerzo " + getName() + ". Trabaja en tu destreza física y liderazgo para la Caballería.");
            } else {
                System.out.println("Necesitas entrenar más en habilidades físicas y liderazgo para la Caballería, puedes aumentar tus capacidades y conocimientos paar ese puesto tan eixgenete, te esperamos el proximo periodo......");
            }
            break;

        default:
            System.out.println("Área de entrenamiento no reconocida.");
    }
}

}



    
