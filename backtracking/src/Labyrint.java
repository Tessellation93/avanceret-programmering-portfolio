public class Labyrint {

    static final int N = 6;

    static int[][] labyrint = {
            {1, 0, 1, 1, 1, 0},
            {1, 1, 1, 0, 1, 0},
            {0, 0, 1, 0, 1, 1},
            {0, 1, 1, 1, 0, 1},
            {0, 1, 0, 0, 0, 1},
            {0, 1, 1, 1, 1, 1}
    };

    static int[][] sti = new int[N][N];
    static int dybde = 0;
    static int kald = 0;
    static int blindgyder = 0;

    static boolean findVej(int række, int kolonne, String retning) {
        kald++;

        if (række < 0 || række >= N || kolonne < 0 || kolonne >= N) {
            return false;
        }
        if (labyrint[række][kolonne] == 0) {
            return false;
        }
        if (sti[række][kolonne] == 1) {
            return false;
        }

        String indrykning = "  ".repeat(dybde);
        System.out.println(indrykning + retning + " til (" + række + "," + kolonne + ")");
        sti[række][kolonne] = 1;

        if (række == N - 1 && kolonne == N - 1) {
            System.out.println(indrykning + "målet er nået");
            return true;
        }

        dybde++;
        boolean fundet = false;
        if (findVej(række + 1, kolonne, "ned")) {
            fundet = true;
        } else if (findVej(række, kolonne + 1, "højre")) {
            fundet = true;
        } else if (findVej(række - 1, kolonne, "op")) {
            fundet = true;
        } else if (findVej(række, kolonne - 1, "venstre")) {
            fundet = true;
        }
        dybde--;

        if (fundet) {
            return true;
        }

        blindgyder++;
        System.out.println(indrykning + "blindgyde ved (" + række + "," + kolonne + "), fortryder");
        sti[række][kolonne] = 0;
        return false;
    }

    static void printSti() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(sti[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void printLabyrintMedVej() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (sti[i][j] == 1) {
                    System.out.print("* ");
                } else if (labyrint[i][j] == 0) {
                    System.out.print("# ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        if (findVej(0, 0, "start")) {
            System.out.println();
            System.out.println("Sti:");
            printSti();
            System.out.println();
            System.out.println("Labyrint med vej (# mur, * vej, . ubrugt):");
            printLabyrintMedVej();
            System.out.println();
            System.out.println("kald af findVej: " + kald + ", blindgyder: " + blindgyder);
        } else {
            System.out.println("Ingen løsning fundet.");
        }
    }
}
