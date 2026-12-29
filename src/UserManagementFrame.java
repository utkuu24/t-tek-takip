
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

public class UserManagementFrame extends JFrame {

    private JPanel contentPane;
    private JTable tableKullanici;
    private JScrollPane scrollPane;
    private JLabel lblKL;
    private JButton btnIletisimGuncelle;
    private JButton btnSil;
    private JButton btnExit;
    private JButton btnKullaniciGuncelle;
    private DefaultTableModel tableModel;
    private String id;
    private String name;

    public UserManagementFrame(String name, String id) {
        this.name = name;
        this.id = id;
        setTitle("Kullanıcı İşlemleri");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(780, 450);
        setResizable(false);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#202020"));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        String[] columns = {"Kullanıcı ID", "Numara", "İsim", "Soyisim", "Kullanıcı Adı", "Yetki Düzeyi"};

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableKullanici = new JTable(tableModel);
        tableKullanici.setRowHeight(22);
        tableKullanici.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tableKullanici.setBackground(Color.decode("#333332"));
        tableKullanici.setForeground(Color.WHITE);
        tableKullanici.setGridColor(Color.decode("#444444"));
        tableKullanici.setSelectionBackground(Color.decode("#555555"));
        tableKullanici.setSelectionForeground(Color.WHITE);

        tableKullanici.getTableHeader().setBackground(Color.decode("#444444"));
        tableKullanici.getTableHeader().setForeground(Color.WHITE);
        tableKullanici.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));

        scrollPane = new JScrollPane(tableKullanici);
        scrollPane.setBounds(185, 55, 570, 340);
        scrollPane.setBackground(Color.decode("#202020"));
        scrollPane.getViewport().setBackground(Color.decode("#333332"));
        contentPane.add(scrollPane);

        lblKL = new JLabel("KULLANICI LİSTESİ", SwingConstants.CENTER);
        lblKL.setBounds(185, 11, 570, 45);
        lblKL.setOpaque(true);
        lblKL.setBackground(new Color(32, 32, 32));
        lblKL.setForeground(Color.WHITE);
        lblKL.setFont(new Font("Tahoma", Font.BOLD, 16));
        contentPane.add(lblKL);

        btnIletisimGuncelle = new JButton("Numara Güncelle");
        btnIletisimGuncelle.setBounds(10, 172, 165, 30);
        contentPane.add(btnIletisimGuncelle);

        btnSil = new JButton("Sil");
        btnSil.setBounds(10, 252, 165, 30);
        contentPane.add(btnSil);

        btnExit = new JButton("Geri Dön");
        btnExit.addActionListener(new BtnExit());
        btnExit.setBounds(10, 365, 165, 30);
        contentPane.add(btnExit);

        btnKullaniciGuncelle = new JButton("Kullanıcı adı Güncelle");
        btnKullaniciGuncelle.setBounds(10, 211, 165, 30);
        contentPane.add(btnKullaniciGuncelle);

        btnIletisimGuncelle.addActionListener(new BtnIletisimGuncelle());
        btnKullaniciGuncelle.addActionListener(new BtnKullaniciGuncelle());
        btnSil.addActionListener(new BtnSil());
        loadTable();
        setVisible(true);
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> users = db.readFile("db/user_info.txt");
        for (String[] parts : users) {
            if (parts[6].equals("1")) parts[6] = "Admin";
            if (parts[6].equals("0")) parts[6] = "Kullanıcı";
            Object[] row = {parts[0], parts[1], parts[2], parts[3], parts[4], parts[6]};
            tableModel.addRow(row);
        }
    }

    private class BtnSil implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableKullanici.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Lütfen tablodan silinecek bir kullanıcı seçin!");
                return;
            }

            String selectedID = tableModel.getValueAt(selectedRow, 0).toString();
            String selectedNumara = tableModel.getValueAt(selectedRow, 1).toString();
            String selectedIsim = tableModel.getValueAt(selectedRow, 2).toString();
            String selectedSoyisim = tableModel.getValueAt(selectedRow, 3).toString();
            String selectedKullanici = tableModel.getValueAt(selectedRow, 4).toString();
            String selectedRole = tableModel.getValueAt(selectedRow, 5).toString();

            if (selectedRole.equals("Admin")) {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Bu işlem için yetkiniz yok!");
                return;
            }

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> users = db.readFile("db/user_info.txt");
            ArrayList<String[]> linesToKeep = new ArrayList<>();
            boolean deleted = false;

            for (String[] parts : users) {
                if (parts[0].equals(selectedID) && parts[1].equals(selectedNumara) &&
                    parts[2].equals(selectedIsim) && parts[3].equals(selectedSoyisim) &&
                    parts[4].equals(selectedKullanici)) {
                    deleted = true;
                } else {
                    linesToKeep.add(parts);
                }
            }

            if (deleted) {
                db.writeFile("db/user_info.txt", linesToKeep);
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Kullanıcı başarıyla silindi.");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Hata: Silinecek kayıt dosyada bulunamadı.");
            }
        }
    }

    private class BtnIletisimGuncelle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableKullanici.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Lütfen tablodan bir kullanıcı seçin!");
                return;
            }

            String selectedID = tableModel.getValueAt(selectedRow, 0).toString();
            String selectedNumara = tableModel.getValueAt(selectedRow, 1).toString();
            String selectedIsim = tableModel.getValueAt(selectedRow, 2).toString();
            String selectedSoyisim = tableModel.getValueAt(selectedRow, 3).toString();
            String selectedKullanici = tableModel.getValueAt(selectedRow, 4).toString();

            String yeniNumara = JOptionPane.showInputDialog(UserManagementFrame.this, selectedIsim + " " + selectedSoyisim + " için yeni iletişim numarasını giriniz:", selectedNumara);

            if (yeniNumara == null || yeniNumara.trim().isEmpty()) return;

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> users = db.readFile("db/user_info.txt");
            boolean updated = false;

            for (String[] parts : users) {
                if (parts[0].equals(selectedID) && parts[1].equals(selectedNumara) &&
                    parts[2].equals(selectedIsim) && parts[3].equals(selectedSoyisim) &&
                    parts[4].equals(selectedKullanici)) {
                    parts[1] = yeniNumara;
                    updated = true;
                }
            }

            if (updated) {
                db.writeFile("db/user_info.txt", users);
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Kullanıcı iletişim bilgisi güncellendi!");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Hata: Seçilen kayıt bulunamadı.");
            }
        }
    }

    private class BtnKullaniciGuncelle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableKullanici.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Lütfen tablodan bir kullanıcı seçin!");
                return;
            }

            String selectedID = tableModel.getValueAt(selectedRow, 0).toString();
            String selectedIletisim = tableModel.getValueAt(selectedRow, 1).toString();
            String selectedIsim = tableModel.getValueAt(selectedRow, 2).toString();
            String selectedSoyisim = tableModel.getValueAt(selectedRow, 3).toString();
            String selectedKullanici = tableModel.getValueAt(selectedRow, 4).toString();

            String yeniKullanici = JOptionPane.showInputDialog(UserManagementFrame.this, selectedIsim + " " + selectedSoyisim + " için yeni kullanıcı adını giriniz:", selectedKullanici);

            if (yeniKullanici == null || yeniKullanici.trim().isEmpty()) return;

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> users = db.readFile("db/user_info.txt");
            boolean updated = false;

            for (String[] parts : users) {
                if (parts[0].equals(selectedID) && parts[1].equals(selectedIletisim) &&
                    parts[2].equals(selectedIsim) && parts[3].equals(selectedSoyisim) &&
                    parts[4].equals(selectedKullanici)) {
                    parts[4] = yeniKullanici;
                    updated = true;
                }
            }

            if (updated) {
                db.writeFile("db/user_info.txt", users);
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Kullanıcı adı bilgisi güncellendi!");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(UserManagementFrame.this, "Hata: Seçilen kayıt bulunamadı.");
            }
        }
    }

    private class BtnExit implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            UserManagementFrame.this.dispose();
            new AdminFrame(name, id);
        }
    }

    public static void main(String[] args) {
        new UserManagementFrame("deneme", "100000");
    }
}