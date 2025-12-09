import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {


        int cantidad = 0;


        while (cantidad < 5 || cantidad > 15) {
            cantidad = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese la cantidad de puntajes (entre 5 y 15):")
            );
        }


        int[] puntajes = new int[cantidad];


        for (int i = 0; i < cantidad; i++) {

            int p = -1;

            while (p < 0 || p > 100) {
                p = Integer.parseInt(
                        JOptionPane.showInputDialog("Ingrese el puntaje #" + (i + 1) + " (0 a 100):")
                );
            }

            puntajes[i] = p;
        }


        int suma = 0;
        int mayor = puntajes[0];
        int menor = puntajes[0];
        int cantMayores90 = 0;

        for (int i = 0; i < cantidad; i++) {
            int p = puntajes[i];

            suma += p;

            if (p > mayor) {
                mayor = p;
            }
            if (p < menor) {
                menor = p;
            }
            if (p >= 90) {
                cantMayores90++;
            }
        }

        double promedio = (double) suma / cantidad;


        JOptionPane.showMessageDialog(null,
                "ANÁLISIS ESTADÍSTICO\n\n" +
                        "Puntaje más alto: " + mayor + "\n" +
                        "Puntaje más bajo: " + menor + "\n" +
                        "Promedio general: " + promedio + "\n" +
                        "Cantidad de puntajes >= 90: " + cantMayores90
        );

  -----------------------------

        int opcion = 0;

        while (opcion != 4) {

            String menu = "MENÚ PRINCIPAL\n\n"
                    + "1. Ver todos los puntajes\n"
                    + "2. Ver puntajes aprobados (>= 60)\n"
                    + "3. Ver puntajes reprobados (< 60)\n"
                    + "4. Salir\n\n"
                    + "Seleccione una opción:";

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            if (opcion == 1) {

                String lista = "TODOS LOS PUNTAJES:\n";
                for (int i = 0; i < cantidad; i++) {
                    lista += puntajes[i] + "\n";
                }
                JOptionPane.showMessageDialog(null, lista);

            } else if (opcion == 2) {

                String lista = "PUNTAJES APROBADOS (>= 60):\n";
                for (int i = 0; i < cantidad; i++) {
                    if (puntajes[i] >= 60) {
                        lista += puntajes[i] + "\n";
                    }
                }
                JOptionPane.showMessageDialog(null, lista);

            } else if (opcion == 3) {

                String lista = "PUNTAJES REPROBADOS (< 60):\n";
                for (int i = 0; i < cantidad; i++) {
                    if (puntajes[i] < 60) {
                        lista += puntajes[i] + "\n";
                    }
                }
                JOptionPane.showMessageDialog(null, lista);

            } else if (opcion == 4) {

                JOptionPane.showMessageDialog(null, "Saliendo del sistema...");

            } else {

                JOptionPane.showMessageDialog(null, "Opción inválida. Intente otra vez.");
            }
        }
    }
}
