import java.util.*;

public class VideoJuego3 {
    public static void main(String[] args) {
        Random rand = new Random();

        ArrayList<ArrayList<Soldado>> tablero = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            ArrayList<Soldado> fila = new ArrayList<>();
            for (int j = 0; j < 10; j++) {
                fila.add(null);
            }
            tablero.add(fila);
        }

        ArrayList<Soldado> ejercito1 = new ArrayList<>();
        ArrayList<Soldado> ejercito2 = new ArrayList<>();
        
        int e1 = rand.nextInt(10) + 1;
        int e2 = rand.nextInt(10) + 1;

        for (int i = 0; i < e1; i++) {
            Soldado s = generarSoldado("Soldado" + i + "X1", 1, tablero, rand);
            ejercito1.add(s);
        }

        for (int i = 0; i < e2; i++) {
            Soldado s = generarSoldado("Soldado" + i + "X2", 2, tablero, rand);
            ejercito2.add(s);
        }

        mostrarTablero(tablero);

        System.out.println("\n--> EJÉRCITO 1 <--");
        mostrarDatosEjercito(ejercito1);

        System.out.println("\n--> EJÉRCITO 2 <--");
        mostrarDatosEjercito(ejercito2);

        System.out.println("\nRanking Ejercito 1 (Burbuja):");
        ordenarBurbuja(ejercito1);
        imprimirEjercito(ejercito1);

        System.out.println("\nRanking Ejercito 2 (Selección):");
        ordenarSeleccion(ejercito2);
        imprimirEjercito(ejercito2);

        int total1 = sumarVidas(ejercito1);
        int total2 = sumarVidas(ejercito2);
        System.out.println("\n--> RESULTADO FINAL <--");
        if (total1 > total2) {
            System.out.println("¡Gana el Ejército 1! (Puntos de vida totales: " + total1 + " vs " + total2 + ")");
        } else if (total2 > total1) {
            System.out.println("¡Gana el Ejército 2! (Puntos de vida totales: " + total2 + " vs " + total1 + ")");
        } else {
            System.out.println("¡Empate! Ambos ejércitos tienen " + total1 + " puntos de vida.");
        }
    }

    public static Soldado generarSoldado(String nombre, int ejercito, ArrayList<ArrayList<Soldado>> tablero, Random rand) {
        int fila = rand.nextInt(10);
        int col = rand.nextInt(10);

        while (tablero.get(fila).get(col) != null) {
            fila = rand.nextInt(10);
            col = rand.nextInt(10);
        }

        int vida = rand.nextInt(5) + 1;
        Soldado s = new Soldado(nombre, vida, fila, col, ejercito);
        tablero.get(fila).set(col, s);
        return s;
    }

    public static void mostrarTablero(ArrayList<ArrayList<Soldado>> tablero) {
        System.out.println("\n--> TABLERO <--");
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Soldado s = tablero.get(i).get(j);
                if (s == null) {
                    System.out.print(" ~ ");
                } else {
                    System.out.print("E" + s.getEjercito() + " ");
                }
            }
            System.out.println();
        }
    }

    public static void mostrarDatosEjercito(ArrayList<Soldado> ejercito) {
        imprimirEjercito(ejercito);

        Soldado maxVida = ejercito.get(0);
        for (int i = 1; i < ejercito.size(); i++) {
            if (ejercito.get(i).getVidaActual() > maxVida.getVidaActual()) {
                maxVida = ejercito.get(i);
            }
        }
        System.out.println("Soldado con mayor vida: " + maxVida);

        int suma = sumarVidas(ejercito);
        double promedio = (double) suma / ejercito.size();
        System.out.println("Promedio de vida: " + promedio);
    }

    public static int sumarVidas(ArrayList<Soldado> ejercito) {
        int suma = 0;
        for (int i = 0; i < ejercito.size(); i++) {
            suma += ejercito.get(i).getVidaActual();
        }
        return suma;
    }

    public static void imprimirEjercito(ArrayList<Soldado> ejercito) {
        for (int i = 0; i < ejercito.size(); i++) {
            System.out.println(ejercito.get(i));
        }
    }

    public static void ordenarBurbuja(ArrayList<Soldado> ejercito) {
        for (int i = 0; i < ejercito.size() - 1; i++) {
            for (int j = 0; j < ejercito.size() - 1 - i; j++) {
                if (ejercito.get(j).getVidaActual() < ejercito.get(j + 1).getVidaActual()) {
                    Soldado tmp = ejercito.get(j);
                    ejercito.set(j, ejercito.get(j + 1));
                    ejercito.set(j + 1, tmp);
                }
            }
        }
    }

    public static void ordenarSeleccion(ArrayList<Soldado> ejercito) {
        for (int i = 0; i < ejercito.size() - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < ejercito.size(); j++) {
                if (ejercito.get(j).getVidaActual() > ejercito.get(maxIdx).getVidaActual()) {
                    maxIdx = j;
                }
            }
            if (maxIdx != i) {
                Soldado tmp = ejercito.get(i);
                ejercito.set(i, ejercito.get(maxIdx));
                ejercito.set(maxIdx, tmp);
            }
        }
    }
}
