import javax.swing.JOptionPane;

public class TugasDialog {
    public static void main(String[] args) {
        String jawaban = JOptionPane.showInputDialog(
            null,
            "Anda sedang belajar apa?",
            "Input",
            JOptionPane.QUESTION_MESSAGE
        );

        if (jawaban != null) {
            JOptionPane.showMessageDialog(
                null,
                "Belajar " + jawaban + " sangat mudah",
                "Message",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
