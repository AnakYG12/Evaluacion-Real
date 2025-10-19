import java.util.Scanner;

public class Princesa extends PersonajeReal {
    //  Atributos propios 
    private String especialidadBachillerato;
    private double promedio;
    private String habilidadArtistica;
    private int actividadSocial; // MEDIDO EN PORCENTAJE
    Scanner entrada = new Scanner(System.in);

    // Constructor que llama al constructor de la clase padre
    public Princesa(String name, String reino, int age, boolean mayorEdad, String especialidadBachillerato,double promedio,String habilidadArtistica,int actividadSocial) {
        super(name, reino, age, mayorEdad);
        this.especialidadBachillerato = especialidadBachillerato;
        this.promedio = promedio;
        this.habilidadArtistica = habilidadArtistica;
        this.actividadSocial = actividadSocial;
       
    }

    //METODOS ACCESORES

    public String getEspecialidadBachillerato() {
        return especialidadBachillerato;
    }

    public void setEspecialidadBachillerato(String especialidadBachillerato) {
        this.especialidadBachillerato = especialidadBachillerato;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String getHabilidadArtistica() {
        return habilidadArtistica;
    }

    public void setHabilidadArtistica(String habilidadArtistica) {
        this.habilidadArtistica = habilidadArtistica;
    }

    public int getActividadSocial() {
        return actividadSocial;
    }

    public void setActividadSocial(int actividadSocial) {
        this.actividadSocial = actividadSocial;
    }
    public void escojerArte(){

    System.out.println("Seleccione el arte que parctica:");
    System.out.println("1. Danza");
    System.out.println("2. Canto ");
    System.out.println("3. Pintura");
    System.out.print("Escoja: ");
    int op = entrada.nextInt();
    
     switch (op) {
        case 1:
            setHabilidadArtistica("Danza");
            break;
        case 2:
            setHabilidadArtistica("Canto");
            break;
        case 3: 
            setHabilidadArtistica("Pintura");
            break;
     
        default:
        System.out.println("OPCION INVALIDA...");
          
     }

} 

    public void escojerBachillerato(){
    System.out.println("Seleccione su especialidad de Bachillerato:");
    System.out.println("1. Ciencias");
    System.out.println("2. Humanidades ");
    System.out.println("3. Economia ");
    System.out.print("Escoja: ");
    int op = entrada.nextInt();
    
     switch (op) {
        case 1:
            setEspecialidadBachillerato("Ciencias");
            break;
        case 2:
            setEspecialidadBachillerato("Humanidades");
            break;
        case 3: 
            setEspecialidadBachillerato("Economia");
            break;
     
        default:
        System.out.println("OPCION INVALIDA...");
          
     }
    }
    public void ingresarDatosPrincesa() {


    System.out.println("===============================================");
    System.out.println("   REGISTRO DE PRINCESA EN LA ESCUELA REAL     ");
    System.out.println("===============================================");
    super.obtenerDatosGenerales();

    escojerBachillerato();

    System.out.print("Promedio Académico sobre 20: ");
    setPromedio(entrada.nextDouble());
    entrada.nextLine(); // 

    escojerArte();

    System.out.print("Nivel de Actividad Social : ");
    setActividadSocial(entrada.nextInt());
    entrada.nextLine(); //
    System.out.println("\n Registro de la princesa completado exitosamente.\n");
}




    public void mostrarDesempeño() {
    System.out.println("\n===============================================");
    System.out.println("   INFORME DE DESEMPEÑO DE LA PRINCESA " + getName().toUpperCase());
    System.out.println("===============================================");
    System.out.println("Reino: " + getReino());
    System.out.println("Especialidad: " + getEspecialidadBachillerato());
    System.out.println("Promedio académico: " + getPromedio());
    System.out.println("Habilidad artística: " + getHabilidadArtistica());
    System.out.println("Participación social: " + getActividadSocial() + "%");
    System.out.println("Edad: " + getAge() + " años");
    System.out.println("-----------------------------------------------");

if (getMayorEdad()) {

        //CIENCIAS
        if (getEspecialidadBachillerato().equals("Ciencias") && getPromedio() >= 17 && getActividadSocial() >= 70) {
            System.out.println(getName() + ", eres una princesa lista para su capacitacion.");
            System.out.println("Tu excelencia académica y tu habilidad social te serviran mucho paratu reino " + getReino() + " y sus relaciones .");
            System.out.println("Tu formacion artistica en " + getHabilidadArtistica() + " te hace diferente. BIENVENIDA");

        } else if (getEspecialidadBachillerato().equals("Ciencias") && getPromedio() >= 14 && getActividadSocial() >= 50) {
            System.out.println( getName() + ",tu promedio de "+getPromedio()+ " en ciencias es muy promedio, pero puedes mejorarlo ");
            System.out.println("Tu "+getActividadSocial()+" % de participacion social te ayuda bastante. BIENVENIDA........");
        }

        //HUMANIDADES
        else if (getEspecialidadBachillerato().equals("Humanidades") && getPromedio() >= 15 && getActividadSocial() >= 70) {
            System.out.println(getName()+" como estudiante de Humanidades, tus habilidades en " + getHabilidadArtistica() + " reflejan un gran liderazgo cultural con tu reino."+getReino());
            System.out.println("Eres una princesa ideal para representar a "+getReino()+ ", en eventos diplomáticos, estas lista par tu capacitacion final. BIENVENIDA.....");

        } else if (getEspecialidadBachillerato().equals("Humanidades") && getPromedio() >= 13 && getActividadSocial() >= 50) {
            System.out.println(getName() + ", tienes buenas cualidades humanas y artísticas.");
            System.out.println("Con más esfuerzo académico, podrías convertirte en una embajadora de la educación real. ");
        }

        //ECONOMIA
        else if (getEspecialidadBachillerato().equals("Economia") && getPromedio() >= 16 && getActividadSocial() >= 60) {
            System.out.println( getName() + ", tu capacidad analítica y visión estratégica destacan en Economía.");
            System.out.println("Tu participación social de " + getActividadSocial() + "% demuestra compromiso con el progreso del reino.");
            System.out.println("Tu talento será clave para el desarrollo financiero de " + getReino() );
        } else if (getEspecialidadBachillerato().equals("Economia") && getPromedio() >= 13 && getActividadSocial() >= 40) {
            System.out.println( getName() + ", tu esfuerzo es muy promedio, tienes que mejorar tu promedio de "+getPromedio()+" y tu participacion social para fortalecer tus habilidades de liderazgo. Te esperamos el proximo periodo....");
        }

        else {
            System.out.println( getName() + ", tus resultados no cumplen con los requisitos para la capacitación para tu puesto.");
            System.out.println("Tu promedio y participación son muy bajos para continuar con tu inscripccion. Te esperamos el proximo periodo......");
        }

    } else {
        System.out.println( getName() + ", aún eres menor de edad. Tienes mucho tiempo para aprender.");
        System.out.println("Sigue practicando " + getHabilidadArtistica() + " y mejorando tus notas academicas.");
    }

    System.out.println("===============================================\n");
}
}

