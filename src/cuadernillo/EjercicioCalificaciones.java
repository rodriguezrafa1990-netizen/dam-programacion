package cuadernillo;

import java.util.Locale;
import java.util.Scanner;

public class EjercicioCalificaciones {

    // ===== VARIABLES GLOBALES (static, fuera del main) =====
    // Las puede usar cualquier método de la clase.

    static String[] calif = {"Muy deficiente", "Deficiente", "Aprobado",
            "Bien", "Notable", "Sobresaliente"};

    // CASO 1: añadimos "Actitud" -> 5 materias
    static String[] materias = {"Historia del arte", "Pintura", "Danza",
            "Teatro", "Actitud"};

    // Notas: una fila por materia y una columna por trimestre (5 x 3).
    // La fila de Actitud empieza a 0: la rellena el profesor al ejecutar.
    static double[][] notas = {
            {9, 10, 9},          // Historia del arte
            {8.25, 4.5, 5.25},   // Pintura
            {7.5, 6, 10},        // Danza
            {2, 4.25, 6.25},     // Teatro
            {0, 0, 0}            // Actitud
    };

    // CASO 3: medias y califFinal salen del main y pasan a ser globales,
    // porque ahora las usan calcMedias() y asigCalif().
    // Si siguieran dentro del main, esos métodos no podrían verlas.
    static double[] medias = new double[materias.length];
    static String[] califFinal = new String[materias.length];

    // Teclado. Locale.US: los decimales se escriben con punto (7.5)
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    // ===== MÉTODO PRINCIPAL =====
    // Ahora solo organiza: pide las notas, llama a los métodos y muestra el resultado.
    public static void main(String[] args) {

        // CASO 2: cada nota pasa por pedirNota, que no deja meter nada fuera de 0-10.
        // Actitud es la fila 4 (la 5ª, porque se empieza a contar en 0).
        System.out.println("NOTAS DE ACTITUD");
        System.out.println("================");
        notas[4][0] = pedirNota("Primer");
        notas[4][1] = pedirNota("Segundo");
        notas[4][2] = pedirNota("Tercer");

        // CASO 3: el cálculo y la asignación ya no están aquí: se llaman
        calcMedias();
        asigCalif();

        System.out.println();
        System.out.println("CALIFICACIONES FINALES");
        System.out.println("======================");
        for (int i = 0; i < materias.length; i++) {
            System.out.println(materias[i] + ": " + califFinal[i]
                    + " (" + String.format("%.2f", medias[i]) + ")");
        }
    }

    // ===== CASO 2 =====
    // Recibe el nombre del trimestre ("Primer"...) y DEVUELVE una nota válida (double).
    static double pedirNota(String trimestre) {
        System.out.print(trimestre + " trimestre: ");
        double nota = sc.nextDouble();
        // while y no if: la sigue pidiendo hasta que esté entre 0 y 10.
        // || significa "o": entra si es menor que 0 O mayor que 10.
        while (nota < 0 || nota > 10) {
            System.out.print("Error: tiene que estar entre 0 y 10. Vuelve a escribirla: ");
            nota = sc.nextDouble();
        }
        return nota; // devuelve la nota al main
    }

    // ===== CASO 3 =====
    // void = no devuelve nada: solo rellena el array global medias.
    static void calcMedias() {
        for (int fila = 0; fila < materias.length; fila++) {
            medias[fila] = (notas[fila][0] + notas[fila][1] + notas[fila][2]) / 3;
        }
    }

    // void: rellena el array global califFinal según el baremo del enunciado
    // (< 3, < 5, solo un 5 exacto es Aprobado, < 7, < 9, resto).
    static void asigCalif() {
        for (int i = 0; i < materias.length; i++) {
            if (medias[i] < 3) {
                califFinal[i] = calif[0];
            } else if (medias[i] < 5) {
                califFinal[i] = calif[1];
            } else if (medias[i] == 5) {
                califFinal[i] = calif[2];
            } else if (medias[i] < 7) {
                califFinal[i] = calif[3];
            } else if (medias[i] < 9) {
                califFinal[i] = calif[4];
            } else {
                califFinal[i] = calif[5];
            }
        }
    }
}