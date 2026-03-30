/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estudiantes;
import java.util.ArrayList;
import java.util.Scanner;

public class Estudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n1. Agregar estudiante");
            System.out.println("2. Mostrar lista");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    lista.add(nombre);
                    break;

                case 2:
                    System.out.println("Lista: " + lista);
                    break;

                case 3:
                    System.out.print("Buscar: ");
                    String buscar = sc.nextLine();
                    if (lista.contains(buscar)) {
                        System.out.println("Si existe");
                    } else {
                        System.out.println("No existe");
                    }
                    break;

                case 4:
                    System.out.print("Eliminar: ");
                    String eliminar = sc.nextLine();
                    lista.remove(eliminar);
                    break;
            }

        } while (opcion != 5);

        sc.close();
    }
}

