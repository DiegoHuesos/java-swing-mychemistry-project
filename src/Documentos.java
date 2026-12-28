import java.awt.Component;
import java.awt.Desktop;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javax.swing.JOptionPane;

final class Documentos {
    static void abrir(Component parent, String nombre) {
        try (InputStream pdf = Documentos.class.getResourceAsStream("/docs/" + nombre)) {
            if (pdf == null || !Desktop.isDesktopSupported() ||
                    !Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
                throw new IOException("No hay un visor de PDF disponible.");
            }
            Path copia = Files.createTempFile("MyChemistry-", ".pdf");
            copia.toFile().deleteOnExit();
            Files.copy(pdf, copia, StandardCopyOption.REPLACE_EXISTING);
            Desktop.getDesktop().open(copia.toFile());
        } catch (IOException | UnsupportedOperationException | SecurityException e) {
            JOptionPane.showMessageDialog(parent, "Abre docs/" + nombre + " con tu visor de PDF.");
        }
    }
}
