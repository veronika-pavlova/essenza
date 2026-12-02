package app;

import com.formdev.flatlaf.FlatLightLaf;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Essenza {

    public static void main(String[] args) {

        FlatLightLaf.setup();

        java.awt.EventQueue.invokeLater(() -> {

            Path file = Path.of("essenza.db");

            if (!Files.exists(file)) {
                JOptionPane.showMessageDialog(null,
                        "Няма файл с база:\n"
                        + file.toAbsolutePath(),
                        "Грешка при стартиране",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Connect db;

            try {
                db = new Connect();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null,
                        "Няма връзка с базата.\n"
                        + ex.getMessage(),
                        "Грешка при стартиране",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Runtime.getRuntime().addShutdownHook(
                    new Thread(() -> db.close()));

            new MainForm(db).setVisible(true);
        });
    }
}