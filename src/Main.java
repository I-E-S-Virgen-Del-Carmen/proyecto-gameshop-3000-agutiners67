import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Juego miJuego = new Juego();
        Cliente miCliente = new Cliente();
        int opcion;

        do {
             System.out.println("\n--- MENÚ DE GESTIÓN ---");
             System.out.println("1. Configurar Juego");
             System.out.println("2. Configurar Cliente");
             System.out.println("3. Mostrar Información");
             System.out.println("4. Alquilar Juego"); // ← Nueva opción
             System.out.println("5. Salir");
             System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer tras leer un número

            switch (opcion) {
                case 1:
                    System.out.print("Título del juego: ");
                    miJuego.setTitulo(sc.nextLine());
                    System.out.print("Género: ");
                    miJuego.setGenero(sc.nextLine());
                    System.out.print("Precio: ");
                    miJuego.setPrecio(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Nombre del cliente: ");
                    miCliente.setNombre(sc.nextLine());
                    System.out.print("ID: ");
                    miCliente.setId(sc.nextInt());
                    System.out.print("Saldo inicial: ");
                    miCliente.setSaldo(sc.nextDouble());
                    break;

                case 3:
                    System.out.println("\n--- DATOS ACTUALES ---");
                    System.out.println("Juego: " + miJuego.getTitulo() + " (" + miJuego.getGenero() + ") - $" + miJuego.getPrecio());
                    System.out.println("Cliente: " + miCliente.getNombre() + " (ID: " + miCliente.getId() + ") - Saldo: $" + miCliente.getSaldo());
                    break;
                 
                 
                 case 4:
                      
                      if (miJuego.getTitulo() == null || miJuego.getTitulo().isEmpty()) {
                           System.out.println("Primero debe configurar un juego.");
                      } else if (miCliente.getNombre() == null || miCliente.getNombre().isEmpty()) {
                           System.out.println("Primero debe configurar un cliente.");
                      } else if (miCliente.getSaldo() >= miJuego.getPrecio()) {
                           System.out.println(miCliente.getNombre() + " alquiló " + miJuego.getTitulo());
                      } else {
                           System.out.println("Saldo insuficiente para alquilar " + miJuego.getTitulo());
                      }
                      break;
                 
                 case 5:
                      System.out.println("Saliendo del programa...");
                      break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close(); // Cerrar el scanner al finalizar
         
         //Sistema de alquiler
         if (miCliente.getSaldo()>miJuego.getPrecio()) {
              System.out.println(miCliente.getNombre() + " alquiló " + miJuego.getTitulo());
         } else {
              System.out.println("Saldo insuficiente.");
         }
    }
    
}
