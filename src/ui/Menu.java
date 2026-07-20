package ui;

import java.util.Scanner;

public class Menu {
    private Scanner sc;

    public Menu() {
        sc = new Scanner(System.in);
    }

    // Muestra las opciones del menú y devuelve la selección del usuario
    public int mostrarOpciones() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Iniciar nueva partida");
        System.out.println("2. Colocar número");
        System.out.println("3. Eliminar número");
        System.out.println("4. Verificar partida");
        System.out.println("5. Verificar estado");
        System.out.println("6. Borrar");
        System.out.println("7. Finalizar juego");
        System.out.print("Seleccione opción: ");
        return sc.nextInt();
    }

    // Solicita un número al usuario
    public int pedirNumero(String mensaje) {
        System.out.print(mensaje);
        return sc.nextInt();
    }

    // Muestra un mensaje genérico
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
