import javax.swing.*;

/**
 * Program utama Chemistry Check App dengan GUI sederhana menggunakan JOptionPane.
 */
public class Main {
    public static void main(String[] args) {
        String name1 = JOptionPane.showInputDialog("Masukkan nama pertama:");
        String name2 = JOptionPane.showInputDialog("Masukkan nama kedua:");

        int interest = Integer.parseInt(JOptionPane.showInputDialog("Masukkan skor minat (0-100):"));
        int personality = Integer.parseInt(JOptionPane.showInputDialog("Masukkan skor kepribadian (0-100):"));
        int hobby = Integer.parseInt(JOptionPane.showInputDialog("Masukkan skor hobi (0-100):"));

        ChemistryCheck check = new ChemistryCheck(name1, name2, interest, personality, hobby);
        double chemistry = check.calculateChemistry();

        JOptionPane.showMessageDialog(null,
                "Chemistry Score: " + chemistry + "%\nHasil: " + check.getResultMessage());
    }
}
