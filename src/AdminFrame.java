
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class AdminFrame extends JFrame implements AdminIslemleri {
    private JTextField tfGrup;
    private JTextField tfTur;
    private JTextField tfMarka;
    private JTextField tfModel;
    private JLabel lblTitle;
    private JLabel lblGrupEklemePaneli;
    private JLabel lblGrup1;
    private JLabel lblTurEklemePaneli;
    private JLabel lblGrup;
    private JLabel lblTur;
    private JLabel lblMarkaEklemePaneli;
    private JLabel lblMarka;
    private JLabel lblModelEklemePaneli;
    private JLabel lblMarka_1;
    private JLabel lblModel;
    private JButton btnExit;
    private JButton btnGEkle;
    private JButton btnPEkle;
    private JButton btnMEkle;
    private JButton btnMoEkle;
    private JButton btnKullanici;
    private JPanel panelGrup;
    private JPanel panelTur;
    private JPanel panelMarka;
    private JPanel panelModel;
    private JComboBox<String> cbGrup;
    private JComboBox<String> cbMarka;
    private String id;
    private String name;

    public AdminFrame(String name, String id) {
        this.name = name;
        this.id = id;
        setTitle("Admin Paneli - " + name);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 320);
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Color.decode("#202020"));

        lblTitle = new JLabel("ADMİN PANELİ", SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblTitle.setBounds(0, 10, 1000, 30);
        getContentPane().add(lblTitle);

        btnExit = new JButton("Çıkış");
        btnExit.setBounds(880, 15, 90, 25);
        btnExit.setFont(new Font("Tahoma", Font.BOLD, 11));
        getContentPane().add(btnExit);
        btnExit.addActionListener(new BtnExit());

        panelGrup = new JPanel();
        panelGrup.setLayout(null);
        panelGrup.setBorder(new LineBorder(Color.GRAY));
        panelGrup.setBackground(new Color(50, 50, 50));
        panelGrup.setBounds(25, 60, 220, 160);
        getContentPane().add(panelGrup);

        lblGrupEklemePaneli = new JLabel("Grup Ekleme Paneli");
        lblGrupEklemePaneli.setHorizontalAlignment(SwingConstants.CENTER);
        lblGrupEklemePaneli.setForeground(Color.WHITE);
        lblGrupEklemePaneli.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblGrupEklemePaneli.setBounds(0, 10, 220, 20);
        panelGrup.add(lblGrupEklemePaneli);

        lblGrup1 = new JLabel("Grup:");
        lblGrup1.setHorizontalAlignment(SwingConstants.RIGHT);
        lblGrup1.setForeground(Color.WHITE);
        lblGrup1.setBounds(10, 50, 50, 20);
        panelGrup.add(lblGrup1);

        tfGrup = new JTextField();
        tfGrup.setForeground(Color.WHITE);
        tfGrup.setBackground(Color.GRAY);
        tfGrup.setBounds(70, 50, 120, 20);
        panelGrup.add(tfGrup);

        btnGEkle = new JButton("Grup Ekle");
        btnGEkle.addActionListener(new BtnGEkle());
        btnGEkle.setBounds(50, 110, 120, 25);
        panelGrup.add(btnGEkle);

        panelTur = new JPanel();
        panelTur.setLayout(null);
        panelTur.setBackground(Color.decode("#323232"));
        panelTur.setBorder(new LineBorder(Color.GRAY));
        panelTur.setBounds(25 + (220 + 20) * 1, 60, 220, 160);
        getContentPane().add(panelTur);

        lblTurEklemePaneli = new JLabel("Tür Ekleme Paneli");
        lblTurEklemePaneli.setForeground(Color.WHITE);
        lblTurEklemePaneli.setHorizontalAlignment(SwingConstants.CENTER);
        lblTurEklemePaneli.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTurEklemePaneli.setBounds(0, 10, 220, 20);
        panelTur.add(lblTurEklemePaneli);

        lblGrup = new JLabel("Grup:");
        lblGrup.setHorizontalAlignment(SwingConstants.RIGHT);
        lblGrup.setForeground(Color.WHITE);
        lblGrup.setBounds(10, 40, 50, 20);
        panelTur.add(lblGrup);

        cbGrup = new JComboBox<String>();
        cbGrup.setBounds(70, 40, 120, 20);
        panelTur.add(cbGrup);

        lblTur = new JLabel("Tür:");
        lblTur.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTur.setForeground(Color.WHITE);
        lblTur.setBounds(10, 70, 50, 20);
        panelTur.add(lblTur);

        tfTur = new JTextField();
        tfTur.setForeground(Color.WHITE);
        tfTur.setBackground(Color.GRAY);
        tfTur.setBounds(70, 70, 120, 20);
        panelTur.add(tfTur);

        btnPEkle = new JButton("Parça Ekle");
        btnPEkle.addActionListener(new BtnPEkle());
        btnPEkle.setBounds(50, 110, 120, 25);
        panelTur.add(btnPEkle);

        panelMarka = new JPanel();
        panelMarka.setLayout(null);
        panelMarka.setBackground(Color.decode("#323232"));
        panelMarka.setBorder(new LineBorder(Color.GRAY));
        panelMarka.setBounds(25 + (220 + 20) * 2, 60, 220, 160);
        getContentPane().add(panelMarka);

        lblMarkaEklemePaneli = new JLabel("Marka Ekleme Paneli");
        lblMarkaEklemePaneli.setHorizontalAlignment(SwingConstants.CENTER);
        lblMarkaEklemePaneli.setForeground(Color.WHITE);
        lblMarkaEklemePaneli.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMarkaEklemePaneli.setBounds(0, 10, 220, 20);
        panelMarka.add(lblMarkaEklemePaneli);

        lblMarka = new JLabel("Marka:");
        lblMarka.setHorizontalAlignment(SwingConstants.RIGHT);
        lblMarka.setForeground(Color.WHITE);
        lblMarka.setBounds(10, 50, 50, 20);
        panelMarka.add(lblMarka);

        tfMarka = new JTextField();
        tfMarka.setForeground(Color.WHITE);
        tfMarka.setBackground(Color.GRAY);
        tfMarka.setBounds(70, 50, 120, 20);
        panelMarka.add(tfMarka);

        btnMEkle = new JButton("Marka Ekle");
        btnMEkle.addActionListener(new BtnMEkle());
        btnMEkle.setBounds(50, 110, 120, 25);
        panelMarka.add(btnMEkle);

        panelModel = new JPanel();
        panelModel.setLayout(null);
        panelModel.setBorder(new LineBorder(Color.GRAY));
        panelModel.setBackground(new Color(50, 50, 50));
        panelModel.setBounds(25 + (220 + 20) * 3, 60, 220, 160);
        getContentPane().add(panelModel);

        lblModelEklemePaneli = new JLabel("Model Ekleme Paneli");
        lblModelEklemePaneli.setHorizontalAlignment(SwingConstants.CENTER);
        lblModelEklemePaneli.setForeground(Color.WHITE);
        lblModelEklemePaneli.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblModelEklemePaneli.setBounds(0, 10, 220, 20);
        panelModel.add(lblModelEklemePaneli);

        lblMarka_1 = new JLabel("Marka:");
        lblMarka_1.setHorizontalAlignment(SwingConstants.RIGHT);
        lblMarka_1.setForeground(Color.WHITE);
        lblMarka_1.setBounds(10, 40, 50, 20);
        panelModel.add(lblMarka_1);

        cbMarka = new JComboBox<String>();
        cbMarka.setBounds(70, 40, 120, 20);
        panelModel.add(cbMarka);

        lblModel = new JLabel("Model:");
        lblModel.setHorizontalAlignment(SwingConstants.RIGHT);
        lblModel.setForeground(Color.WHITE);
        lblModel.setBounds(10, 70, 50, 20);
        panelModel.add(lblModel);

        tfModel = new JTextField();
        tfModel.setForeground(Color.WHITE);
        tfModel.setBackground(Color.GRAY);
        tfModel.setBounds(70, 70, 120, 20);
        panelModel.add(tfModel);

        btnMoEkle = new JButton("Model Ekle");
        btnMoEkle.addActionListener(new BtnMoEkle());
        btnMoEkle.setBounds(50, 110, 120, 25);
        panelModel.add(btnMoEkle);

        btnKullanici = new JButton("Kullanıcı İşlemleri");
        btnKullanici.addActionListener(new BtnKullanici());
        btnKullanici.setBounds((1000 - 180) / 2, 235, 180, 30);
        btnKullanici.setFont(new Font("Tahoma", Font.BOLD, 12));
        getContentPane().add(btnKullanici);

        loadCB();
        setVisible(true);
    }

    public void loadCB() {
        cbGrup.removeAllItems();
        cbMarka.removeAllItems();

        ArrayList<String> grupList = new ArrayList<>();
        ArrayList<String> markaList = new ArrayList<>();
        ArrayList<String[]> allRows = new ArrayList<>();

        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> allData = db.readFile("db/device_part_db.txt");
        for (String[] parts : allData) {
            allRows.add(parts);
            if (!grupList.contains(parts[0])) grupList.add(parts[0]);
            if (!markaList.contains(parts[2])) markaList.add(parts[2]);
        }

        Collections.sort(grupList, String.CASE_INSENSITIVE_ORDER);
        Collections.sort(markaList, String.CASE_INSENSITIVE_ORDER);

        for (String g : grupList) cbGrup.addItem(g);
        for (String m : markaList) cbMarka.addItem(m);
    }

    private class BtnExit implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            AdminFrame.this.dispose();
            new LoginFrame();
        }
    }

    private class BtnGEkle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            String grup = tfGrup.getText();
            boolean grupTaken = false;

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> rows = db.readFile("db/device_part_db.txt");
            for (String[] parts : rows) {
                if (grup.equals(parts[0])) {
                    grupTaken = true;
                    break;
                }
            }

            if (grup.isEmpty()) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Grup girişi yapılmadı!");
                return;
            }
            if (grupTaken) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Bu grup zaten girilmiş!");
            } else {
                db.appendFile("db/device_part_db.txt", grup + ", , , \r\n");
                JOptionPane.showMessageDialog(AdminFrame.this, "Grup başarıyla kaydedildi!");
            }
            loadCB();
        }
    }

    private class BtnPEkle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            String selectedGrup = (String) cbGrup.getSelectedItem();
            boolean turTaken = false;
            String tur = tfTur.getText();

            if (selectedGrup == null || selectedGrup.isBlank()) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Grup seçimi yapınız!");
                return;
            }

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> rows = db.readFile("db/device_part_db.txt");
            for (String[] parts : rows) {
                if (selectedGrup.equals(parts[0]) && tur.equals(parts[1])) {
                    turTaken = true;
                    break;
                }
            }

            if (tur.isEmpty()) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Tür girişi yapılmadı!");
                return;
            }
            if (turTaken) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Bu Tür zaten girilmiş!");
            } else {
                db.appendFile("db/device_part_db.txt", selectedGrup + "," + tur + ", , \r\n");
                JOptionPane.showMessageDialog(AdminFrame.this, "Tür başarıyla kaydedildi!");
            }
        }
    }

    private class BtnMEkle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            String marka = tfMarka.getText();
            boolean markaTaken = false;

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> rows = db.readFile("db/device_part_db.txt");
            for (String[] parts : rows) {
                if (marka.equals(parts[2])) {
                    markaTaken = true;
                    break;
                }
            }

            if (marka.isEmpty()) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Marka girişi yapılmadı!");
                return;
            }
            if (markaTaken) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Bu marka zaten girilmiş!");
            } else {
                db.appendFile("db/device_part_db.txt", " , ," + marka + ", \r\n");
                JOptionPane.showMessageDialog(AdminFrame.this, "Marka başarıyla kaydedildi!");
            }
            loadCB();
        }
    }

    private class BtnMoEkle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            String selectedMarka = (String) cbMarka.getSelectedItem();
            boolean modelTaken = false;
            String model = tfModel.getText();

            if (selectedMarka == null || selectedMarka.isBlank()) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Marka seçimi yapınız!");
                return;
            }

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> rows = db.readFile("db/device_part_db.txt");
            for (String[] parts : rows) {
                if (selectedMarka.equals(parts[2]) && model.equals(parts[3])) {
                    modelTaken = true;
                    break;
                }
            }

            if (model.isEmpty()) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Model girişi yapılmadı!");
                return;
            }
            if (modelTaken) {
                JOptionPane.showMessageDialog(AdminFrame.this, "Bu model zaten girilmiş!");
            } else {
                db.appendFile("db/device_part_db.txt", " , ," + selectedMarka + "," + model + "\r\n");
                JOptionPane.showMessageDialog(AdminFrame.this, "Model başarıyla kaydedildi!");
            }
        }
    }

    private class BtnKullanici implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            AdminFrame.this.dispose();
            new UserManagementFrame(name, id);
        }
    }

    public static void main(String[] args) {
        new AdminFrame("Admin", "100000");
    }
}