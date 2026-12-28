import java.math.BigInteger;

/** Adapts the exact atom counts to the original chembal solver. */
final class BalanceoChembal {
    private BalanceoChembal() {}

    // A null result asks Reaccion to solve the full matrix with exact arithmetic.
    static BigInteger[] intentar(BigInteger[][] matriz, int n) {
        if (matriz.length < n - 1) return null;
        int[] columnas = new int[n];
        int[] filas = new int[n - 1];
        boolean[] conocidas = new boolean[n];
        // Fix the scale with the first reactant. Each selected row must determine
        // one more coefficient from known ones, proving uniqueness up to scale.
        columnas[n - 1] = 0;
        conocidas[0] = true;
        for (int i = n - 2; i >= 0; i--) {
            int nueva = -1;
            for (int r = 0; r < matriz.length && nueva < 0; r++) {
                nueva = unicaDesconocida(matriz[r], conocidas);
                if (nueva >= 0) filas[i] = r;
            }
            if (nueva < 0) return null;
            columnas[i] = nueva;
            conocidas[nueva] = true;
        }

        // Reverse discovery order gives chembal an upper triangular system.
        // Its diagonal pivots are nonzero atom counts, unaffected by roundoff.
        double[][] sistema = new double[n - 1][n];
        BigInteger cota = BigInteger.ONE;
        for (int i = 0; i < filas.length; i++) {
            BigInteger norma = BigInteger.ZERO;
            for (int j = i; j < n; j++) {
                BigInteger cuenta = matriz[filas[i]][columnas[j]];
                norma = norma.add(cuenta.abs());
                sistema[i][j] = cuenta.doubleValue();
            }
            // The product of row norms bounds every determinant-sized integer
            // chembal can generate. Leave a bit of headroom for its int conversion.
            cota = cota.multiply(norma);
            if (cota.bitLength() > 30) return null;
        }

        int[][] base = MatrixOps.solveDependentSystem(sistema);
        if (base.length != n || base[0].length != 1) return null;
        BigInteger[] coef = new BigInteger[n];
        BigInteger signo = BigInteger.valueOf(Integer.signum(base[n - 1][0]));
        BigInteger divisor = BigInteger.ZERO;
        for (int i = 0; i < n; i++) {
            BigInteger valor = BigInteger.valueOf(base[i][0]).multiply(signo);
            if (valor.signum() <= 0) return null;
            coef[columnas[i]] = valor;
            divisor = divisor.gcd(valor);
        }
        for (int i = 0; i < n; i++) coef[i] = coef[i].divide(divisor);

        // Check every original element, including rows omitted from the subsystem.
        for (BigInteger[] fila : matriz) {
            BigInteger suma = BigInteger.ZERO;
            for (int j = 0; j < n; j++) suma = suma.add(fila[j].multiply(coef[j]));
            if (suma.signum() != 0) return null;
        }
        return coef;
    }

    private static int unicaDesconocida(BigInteger[] fila, boolean[] conocidas) {
        int columna = -1;
        for (int j = 0; j < fila.length; j++) {
            if (conocidas[j] || fila[j].signum() == 0) continue;
            if (columna >= 0) return -1;
            columna = j;
        }
        return columna;
    }
}
