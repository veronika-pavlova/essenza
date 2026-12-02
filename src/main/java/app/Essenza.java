package app;

import com.formdev.flatlaf.FlatLightLaf;

public class Essenza {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        java.awt.EventQueue.invokeLater(() ->
            new MainForm().setVisible(true)
        );
    }
}