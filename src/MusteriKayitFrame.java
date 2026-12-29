
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class MusteriKayitFrame extends JFrame {

	private JPanel contentPane;
    private JLabel lblAdet;
    private JLabel lblMA;
    private JLabel lblMIN;
    private JButton btnMusteriKayit;
	private JTextField tfMA;
	private JTextField tfMS;
	protected String id;
	private JTextField tfMIN;

	public MusteriKayitFrame(String id) {
		this.id = id;
		setTitle("Müşteri Kayıt");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 195);
        setResizable(false);
		setLocationRelativeTo(null);
        contentPane = new JPanel();
        contentPane.setBackground(Color.decode("#202020"));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
		
		lblAdet = new JLabel("Müşteri Adı:", SwingConstants.CENTER);
		lblAdet.setForeground(Color.WHITE);
		lblAdet.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAdet.setBounds(23, 11, 116, 25);
		contentPane.add(lblAdet);
		
		tfMA = new JTextField();
		tfMA.setForeground(Color.WHITE);
		tfMA.setBackground(Color.GRAY);
		tfMA.setBounds(149, 12, 275, 25);
		contentPane.add(tfMA);
		tfMA.setColumns(10);
		
		tfMS = new JTextField();
		tfMS.setForeground(Color.WHITE);
		tfMS.setBackground(Color.GRAY);
		tfMS.setColumns(10);
		tfMS.setBounds(149, 48, 275, 25);
		contentPane.add(tfMS);
		
		lblMA = new JLabel("Müşteri Soyadı:", SwingConstants.CENTER);
		lblMA.setForeground(Color.WHITE);
		lblMA.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblMA.setBounds(23, 47, 116, 25);
		contentPane.add(lblMA);
		
		btnMusteriKayit = new JButton("Müşteriyi Kaydet");
		btnMusteriKayit.setBounds(23, 121, 200, 23);
		contentPane.add(btnMusteriKayit);
		
		tfMIN = new JTextField();
		tfMIN.setForeground(Color.WHITE);
		tfMIN.setBackground(Color.GRAY);
		tfMIN.setColumns(10);
		tfMIN.setBounds(149, 85, 275, 25);
        tfMIN.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                int l = tfMIN.getText().length();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
                if(l>=10 && c != KeyEvent.VK_BACK_SPACE){
                    e.consume();
                }
            }
        });
		contentPane.add(tfMIN);
		
		lblMIN = new JLabel("Müşteri İletişim No:", SwingConstants.CENTER);
		lblMIN.setForeground(Color.WHITE);
		lblMIN.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblMIN.setBounds(23, 84, 116, 25);
		contentPane.add(lblMIN);
		btnMusteriKayit.addActionListener(new BtnMusteriKayit());

		setVisible(true);

	}
	
	
	private class BtnMusteriKayit implements ActionListener{
    	public void actionPerformed(ActionEvent evt){
    		String number = tfMIN.getText();
            long number2 = 0;
            String name = tfMA.getText();
            String surname = tfMS.getText();
			boolean customerExists = false;
			int cid = RegisterFrame.generateID();

			DatabaseManager db = DatabaseManager.getInstance();
			ArrayList<String[]> customers = db.readFile("db/customer_info.txt");
			for (String[] parts : customers) {
			    if (id.equals(parts[0]) && number.equals(parts[1]) && name.equals(parts[2]) && surname.equals(parts[3])) {
			        customerExists = true;
			        break;
			    }
			}

            
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(MusteriKayitFrame.this, "İsim giriniz!");
            }
            else if (surname.isEmpty() ) {
                JOptionPane.showMessageDialog(MusteriKayitFrame.this, "Soyisim giriniz!");
            }
            else if(number.isEmpty() ){
                JOptionPane.showMessageDialog(MusteriKayitFrame.this, "Numara giriniz!");
            }
            else if(!number.isEmpty()){
                number2 = Long.parseLong(number);
                if (number2 < 5000000000L || number2 > 5999999999L) {
                    JOptionPane.showMessageDialog(MusteriKayitFrame.this, "Geçerli bir numara giriniz!");
                }
			    else if(customerExists){
				    JOptionPane.showMessageDialog(MusteriKayitFrame.this, "Müşteri zaten kayıtlı!");
			    }

			    else{
				    try {
    			    	int id1 = Integer.parseInt(id);
						PersonFactory factory = PersonFactory.getFactory("customer");
						Person p = factory.createPerson(id1, number, name, surname, String.valueOf(cid), "", "");
			    	    db.appendFile("db/customer_info.txt", p.toString());
			    	    JOptionPane.showMessageDialog(MusteriKayitFrame.this, "Müşteri başarıyla kaydedildi!");
			    	    MusteriKayitFrame.this.dispose();
			    	} catch (NumberFormatException e) {
			    	    System.out.println("Lütfen geçerli bir sayı giriniz!");
			    	}
			    }
            }
		}
	}

	public static void main(String[] args) {
		new MusteriKayitFrame("100");
	}
}
