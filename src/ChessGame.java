import javax.swing.*;

public class ChessGame extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChessGame());
    }

    public ChessGame() {
        setTitle("Chess Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new Board());
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
