package id.ac.uniska.pbo2.kelompokcontoh;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Aplikasi {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(null, "Kerangka proyek kelompok siap."));
    }
}
