
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
import javax.swing.border.EmptyBorder;

public class CihazKayitFrame extends JFrame {

    private JPanel contentPane;
    private JTextField tfAriza;
    private JTextField tfRenk;
    private JLabel lblTop;
    private JLabel lblMusteri;
    private JLabel lblMarka;
    private JLabel lblModel;
    private JLabel lblRenk;
    private JLabel lblAriza;
    private JButton btnKaydet;
    private JComboBox<String> cbMusteri;
    private JComboBox<String> cbMarka;
    private JComboBox<String> cbModel;
    private String id;

    public CihazKayitFrame(String id) {
        this.id = id;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(450, 390);
        setTitle("Cihaz Kayıt");
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(32, 32, 32));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        lblTop = new JLabel("Cihaz Kayıt");
        lblTop.setHorizontalAlignment(SwingConstants.CENTER);
        lblTop.setForeground(new Color(255, 255, 255));
        lblTop.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblTop.setBounds(10, 20, 416, 30);
        contentPane.add(lblTop);

        lblMusteri = new JLabel("Cihazı getiren müşteri");
        lblMusteri.setHorizontalAlignment(SwingConstants.RIGHT);
        lblMusteri.setForeground(new Color(255, 255, 255));
        lblMusteri.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblMusteri.setBounds(20, 70, 140, 25);
        contentPane.add(lblMusteri);

        cbMusteri = new JComboBox<>();
        cbMusteri.setBounds(170, 70, 230, 25);
        contentPane.add(cbMusteri);

        lblMarka = new JLabel("Marka");
        lblMarka.setHorizontalAlignment(SwingConstants.RIGHT);
        lblMarka.setForeground(Color.WHITE);
        lblMarka.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblMarka.setBounds(20, 110, 140, 25);
        contentPane.add(lblMarka);

        cbMarka = new JComboBox<>();
        cbMarka.setBounds(170, 110, 230, 25);
        contentPane.add(cbMarka);

        lblModel = new JLabel("Model");
        lblModel.setHorizontalAlignment(SwingConstants.RIGHT);
        lblModel.setForeground(Color.WHITE);
        lblModel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblModel.setBounds(20, 150, 140, 25);
        contentPane.add(lblModel);

        cbModel = new JComboBox<>();
        cbModel.setBounds(170, 150, 230, 25);
        contentPane.add(cbModel);

        lblRenk = new JLabel("Renk");
        lblRenk.setHorizontalAlignment(SwingConstants.RIGHT);
        lblRenk.setForeground(Color.WHITE);
        lblRenk.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblRenk.setBounds(20, 190, 140, 25);
        contentPane.add(lblRenk);

        tfRenk = new JTextField();
        tfRenk.setForeground(Color.WHITE);
        tfRenk.setBackground(Color.GRAY);
        tfRenk.setColumns(10);
        tfRenk.setBounds(170, 190, 230, 25);
        contentPane.add(tfRenk);

        lblAriza = new JLabel("Arıza bilgisi");
        lblAriza.setHorizontalAlignment(SwingConstants.RIGHT);
        lblAriza.setForeground(Color.WHITE);
        lblAriza.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblAriza.setBounds(20, 230, 140, 60);
        contentPane.add(lblAriza);

        tfAriza = new JTextField();
        tfAriza.setForeground(Color.WHITE);
        tfAriza.setBackground(Color.GRAY);
        tfAriza.setBounds(170, 230, 230, 60);
        contentPane.add(tfAriza);
        tfAriza.setColumns(10);

        btnKaydet = new JButton("Kaydet");
        btnKaydet.addActionListener(new BtnKaydet());
        btnKaydet.setBounds(170, 305, 230, 30);
        contentPane.add(btnKaydet);

        loadCB();
        setVisible(true);
    }

    private void loadCB() {
        cbMarka.removeAllItems();
        cbModel.removeAllItems();
        cbMusteri.removeAllItems();

        ArrayList<String> musteriList = new ArrayList<>();
        ArrayList<String> markaList = new ArrayList<>();
        ArrayList<String[]> allRows = new ArrayList<>();

        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> customers = db.readFile("db/customer_info.txt");
        for (String[] parts : customers) {
            if (id.equals(parts[0])) {
                musteriList.add(parts[2] + " " + parts[3] + " - " + parts[1]);
            }
        }

        ArrayList<String[]> allData = db.readFile("db/device_part_db.txt");
        for (String[] parts : allData) {
            allRows.add(parts);
            if (!markaList.contains(parts[2])) markaList.add(parts[2]);
        }

        Collections.sort(markaList, String.CASE_INSENSITIVE_ORDER);
        Collections.sort(musteriList, String.CASE_INSENSITIVE_ORDER);

        for (String m : markaList) cbMarka.addItem(m);
        for (String customer : musteriList) cbMusteri.addItem(customer);

        cbMarka.addActionListener(e -> {
            String selectedBrand = (String) cbMarka.getSelectedItem();
            cbModel.removeAllItems();
            ArrayList<String> filteredModels = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[2].equals(selectedBrand) && !filteredModels.contains(row[3])) {
                    filteredModels.add(row[3]);
                }
            }
            Collections.sort(filteredModels, String.CASE_INSENSITIVE_ORDER);
            for (String mo : filteredModels) cbModel.addItem(mo);
        });
    }

    private class BtnKaydet implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            String renk = tfRenk.getText();
            String ariza = tfAriza.getText();
            String selectedMusteri = (String) cbMusteri.getSelectedItem();
            String selectedMarka = (String) cbMarka.getSelectedItem();
            String selectedModel = (String) cbModel.getSelectedItem();
            int dId = RegisterFrame.generateID();
            LocalDateTime bugun = LocalDateTime.now();
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            String tarihBilgisi = bugun.format(format);

            if (selectedMusteri == null || selectedMusteri.isBlank()) {
                JOptionPane.showMessageDialog(CihazKayitFrame.this, "Müşteri seçiniz!");
            } else if (selectedMarka == null || selectedMarka.isBlank()) {
                JOptionPane.showMessageDialog(CihazKayitFrame.this, "Marka seçiniz!");
            } else if (selectedModel == null || selectedModel.isBlank()) {
                JOptionPane.showMessageDialog(CihazKayitFrame.this, "Model seçiniz!");
            } else if (renk.isEmpty()) {
                JOptionPane.showMessageDialog(CihazKayitFrame.this, "Renk giriniz!");
            } else if (ariza.isEmpty()) {
                JOptionPane.showMessageDialog(CihazKayitFrame.this, "Arıza bilgisi giriniz!");
            } else {
                String[] parts = selectedMusteri.split(" - ");
                String selectedNumara = parts[1].trim();
                String[] isimSoyisim = parts[0].trim().split("\\s+");
                String selectedSoyad = isimSoyisim[isimSoyisim.length - 1];
                String selectedIsim = "";
                for (int i = 0; i < isimSoyisim.length - 1; i++) {
                    selectedIsim += isimSoyisim[i] + " ";
                }

                DatabaseManager db = DatabaseManager.getInstance();
                ArrayList<String[]> customers = db.readFile("db/customer_info.txt");

                for (String[] parts1 : customers) {
                    if (selectedNumara.equals(parts1[1].trim()) && selectedIsim.trim().equals(parts1[2].trim()) && selectedSoyad.equals(parts1[3].trim())) {
                        String cid = parts1[4];
                        db.appendFile("db/on_repair_device_info.txt", id + "," + selectedMarka + "," + selectedModel + "," + renk + "," + ariza + "," + cid + "," + dId + "," + tarihBilgisi + "\n");
                        JOptionPane.showMessageDialog(CihazKayitFrame.this, "Cihaz başarıyla şu müşteri için kaydedildi: " + selectedIsim + selectedSoyad);
                        CihazKayitFrame.this.dispose();
                        break;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        new CihazKayitFrame("100");
    }
}