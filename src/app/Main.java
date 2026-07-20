package app;

import model.Sudoku;
import ui.Menu;

import static java.awt.SystemColor.menu;

public class Main {
    public static void main(String[] args) {
        // Tablero inicial (se puede hacer modificaciones desde args)
        int[][] inicial = {
                {9,5,8,0,7,0,0,2,0},
                {0,0,0,2,5,6,0,4,0},
                {0,0,6,0,0,0,5,1,7},
                {6,0,0,3,7,8,0,0,0},
                {7,8,4,0,0,0,9,3,2},
                {0,0,0,4,2,9,0,0,8},
                {4,9,2,0,0,0,1,0,0},
                {0,6,0,5,8,1,0,0,0},
                {0,1,0,0,0,0,7,6,3}
        };

        Sudoku sudoku = new Sudoku(inicial);
        Menu menu = new Menu();
        boolean iniciado = false;

        while (true){
            int opcion = menu.mostrarOpciones();

            switch (opcion) {
                case 1 -> {
                    iniciado = true;
                    sudoku.mostrarTablero();
                }
                case 2 -> {
                    if (!iniciado) {
                        menu.mostrarMensaje("❌ La partida no ha iniciado.");
                        break;
                    }
                    int f = menu.pedirNumero("Fila (0-8): ");
                    int c = menu.pedirNumero("Columna (0-8): ");
                    int n = menu.pedirNumero("Número (1-9): ");
                    sudoku.colocarNumero(f, c, n);
                }
                case 3 -> {
                    int f = menu.pedirNumero("Fila (0-8): ");
                    int c = menu.pedirNumero("Columna (0-8): ");
                    sudoku.eliminarNumero(f, c);
                }
                case 4 -> sudoku.mostrarTablero();
                case 5 -> {
                    if (!iniciado) menu.mostrarMensaje("Estado: No iniciado ✅");
                    else if (sudoku.estaCompleto() && !sudoku.tieneErrores())
                        menu.mostrarMensaje("Estado: Completo y correcto 🎉");
                    else if (sudoku.tieneErrores())
                        menu.mostrarMensaje("Estado: Con errores ❌");
                    else
                        menu.mostrarMensaje("Estado: Incompleto ⏳");
                }
                case 6 -> sudoku.borrarNumeros();
                case 7 -> {
                    if (sudoku.estaCompleto() && !sudoku.tieneErrores()) {
                        menu.mostrarMensaje("🎉 ¡Juego finalizado correctamente!");
                        return;
                    } else {
                        menu.mostrarMensaje("❌ Completar todo espacio correctamente.");
                    }
                }
                default -> menu.mostrarMensaje("Opción inválida.");
            }
        }
    }
}