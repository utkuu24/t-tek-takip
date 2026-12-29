
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JTextField tfUsername;
    private JTextField tfPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    private JFrame loginFrame;
    private String name;
    private String accountType;
    private String id;

    public LoginFrame() {
        loginFrame = new JFrame();
        loginFrame.setTitle("Hoşgeldiniz");
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setSize(383, 170);
        loginFrame.setResizable(false);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.getContentPane().setLayout(null);
        loginFrame.getContentPane().setBackground(Color.decode("#202020"));

        lblUsername = new JLabel("Kullanıcı Adı");
        lblUsername.setHorizontalAlignment(SwingConstants.CENTER);
        loginFrame.getContentPane().add(lblUsername);
        lblUsername.setBounds(10, 10, 85, 35);
        lblUsername.setForeground(Color.WHITE);

        tfUsername = new JTextField();
        tfUsername.setEditable(true);
        tfUsername.setBounds(105, 10, 250, 35);
        tfUsername.setForeground(Color.WHITE);
        tfUsername.setBackground(Color.GRAY);
        tfUsername.setCaretColor(Color.WHITE);
        loginFrame.getContentPane().add(tfUsername);

        lblPassword = new JLabel("Şifre");
        lblPassword.setHorizontalAlignment(SwingConstants.CENTER);
        loginFrame.getContentPane().add(lblPassword);
        lblPassword.setBounds(10, 55, 85, 35);
        lblPassword.setForeground(Color.WHITE);

        tfPassword = new JPasswordField();
        tfPassword.setEditable(true);
        tfPassword.setBounds(105, 55, 250, 35);
        tfPassword.setForeground(Color.WHITE);
        tfPassword.setBackground(Color.GRAY);
        tfPassword.setCaretColor(Color.WHITE);
        loginFrame.getContentPane().add(tfPassword);

        btnLogin = new JButton("Giriş Yap");
        btnLogin.setBounds(10, 100, 150, 20);
        loginFrame.getContentPane().add(btnLogin);

        btnRegister = new JButton("Kayıt Ol");
        btnRegister.setBounds(205, 100, 150, 20);
        loginFrame.getContentPane().add(btnRegister);

        loginFrame.setVisible(true);
        btnLogin.addActionListener(new BtnLogin());
        btnRegister.addActionListener(new BtnRegister());
    }

    public static void main(String[] args) {
        new LoginFrame();
    }

    private class BtnLogin implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            String uname = tfUsername.getText();
            String pass = tfPassword.getText();
            boolean unameExists = false;
            boolean passCorrect = false;

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> users = db.readFile("db/user_info.txt");
            for (String[] parts : users) {
                if (uname.equals(parts[4])) {
                    unameExists = true;
                    if (pass.equals(parts[5])) {
                        passCorrect = true;
                        name = parts[2];
                        id = parts[0];
                        accountType = parts[6];
                        break;
                    }
                }
            }

            if (unameExists) {
                if (passCorrect) {
                    loginFrame.dispose();
                    FrameFactory factory = FrameFactory.getFactory(accountType);
                    factory.openFrame(name, id);
                } else {
                    JOptionPane.showMessageDialog(loginFrame, "Şifre yanlış!");
                }
            } else {
                JOptionPane.showMessageDialog(loginFrame, "Kullanıcı bulunamadı!");
            }
        }
    }

    private class BtnRegister implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            loginFrame.dispose();
            new RegisterFrame();
        }
    }
}