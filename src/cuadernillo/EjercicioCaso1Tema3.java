package cuadernillo;

public class EjercicioCaso1Tema3 {
    public static void main(String[] args) {
        String[] calificaciones = {"muy deficiente", "deficiente", "aprobado", "bien", "notable", "sobresaliente"};
        String[] asignaturas = {"historia del arte", "pintura", "danza", "teatro"};
        double[][] notas = {
                {8, 6, 9},
                {8.25, 4.5, 9.25},
                {7.5, 6, 10},
                {7, 5, 6.25},

        };
        double[] medias = new double[4];
        for (int i = 0; i < notas.length; i++) {

            double suma = 0;
            for (int j = 0; j < notas[i].length; j++) {

                suma += notas[i][j];
            }
            medias[i] = suma / notas[i].length;
            System.out.println(asignaturas[i] + ": " + medias[i]);
        }
        String[] cfinal = new String[medias.length];  // 4 huecos, uno por asignatura (vacíos de momento)
        int cont = 0;                                 // qué asignatura toca; empieza en la 0
        for (double media : medias) {                 // para cada `media` de `medias` (una vuelta por asignatura)
            if (media < 3) {                          // ¿menos de 3?
                cfinal[cont] = calificaciones[0];     //   sí → "muy deficiente"
            } else if (media < 5) {                   // si no, ¿menos de 5?
                cfinal[cont] = calificaciones[1];     //   sí → "deficiente"
            } else if (media < 6) {                   // si no, ¿menos de 6? (el 5 y sus decimales)
                cfinal[cont] = calificaciones[2];     //   sí → "aprobado"
            } else if (media < 7) {                   // si no, ¿menos de 7?
                cfinal[cont] = calificaciones[3];     //   sí → "bien"
            } else if (media < 9) {                   // si no, ¿menos de 9?
                cfinal[cont] = calificaciones[4];     //   sí → "notable"
            } else {                                  // si no: 9 o más
                cfinal[cont] = calificaciones[5];     //   → "sobresaliente"
            }
            // el + une textos: nombre, ": ", calificación, " (", media y ")"
            System.out.println(asignaturas[cont] + ": " + cfinal[cont] + " (" + media + ")");
            cont++;                                   // pasa a la siguiente asignatura 
        }
            }
        }




