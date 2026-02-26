import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner Teclado = new Scanner(System.in);

        Libro Libro1 = new Libro("Cien Años de Soledad", "Gabriel Garcia Marquez", 5);
        Libro Libro2 = new Libro("Crimen y Castigo", "Fiódor Dostoyevski", 2);
        Libro Libro3 = new Libro("Culpa Tuya", "Mercedes Ron ", 3);
            Libro Libro4 = new Libro("IT", "Stephen King ", 10);
        Libro Libro5 = new Libro("El Principito", "Antoine de Saint-Exupéry ", 7);

        System.out.println("--------BIBLIOTECA---------");

        System.out.println("1."+ Libro1.MostrarInformacion());
        System.out.println("2."+ Libro2.MostrarInformacion());
        System.out.println("3."+ Libro3.MostrarInformacion());
        System.out.println("4."+ Libro4.MostrarInformacion());
        System.out.println("5."+ Libro5.MostrarInformacion());

        System.out.println("Seleccione un libro. ");
        int opcion = Teclado.nextInt();
        System.out.println("Seleccione la cantidad. ");
        int cantidad = Teclado.nextInt();

        boolean resultado = false;

        switch (opcion){
            case 1:
                resultado = Libro1.PrestarLibro(cantidad);
                break;
            case 2:
                resultado = Libro2.PrestarLibro(cantidad);
                break;
            case 3:
                resultado = Libro3.PrestarLibro(cantidad);
                break;
            case 4:
                resultado = Libro4.PrestarLibro(cantidad);
                break;
            case 5:
                resultado = Libro5.PrestarLibro(cantidad);
                break;
            default:
                System.out.println("Opncion invalida");

        }

        System.out.println(resultado);

    }
}