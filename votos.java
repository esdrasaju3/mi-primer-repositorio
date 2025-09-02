import java.util.Scanner;
class votos{
    public static void main(String[]args){
        Scanner entrada =new Scanner(System.in);

        String[] nombres =new String[36];
        int[] DPI =new int[36];
        String[] peliculas =new String[11];
        peliculas[0]="los ingreibles"; peliculas[1]="Kike"; peliculas[2]="Eli"; peliculas[3]="los ingreibles"; peliculas[4]="los ingreibles"; peliculas[5]="los ingreibles"; peliculas[6]="los ingreibles"; peliculas[7]="los ingreibles"; peliculas[8]="los ingreibles"; peliculas[9]="los ingreibles"; peliculas[10]="los ingreibles";

        System.out.println("hola es un gusto ");
        System.out.println("ingrese la cantoda de personas a preguntar");
        int cantidad=entrada.nextInt();

        nombres=new String[cantidad];
        DPI=new int[cantidad];

        for(int i=0;i <cantidad;i++){
            System.out.print("Ingrese el nombre ");
            String nombre2=entrada.next();
            nombres[i]=nombre2;
            System.out.print("Ingrese su DPI ");
            int DPI2=entrada.nextInt();
            DPI[i]=DPI2;
            System.out.println("Califica las pelicula :");
            for(int j= 0;j <10;j++){
                System.out.print(peliculas[j]+" ");
                int puntuacion=entrada.nextInt();
                if(puntuacion<0 && puntuacion>5){
                    System.out.println("La puntuacion es incorecta");
                }
            }
        }

    }
}