import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Balances a molecular equation by conserving each element on the specified sides. */
public final class Reaccion {
    public enum Motor { MATRIXOPS, BIGINTEGER }

    private final String resultado;
    private final Motor motorUtilizado;

    public Reaccion(String entrada) {
        this(entrada, Motor.MATRIXOPS);
    }

    public Reaccion(String entrada, Motor motor) {
        java.util.Objects.requireNonNull(motor, "motor");
        String[] lados = entrada.replaceAll("\\s+", "").split("->|=", -1);
        if (lados.length != 2) throw new IllegalArgumentException("Usa un solo signo = o ->.");
        String[] izquierda = lados[0].split("\\+", -1);
        String[] derecha = lados[1].split("\\+", -1);
        List<String> compuestos = new ArrayList<>();
        Map<String, BigInteger[]> filas = new LinkedHashMap<>();
        int total = izquierda.length + derecha.length;
        for (String[] lado : new String[][] {izquierda, derecha}) {
            for (String termino : lado) {
                // Recompute coefficients even if the user supplies a partially balanced equation.
                String formula = termino.replaceFirst("^[1-9][0-9]*", "");
                int columna = compuestos.size();
                compuestos.add(formula);
                for (Map.Entry<String, BigInteger> atomo : new Formula(formula).contar().entrySet()) {
                    BigInteger[] fila = filas.computeIfAbsent(atomo.getKey(), k -> {
                        BigInteger[] nueva = new BigInteger[total];
                        java.util.Arrays.fill(nueva, BigInteger.ZERO);
                        return nueva;
                    });
                    fila[columna] = lado == izquierda ? atomo.getValue() : atomo.getValue().negate();
                }
            }
        }
        BigInteger[][] matriz = filas.values().toArray(new BigInteger[0][]);
        BigInteger[] coef = motor == Motor.MATRIXOPS ? BalanceoChembal.intentar(matriz, total) : null;
        if (coef == null) {
            coef = resolverExacto(matriz, total);
            motorUtilizado = Motor.BIGINTEGER;
        } else {
            motorUtilizado = Motor.MATRIXOPS;
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < total; i++) {
            if (i == izquierda.length) texto.append(" = ");
            else if (i > 0) texto.append(" + ");
            if (!coef[i].equals(BigInteger.ONE)) texto.append(coef[i]);
            texto.append(compuestos.get(i));
        }
        resultado = texto.toString();
    }

    public String getReaccionBalanceada() { return resultado; }
    Motor getMotorUtilizado() { return motorUtilizado; }

    // Fraction-free row elimination. A unique ratio has exactly one free column.
    private static BigInteger[] resolverExacto(BigInteger[][] a, int n) {
        int rango = 0;
        List<Integer> pivotes = new ArrayList<>();
        List<Integer> libres = new ArrayList<>();
        for (int c = 0; c < n; c++) {
            int p = rango;
            while (p < a.length && a[p][c].signum() == 0) p++;
            if (p == a.length) {
                libres.add(c);
                continue;
            }
            BigInteger[] fila = a[p];
            a[p] = a[rango];
            a[rango] = fila;
            for (int r = 0; r < a.length; r++) {
                BigInteger factor = a[r][c];
                if (r == rango || factor.signum() == 0) continue;
                BigInteger mcd = BigInteger.ZERO;
                for (int j = 0; j < n; j++) {
                    a[r][j] = a[r][j].multiply(fila[c]).subtract(fila[j].multiply(factor));
                    mcd = mcd.gcd(a[r][j]);
                }
                if (mcd.signum() > 0) {
                    for (int j = 0; j < n; j++) a[r][j] = a[r][j].divide(mcd);
                }
            }
            pivotes.add(c);
            rango++;
        }
        if (libres.size() != 1) throw new IllegalArgumentException("No hay una proporción única.");
        int libre = libres.get(0);
        BigInteger escala = BigInteger.ONE;
        for (int i = 0; i < rango; i++) {
            BigInteger den = a[i][pivotes.get(i)].abs();
            escala = escala.divide(escala.gcd(den)).multiply(den);
        }
        BigInteger[] sol = new BigInteger[n];
        sol[libre] = escala;
        BigInteger divisor = escala;
        for (int i = 0; i < rango; i++) {
            int c = pivotes.get(i);
            sol[c] = a[i][libre].negate().multiply(escala).divide(a[i][c]);
            if (sol[c].signum() <= 0) throw new IllegalArgumentException("Revisa los lados de la reacción.");
            divisor = divisor.gcd(sol[c]);
        }
        for (int j = 0; j < n; j++) sol[j] = sol[j].divide(divisor);
        return sol;
    }

    private static final class Formula {
        final String texto;
        int pos;
        Formula(String texto) { this.texto = texto; }

        Map<String, BigInteger> contar() {
            Map<String, BigInteger> atomos = grupo();
            if (pos != texto.length()) throw new IllegalArgumentException("Paréntesis inesperado.");
            return atomos;
        }

        Map<String, BigInteger> grupo() {
            Map<String, BigInteger> atomos = new LinkedHashMap<>();
            while (pos < texto.length() && texto.charAt(pos) != ')') {
                char c = texto.charAt(pos++);
                if (c == '(') {
                    Map<String, BigInteger> dentro = grupo();
                    if (pos == texto.length()) throw new IllegalArgumentException("Falta cerrar un paréntesis.");
                    pos++;
                    BigInteger cantidad = numero();
                    dentro.forEach((s, v) -> atomos.merge(s, v.multiply(cantidad), BigInteger::add));
                } else {
                    if (c < 'A' || c > 'Z') throw new IllegalArgumentException("Símbolo incorrecto.");
                    int inicio = pos - 1;
                    if (pos < texto.length() && texto.charAt(pos) >= 'a' && texto.charAt(pos) <= 'z') pos++;
                    String simbolo = texto.substring(inicio, pos);
                    if (!BuscadorElementos.esSimboloQuimico(simbolo)) {
                        throw new IllegalArgumentException("«" + simbolo + "» no es un símbolo químico reconocido.");
                    }
                    atomos.merge(simbolo, numero(), BigInteger::add);
                }
            }
            if (atomos.isEmpty()) throw new IllegalArgumentException("Falta una fórmula.");
            return atomos;
        }

        BigInteger numero() {
            int inicio = pos;
            while (pos < texto.length() && texto.charAt(pos) >= '0' && texto.charAt(pos) <= '9') pos++;
            if (inicio == pos) return BigInteger.ONE;
            if (texto.charAt(inicio) == '0') throw new IllegalArgumentException("Subíndice incorrecto.");
            return new BigInteger(texto.substring(inicio, pos));
        }
    }
}
