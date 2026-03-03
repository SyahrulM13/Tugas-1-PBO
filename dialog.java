import javax.swing.JOptionPane;

public class dialog {

    public static void main(String[] args) {

        // 1. Menampilkan kotak dialog untuk input
        String pelajaran = JOptionPane.showInputDialog(
                "Anda sedang belajar apa?"
        );

        // 2. Menampilkan hasil input ke kotak pesan
        JOptionPane.showMessageDialog(
                null,
                "Belajar " + pelajaran + " sangat mudah"
        );
    }
}