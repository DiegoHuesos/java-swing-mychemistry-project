import javax.swing.SwingUtilities;

public class MyChemistry {
    private static Reaccion.Motor motor = Reaccion.Motor.MATRIXOPS;

    static Reaccion.Motor motorSeleccionado() { return motor; }

    static Reaccion.Motor leerOpciones(String... args) {
        if (args.length == 0) return Reaccion.Motor.MATRIXOPS;
        if (args.length == 1) {
            switch (args[0]) {
                case "--solver=matrixops": return Reaccion.Motor.MATRIXOPS;
                case "--solver=biginteger": return Reaccion.Motor.BIGINTEGER;
            }
        }
        throw new IllegalArgumentException("Uso: java -jar MyChemistry.jar [--solver=matrixops|--solver=biginteger]");
    }

    public static void main(String[] args) {
        try {
            motor = leerOpciones(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(2);
            return;
        }
        SwingUtilities.invokeLater(() -> new IndexControlador("MyChemistry"));
    }
}
