package model;

public class Sudoku {
    private int[][] tablero;
    private boolean[][] fijos;

    // Constructor: inicializa el tablero y marca las casillas fijas
    public Sudoku(int[][] inicial) {
        tablero = new int[9][9];
        fijos = new boolean[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                tablero[i][j] = inicial[i][j];
                if (inicial[i][j] != 0) fijos[i][j] = true;
            }
        }
    }

    // Muestra el tablero en formato visual
    public void mostrarTablero() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("+-------+-------+-------+");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                System.out.print(tablero[i][j] == 0 ? ". " : tablero[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    // Verifica si un movimiento es válido según las reglas del Sudoku
    public boolean esMovimientoValido(int fila, int col, int num) {
        if (fijos[fila][col] || tablero[fila][col] != 0) return false;

        // Verificar fila y columna
        for (int i = 0; i < 9; i++) {
            if (tablero[fila][i] == num || tablero[i][col] == num) return false;
        }

        // Verificar bloque 3x3
        int startRow = (fila / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[startRow + i][startCol + j] == num) return false;
            }
        }

        return true;
    }

    // Coloca un número si el movimiento es válido
    public void colocarNumero(int fila, int col, int num) {
        if (esMovimientoValido(fila, col, num)) {
            tablero[fila][col] = num;
        } else {
            System.out.println("❌ Movimiento inválido o casilla ocupada.");
        }
    }

    // Elimina un número si no es fijo
    public void eliminarNumero(int fila, int col) {
        if (fijos[fila][col]) {
            System.out.println("❌ No se puede eliminar un número fijo.");
        } else {
            tablero[fila][col] = 0;
        }
    }

    // Borra todos los números introducidos por el jugador
    public void borrarNumeros() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (!fijos[i][j]) tablero[i][j] = 0;
            }
        }
    }

    // Verifica si el tablero está completo
    public boolean estaCompleto() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (tablero[i][j] == 0) return false;
            }
        }
        return true;
    }

    // Comprueba si hay errores en el tablero
    public boolean tieneErrores() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int num = tablero[i][j];
                if (num != 0) {
                    tablero[i][j] = 0;
                    if (!esMovimientoValido(i, j, num)) {
                        tablero[i][j] = num;
                        return true;
                    }
                    tablero[i][j] = num;
                }
            }
        }
        return false;
    }
}
