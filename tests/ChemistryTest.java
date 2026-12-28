import java.util.Locale;

public class ChemistryTest {
    private static void check(boolean ok, String caso) {
        if (!ok) throw new AssertionError(caso);
    }

    private static void balance(String input, String expected) {
        String actual = new Reaccion(input).getReaccionBalanceada();
        check(expected.equals(actual), input + " returned " + actual);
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
        balance("H2 + O2 = H2O", "2H2 + O2 = 2H2O");
        balance("2Fe + O2 -> Fe2O3", "4Fe + 3O2 = 2Fe2O3");
        balance("C2H5OH+O2=CO2+H2O", "C2H5OH + 3O2 = 2CO2 + 3H2O");
        balance("Ca(OH)2 + HCl = CaCl2 + H2O", "Ca(OH)2 + 2HCl = CaCl2 + 2H2O");
        balance("C12H22O11+O2=CO2+H2O", "C12H22O11 + 12O2 = 12CO2 + 11H2O");
        for (String invalid : new String[]{"", "H2==H2", "H2=O2", "C+O2=CO+CO2", "H(=H", "H2+=H2", "H0=H"}) {
            try {
                new Reaccion(invalid);
                throw new AssertionError(invalid);
            } catch (IllegalArgumentException expected) { }
        }
        for (String name : new String[]{"/docs/manual.pdf", "/docs/informe.pdf", "/Images/colors.jpg"}) {
            check(MyChemistry.class.getResource(name) != null, name);
        }
        System.out.println("All chemistry and resource checks passed.");
    }
}
