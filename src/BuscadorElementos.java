import java.io.InputStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BuscadorElementos {
    private static final String SIN_RESULTADO = "No se encontró el elemento.";
    private static final Map<Integer, Elemento> CATALOGO = cargarCatalogo();
    private static final Set<String> SIMBOLOS = CATALOGO.values().stream()
            .map(Elemento::getSimbolo).collect(Collectors.toSet());
    private final Map<Integer, Elemento> elementos = new LinkedHashMap<>(CATALOGO);

    static boolean esSimboloQuimico(String simbolo) {
        return SIMBOLOS.contains(simbolo);
    }

    private static Map<Integer, Elemento> cargarCatalogo() {
        Map<Integer, Elemento> elementos = new LinkedHashMap<>();
        try (Scanner datos = lector("ElementosQuimicos1.txt");
             Scanner autores = lector("Descubridores.txt")) {
            while (datos.hasNext()) {
                int numero = datos.nextInt();
                String simbolo = datos.next();
                String nombre = datos.next();
                ArrayList<Integer> oxidacion = new ArrayList<>();
                for (String estado : datos.next().split(",")) oxidacion.add(Integer.valueOf(estado));
                Elemento e = new Elemento(numero, simbolo, nombre, oxidacion, datos.nextDouble(),
                        datos.nextInt(), datos.nextInt(), datos.nextDouble(), datos.nextDouble(),
                        datos.nextDouble(), datos.next(), autores.nextLine());
                if (elementos.put(numero, e) != null) throw new IllegalStateException("Número atómico duplicado.");
            }
            if (elementos.size() != 118 || autores.hasNextLine()) {
                throw new IllegalStateException("El catálogo de elementos está incompleto.");
            }
        }
        return elementos;
    }

    private static Scanner lector(String nombre) {
        InputStream data = BuscadorElementos.class.getResourceAsStream("/data/" + nombre);
        if (data == null) throw new IllegalStateException("Falta el recurso " + nombre);
        return new Scanner(data, "UTF-8").useLocale(Locale.ROOT);
    }

    private static String normalizar(String s) {
        return Normalizer.normalize(s.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT);
    }

    private String primero(Predicate<Elemento> prueba) {
        return elementos.values().stream().filter(prueba).findFirst()
                .map(Elemento::toString).orElse(SIN_RESULTADO);
    }

    private String simbolos(Predicate<Elemento> prueba) {
        java.util.List<String> lista = elementos.values().stream().filter(prueba)
                .map(Elemento::getSimbolo).collect(Collectors.toList());
        if (lista.isEmpty()) return SIN_RESULTADO;
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) texto.append(i % 5 == 0 ? "\n" : "    ");
            texto.append(lista.get(i));
        }
        return texto.toString();
    }

    public String buscarPorNumAtomico(String valor) {
        Elemento e = elementos.get(Integer.parseInt(valor.trim()));
        return e == null ? SIN_RESULTADO : e.toString();
    }

    public String buscarPorSimbolo(String valor) {
        return primero(e -> e.getSimbolo().equalsIgnoreCase(valor.trim()));
    }

    public String buscarPorNombre(String valor) {
        String nombre = normalizar(valor);
        return primero(e -> normalizar(e.getNombre()).equals(nombre));
    }

    public String buscarPorNumOxid(String valor) {
        int estado = Integer.parseInt(valor.trim());
        return simbolos(e -> e.getNumOxid().contains(estado));
    }

    public String buscarPorGrupo(String valor) {
        int grupo = Integer.parseInt(valor.trim());
        return simbolos(e -> e.getGrupo() == grupo);
    }

    public String buscarPorPeriodo(String valor) {
        int periodo = Integer.parseInt(valor.trim());
        return simbolos(e -> e.getPeriodo() == periodo);
    }

    public String buscarPorAnio(String valor) {
        return simbolos(e -> e.getAnioDescubrimiento().equalsIgnoreCase(valor.trim()));
    }

    public String buscarPorDescubridor(String valor) {
        String nombre = normalizar(valor);
        return nombre.isEmpty() ? SIN_RESULTADO : simbolos(e -> normalizar(e.getDescubridor()).contains(nombre));
    }

    public String buscarPorPesoAtom(double valor) {
        return primero(e -> Math.rint(e.getPesoAtomico() * 10) == Math.rint(valor * 10));
    }

    public String buscarPorDensidad(double valor) {
        return primero(e -> e.getDensidad() == valor);
    }

    public String buscarPorFusion(double valor) {
        return primero(e -> Math.rint(e.getPuntoFusion()) == Math.rint(valor));
    }

    public String buscarPorEbullicion(double valor) {
        return primero(e -> Math.rint(e.getPuntoEbullision()) == Math.rint(valor));
    }

    public boolean eliminarElemento(int numero) {
        return elementos.remove(numero) != null;
    }
}
