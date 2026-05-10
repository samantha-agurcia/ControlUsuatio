import java.util.Scanner;

public class ControlPersona {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {

            System.out.println("----- Usuario " + i + " -----");

            System.out.print("Ingrese el nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese la edad: ");
            int edad = scanner.nextInt();

            String tipoEdad;
            if (edad >= 18) {
                tipoEdad = "Mayor de edad";
            } else {
                tipoEdad = "Menor de edad";
            }

            int calificacion;
            do {
                System.out.print("Ingrese la calificacion (0 - 100): ");
                calificacion = scanner.nextInt();

                if (calificacion < 0 || calificacion > 100) {
                    System.out.println("¡Datos denegados!: La calificacion debe ser entre 0 y 100. Intente de nuevo");
                }

            } while (calificacion < 0 || calificacion > 100);

            String resultado;
            if (calificacion >= 90) {
                resultado = "Estado: Excelente";
            } else if (calificacion >= 80) {
                resultado = "Estado: Muy bueno";
            } else if (calificacion >= 70) {
                resultado = "Estado: Bueno";
            } else if (calificacion >= 60) {
                resultado = "Estado: Regular";
            } else {
                resultado = "Estado: Reprobado";
            }

            System.out.println("\nResumen del usuario:");
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad + " - " + tipoEdad);
            System.out.println("Calificación: " + calificacion + " - " + resultado);
            System.out.println();

            scanner.nextLine();
        }

        scanner.close();
    }
}