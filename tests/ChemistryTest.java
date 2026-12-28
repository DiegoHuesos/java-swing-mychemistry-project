import java.util.Locale;

public class ChemistryTest {
    private static void check(boolean ok, String caso) {
        if (!ok) throw new AssertionError(caso);
    }

    private static void balance(String input, String expected) {
        balance(input, expected, Reaccion.Motor.MATRIXOPS);
    }

    private static void balance(String input, String expected, Reaccion.Motor defaultEngine) {
        for (Reaccion.Motor selected : Reaccion.Motor.values()) {
            Reaccion reaction = new Reaccion(input, selected);
            check(expected.equals(reaction.getReaccionBalanceada()), selected + " returned "
                    + reaction.getReaccionBalanceada() + " for " + input);
            Reaccion.Motor expectedEngine = selected == Reaccion.Motor.MATRIXOPS ? defaultEngine : selected;
            check(reaction.getMotorUtilizado() == expectedEngine, selected + " used the wrong engine for " + input);
        }
    }

    private static void reject(String input, String diagnostic) {
        for (Reaccion.Motor selected : Reaccion.Motor.values()) {
            try {
                new Reaccion(input, selected);
                throw new AssertionError(selected + " accepted " + input);
            } catch (IllegalArgumentException expected) {
                check(diagnostic.equals(expected.getMessage()), selected + " returned " + expected.getMessage());
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.GERMANY);
        BuscadorElementos catalogo = new BuscadorElementos();
        for (int i = 1; i <= 118; i++) {
            check(catalogo.buscarPorNumAtomico("" + i).contains("Numero atomico:   " + i + "\n"), "element " + i);
        }
        check(catalogo.buscarPorNombre(" HIDRÓGENO ").equals(catalogo.buscarPorSimbolo("h")), "accented lookup");
        check(catalogo.buscarPorGrupo("18").contains("He"), "group");
        check(catalogo.buscarPorPeriodo("1").contains("H"), "period");
        check(catalogo.buscarPorNumOxid("1").contains("H"), "oxidation");
        check(catalogo.buscarPorAnio("1895").contains("He"), "year");
        check(catalogo.buscarPorDescubridor("cleve").contains("He"), "discoverer");
        check(catalogo.eliminarElemento(2) && !catalogo.eliminarElemento(2), "removal");
        check(!catalogo.buscarPorGrupo("18").contains("He"), "removed element");
        checkSolverSelection();
        checkOriginalMatrixOpsLimits();
        compareSolvers();
        for (String name : new String[]{"/docs/manual.pdf", "/docs/informe.pdf", "/Images/colors.jpg",
                "/licenses/chembal-GPL-3.0.txt"}) {
            check(MyChemistry.class.getResource(name) != null, name);
        }
        System.out.println("All chemistry and resource checks passed.");
    }

    private static void checkSolverSelection() {
        check(MyChemistry.leerOpciones() == Reaccion.Motor.MATRIXOPS, "default flag");
        check(MyChemistry.leerOpciones("--solver=matrixops") == Reaccion.Motor.MATRIXOPS, "matrixops flag");
        check(MyChemistry.leerOpciones("--solver=biginteger") == Reaccion.Motor.BIGINTEGER, "biginteger flag");
        check(new Reaccion("Fe+O2=Fe2O3").getMotorUtilizado() == Reaccion.Motor.MATRIXOPS, "default constructor");
        for (String[] invalid : new String[][]{{"--solver=other"}, {"--solver=matrixops", "--solver=biginteger"}}) {
            try {
                MyChemistry.leerOpciones(invalid);
                throw new AssertionError("Accepted invalid solver options");
            } catch (IllegalArgumentException expected) {
                check(expected.getMessage().contains("--solver"), "Missing solver usage");
            }
        }
    }

    // Reproduce the two historical results without the adapter or its exact fallback.
    private static void checkOriginalMatrixOpsLimits() {
        int[][] overflow = MatrixOps.solveDependentSystem(new double[][]{{2147483648d, -1}});
        check(overflow[0][0] == 1 && overflow[1][0] == Integer.MAX_VALUE,
                "raw chembal at the int boundary");
        int[][] nearDependent = MatrixOps.solveDependentSystem(new double[][]{
                {10001, 1, -10002}, {10000, 1, -10001}
        });
        check(nearDependent[0].length == 2, "raw chembal reported two free coefficients");
    }

    private static void compareSolvers() {
        balance("H2 + O2 = H2O", "2H2 + O2 = 2H2O");
        balance("H2+O2->H2O", "2H2 + O2 = 2H2O");
        balance("2H2+O2=2H2O", "2H2 + O2 = 2H2O");
        balance("Fe+O2=Fe2O3", "4Fe + 3O2 = 2Fe2O3");
        balance("2Fe+O2=Fe2O3", "4Fe + 3O2 = 2Fe2O3");
        balance("2Fe + O2 -> Fe2O3", "4Fe + 3O2 = 2Fe2O3");
        balance("C3H8+O2=CO2+H2O", "C3H8 + 5O2 = 3CO2 + 4H2O");
        balance("Na+Cl2=NaCl", "2Na + Cl2 = 2NaCl");
        balance("NaOH+H2SO4=Na2SO4+H2O", "2NaOH + H2SO4 = Na2SO4 + 2H2O");
        balance("C2H5OH+O2=CO2+H2O", "C2H5OH + 3O2 = 2CO2 + 3H2O");
        balance("Ca(OH)2 + HCl = CaCl2 + H2O", "Ca(OH)2 + 2HCl = CaCl2 + 2H2O");
        balance("C12H22O11+O2=CO2+H2O", "C12H22O11 + 12O2 = 12CO2 + 11H2O");
        reject("Xx2 = Xx", "«Xx» no es un símbolo químico reconocido.");
        reject("Cl2 = Cl(Xx)2", "«Xx» no es un símbolo químico reconocido.");
        balance("Cl2 = Cl", "Cl2 = 2Cl");
        balance("H2147483648=H", "H2147483648 = 2147483648H", Reaccion.Motor.BIGINTEGER);
        balance("H10001O10000+HO=H10002O10001", "H10001O10000 + HO = H10002O10001", Reaccion.Motor.BIGINTEGER);
        // The adapter uses the row sum k + 1 for the synthetic equation Hk = H.
        balance("H1073741822=H", "H1073741822 = 1073741822H");
        balance("H1073741823=H", "H1073741823 = 1073741823H", Reaccion.Motor.BIGINTEGER);
        balance("H2147483647=H", "H2147483647 = 2147483647H", Reaccion.Motor.BIGINTEGER);
        balance("H9223372036854775808=H", "H9223372036854775808 = 9223372036854775808H", Reaccion.Motor.BIGINTEGER);
        for (String input : new String[]{"K4(ON(SO3)2)2=K2O+N2O5+SO2", "C+O2=CO+CO2", "H2=O2"}) {
            reject(input, "No hay una proporción única.");
        }
        reject("H2+H2O=O2", "Revisa los lados de la reacción.");
        for (String input : new String[]{"Na^+ + Cl^- = NaCl", "CuSO4·5H2O=CuSO4+H2O", "H2(g)+O2(g)=H2O(l)"}) {
            reject(input, "Símbolo incorrecto.");
        }
        reject("Ca(OH2+HCl=CaCl2+H2O", "Falta cerrar un paréntesis.");
        reject("", "Usa un solo signo = o ->.");
        reject("H2==H2", "Usa un solo signo = o ->.");
        reject("H(=H", "Falta una fórmula.");
        reject("H2+=H2", "Falta una fórmula.");
        reject("H0=H", "Subíndice incorrecto.");
    }
}
