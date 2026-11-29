
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CatalogGUI gui = new CatalogGUI();

            gui.setVisible(true);

        });
    }
}
