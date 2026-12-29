
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class RegisterFrame {
    private JLabel lblNumber;
    private JTextField tfNumber;
    private JLabel lblName;
    private JTextField tfName;
    private JLabel lblSurname;
    private JTextField tfSurname;
    private JLabel lblUsername;
    private JTextField tfUsername;
    private JLabel lblPassword;
    private JTextField tfPassword;
    private JLabel lblPassword2;
    private JTextField tfPassword2;
    private JButton btnRegister;
    private JFrame registerFrame;
    private JButton btnReturn;
    
    public RegisterFrame(){
        registerFrame = new JFrame();
        registerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        registerFrame.setSize(500,413);
        registerFrame.setTitle("Kayıt Ol");
        registerFrame.setResizable(false);
        registerFrame.setLocationRelativeTo(null);
        registerFrame.getContentPane().setLayout(null);
        registerFrame.getContentPane().setBackground(Color.decode("#202020"));

        lblNumber = new JLabel("Telefon Numarası (5xxxxxxxxx)");
        lblNumber.setHorizontalAlignment(SwingConstants.CENTER);
        registerFrame.getContentPane().add(lblNumber);
        lblNumber.setBounds(60,25,100,35);
        lblNumber.setForeground(Color.WHITE);
        tfNumber = new JTextField();
        tfNumber.setEditable(true);
        tfNumber.setBounds(200, 25, 250, 35);
        tfNumber.setForeground(Color.WHITE);
        tfNumber.setBackground(Color.GRAY);
        tfNumber.setCaretColor(Color.WHITE);
        tfNumber.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                int l = tfNumber.getText().length();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
                if(l>=10 && c != KeyEvent.VK_BACK_SPACE){
                    e.consume();
                }
            }
        });
        registerFrame.getContentPane().add(tfNumber);

        lblName = new JLabel("İsim");
        lblName.setHorizontalAlignment(SwingConstants.CENTER);
        registerFrame.getContentPane().add(lblName);
        lblName.setBounds(60,75,100,35);
        lblName.setForeground(Color.WHITE);
        tfName = new JTextField();
        tfName.setEditable(true);
        tfName.setBounds(200, 75, 250, 35);
        tfName.setForeground(Color.WHITE);
        tfName.setBackground(Color.GRAY);
        tfName.setCaretColor(Color.WHITE);
        registerFrame.getContentPane().add(tfName);

        lblSurname = new JLabel("Soyisim");
        lblSurname.setHorizontalAlignment(SwingConstants.CENTER);
        registerFrame.getContentPane().add(lblSurname);
        lblSurname.setBounds(60,125,100,35);
        lblSurname.setForeground(Color.WHITE);
        tfSurname = new JTextField();
        tfSurname.setEditable(true);
        tfSurname.setBounds(200, 125, 250, 35);
        tfSurname.setForeground(Color.WHITE);
        tfSurname.setBackground(Color.GRAY);
        tfSurname.setCaretColor(Color.WHITE);
        registerFrame.getContentPane().add(tfSurname);

        lblUsername = new JLabel("Kullanıcı Adı");
        lblUsername.setHorizontalAlignment(SwingConstants.CENTER);
        registerFrame.getContentPane().add(lblUsername);
        lblUsername.setBounds(60,175,100,35);
        lblUsername.setForeground(Color.WHITE);
        tfUsername = new JTextField();
        tfUsername.setEditable(true);
        tfUsername.setBounds(200, 175, 250, 35);
        tfUsername.setForeground(Color.WHITE);
        tfUsername.setBackground(Color.GRAY);
        tfUsername.setCaretColor(Color.WHITE);
        registerFrame.getContentPane().add(tfUsername);

        lblPassword = new JLabel("Şifre");
        lblPassword.setHorizontalAlignment(SwingConstants.CENTER);
        registerFrame.getContentPane().add(lblPassword);
        lblPassword.setBounds(60,225,100,35);
        lblPassword.setForeground(Color.WHITE);
        tfPassword = new JPasswordField();
        tfPassword.setEditable(true);
        tfPassword.setBounds(200, 225, 250, 35);
        tfPassword.setForeground(Color.WHITE);
        tfPassword.setBackground(Color.GRAY);
        tfPassword.setCaretColor(Color.WHITE);
        registerFrame.getContentPane().add(tfPassword);

        lblPassword2 = new JLabel("Tekrar Şifre");
        lblPassword2.setHorizontalAlignment(SwingConstants.CENTER);
        registerFrame.getContentPane().add(lblPassword2);
        lblPassword2.setBounds(60,275,100,35);
        lblPassword2.setForeground(Color.WHITE);
        tfPassword2 = new JPasswordField();
        tfPassword2.setEditable(true);
        tfPassword2.setBounds(200, 275, 250, 35);
        tfPassword2.setForeground(Color.WHITE);
        tfPassword2.setBackground(Color.GRAY);
        tfPassword2.setCaretColor(Color.WHITE);
        registerFrame.getContentPane().add(tfPassword2);

        btnRegister = new JButton("Kayıt Ol");
        btnRegister.setBounds(50,325,150,20);
        registerFrame.getContentPane().add(btnRegister);

        btnReturn = new JButton("Geri Dön");
        btnReturn.setBounds(300,325,150,20);
        registerFrame.getContentPane().add(btnReturn);

        registerFrame.setVisible(true);
        btnRegister.addActionListener(new BtnRegister());
        btnReturn.addActionListener(new BtnReturn());
    }

    public static void main(String[] args) {
        new RegisterFrame();
    }
    
    protected static int generateID(){
        Random rand = new Random();
        return 100000 + rand.nextInt(999999);
    }

    private class BtnRegister implements ActionListener{
        public void actionPerformed(ActionEvent evt){
            int id=generateID();
            String number=tfNumber.getText();
            long number2 = 0;
            String name=tfName.getText();
            String surname=tfSurname.getText();
            String uname=tfUsername.getText();
            String pass=tfPassword.getText();
            String pass2=tfPassword2.getText();
            String accountType="0";
            boolean unameTaken=false;
            PersonFactory factory = PersonFactory.getFactory("user");
            User p = (User) factory.createPerson(id, number, name, surname, uname, pass, accountType);
                       
            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> users = db.readFile("db/user_info.txt");
            for (String[] parts : users) {
                if (uname.equals(parts[4])) {
                    unameTaken = true;
                    break;
                }
            }
            
            

            if(number.isEmpty()){
                JOptionPane.showMessageDialog(registerFrame, "Numara giriniz!");
            }
            else if(!number.isEmpty()){
                number2 = Long.parseLong(number);
                if (number2 < 5000000000L || number2 > 5999999999L) {
                    JOptionPane.showMessageDialog(registerFrame, "Geçerli bir numara giriniz!");
                }
                else if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(registerFrame, "İsim giriniz!");
                }
                else if (surname.isEmpty() ) {
                    JOptionPane.showMessageDialog(registerFrame, "Soyisim giriniz!");
                }
                else if (uname.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(registerFrame, "Kullanıcı adı ve şifre boş olamaz!");
                }
                else if(unameTaken){
                    JOptionPane.showMessageDialog(registerFrame, "Kullanıcı adı önceden alınmış!");
                }           
        
                else{
                    if(pass.equals(pass2)){
                        db.appendFile("db/user_info.txt", p.toString());
                        JOptionPane.showMessageDialog(registerFrame, "Başarıyla kaydolundu");
                        registerFrame.dispose();
                        new LoginFrame();
                    }   
                    else{
                        JOptionPane.showMessageDialog(registerFrame, "Şifreler eşleşmiyor!");
                    }
                }
            }
        }
    }
    
    private class BtnReturn implements ActionListener{
        public void actionPerformed(ActionEvent evt){
            registerFrame.dispose();
            new LoginFrame();
        }
    }
}