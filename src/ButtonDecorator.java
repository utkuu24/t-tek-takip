
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;

public class ButtonDecorator {
    public static JButton decoratePrimary(JButton button) {
        button.setBackground(Color.decode("#4CAF50"));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Tahoma", Font.BOLD, 12));
        button.setFocusPainted(false);
        return button;
    }

    public static JButton decorateDanger(JButton button) {
        button.setBackground(Color.decode("#F44336"));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Tahoma", Font.BOLD, 12));
        button.setFocusPainted(false);
        return button;
    }

    public static JButton decorateSecondary(JButton button) {
        button.setBackground(Color.decode("#555555"));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Tahoma", Font.BOLD, 12));
        button.setFocusPainted(false);
        return button;
    }
}