
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class MusteriFrame extends JFrame {

    private JPanel contentPane;
    private JTable tableMusteri;
    private JScrollPane scrollPane;
    private JButton btnGuncelle;
    private JButton btnSil;
    private JLabel lblML;
    private DefaultTableModel tableModel;
    private String id;

    public MusteriFrame(String id) {
        this.id = id;

        setTitle("Musteri");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 512);
        setResizable(false);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#202020"));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        String[] columns = {"İsim", "Soyisim", "Numara"};

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableMusteri = new JTable(tableModel);
        tableMusteri.setRowHeight(22);
        tableMusteri.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tableMusteri.setBackground(Color.decode("#333332"));
        tableMusteri.setForeground(Color.WHITE);
        tableMusteri.setGridColor(Color.decode("#444444"));
        tableMusteri.setSelectionBackground(Color.decode("#555555"));
        tableMusteri.setSelectionForeground(Color.WHITE);

        tableMusteri.getTableHeader().setBackground(Color.decode("#444444"));
        tableMusteri.getTableHeader().setForeground(Color.WHITE);
        tableMusteri.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));

        scrollPane = new JScrollPane(tableMusteri);
        scrollPane.setBounds(10, 45, 565, 368);
        scrollPane.setBackground(Color.decode("#202020"));
        scrollPane.getViewport().setBackground(Color.decode("#333332"));
        contentPane.add(scrollPane);

        lblML = new JLabel("MÜŞTERİ LİSTESİ", SwingConstants.CENTER);
        lblML.setBounds(15, 0, 560, 45);
        lblML.setOpaque(true);
        lblML.setBackground(new Color(32, 32, 32));
        lblML.setForeground(Color.WHITE);
        lblML.setFont(new Font("Tahoma", Font.BOLD, 16));
        contentPane.add(lblML);

        btnGuncelle = new JButton("Bilgileri Güncelle");
        btnGuncelle.setBounds(121, 424, 150, 25);
        btnGuncelle.setBackground(Color.decode("#555555"));
        btnGuncelle.setForeground(Color.WHITE);
        contentPane.add(btnGuncelle);

        btnSil = new JButton("Sil");
        btnSil.setBounds(331, 424, 150, 25);
        btnSil.setBackground(Color.decode("#555555"));
        btnSil.setForeground(Color.WHITE);
        contentPane.add(btnSil);

        btnSil.addActionListener(new BtnSil());
        btnGuncelle.addActionListener(new BtnGuncelle());
        loadTable();
        setVisible(true);
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> customers = db.readFile("db/customer_info.txt");
        for (String[] parts : customers) {
            if (id.equals(parts[0])) {
                Object[] row = {parts[2], parts[3], parts[1]};
                tableModel.addRow(row);
            }
        }
    }

    public class BtnGuncelle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableMusteri.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(MusteriFrame.this, "Lütfen tablodan güncellenecek bir müşteri seçin!");
                return;
            }

            String selectedIsim = tableMusteri.getValueAt(selectedRow, 0).toString();
            String selectedSoyisim = tableMusteri.getValueAt(selectedRow, 1).toString();
            String selectedNumara = tableMusteri.getValueAt(selectedRow, 2).toString();

            String yeniMinStr = JOptionPane.showInputDialog(MusteriFrame.this, selectedIsim + " " + selectedSoyisim + " için yeni iletişim numarasını giriniz:", selectedNumara);

            if (yeniMinStr == null || yeniMinStr.trim().isEmpty()) return;

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> customers = db.readFile("db/customer_info.txt");
            boolean updated = false;

            for (String[] parts : customers) {
                if (parts[0].equals(id) && parts[2].equals(selectedIsim) && parts[3].equals(selectedSoyisim)) {
                    parts[1] = yeniMinStr;
                    updated = true;
                }
            }

            if (updated) {
                db.writeFile("db/customer_info.txt", customers);
                JOptionPane.showMessageDialog(MusteriFrame.this, "Müşteri bilgisi güncellendi!");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(MusteriFrame.this, "Hata: Seçilen kayıt bulunamadı.");
            }
        }
    }

    private class BtnSil implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableMusteri.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(MusteriFrame.this, "Lütfen tablodan silinecek bir müşteri seçin!");
                return;
            }

            String selectedIsim = tableMusteri.getValueAt(selectedRow, 0).toString();
            String selectedSoyisim = tableMusteri.getValueAt(selectedRow, 1).toString();
            String selectedNumara = tableMusteri.getValueAt(selectedRow, 2).toString();

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> customers = db.readFile("db/customer_info.txt");
            ArrayList<String[]> linesToKeep = new ArrayList<>();
            boolean deleted = false;

            for (String[] parts : customers) {
                if (parts[0].equals(id) && parts[1].equals(selectedNumara) &&
                    parts[2].equals(selectedIsim) && parts[3].equals(selectedSoyisim)) {
                    deleted = true;
                } else {
                    linesToKeep.add(parts);
                }
            }

            if (deleted) {
                db.writeFile("db/customer_info.txt", linesToKeep);
                JOptionPane.showMessageDialog(MusteriFrame.this, "Müşteri başarıyla silindi.");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(MusteriFrame.this, "Hata: Silinecek kayıt dosyada bulunamadı.");
            }
        }
    }

    public static void main(String[] args) {
        new MusteriFrame("100");
    }
}