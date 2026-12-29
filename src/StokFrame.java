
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class StokFrame extends JFrame {

    private JPanel contentPane;
    private JTable tableStok;
    private JLabel lblSL;
    private JLabel lblGrup;
    private JLabel lblMarka;
    private JLabel lblModel;
    private JLabel lblTur;
    private JButton btnGuncelle;
    private JButton btnAra;
    private JButton btnSil;
    private JButton btnSifirla;
    private JScrollPane scrollPane;
    private DefaultTableModel tableModel;
    private JComboBox<String> cbGrup;
    private JComboBox<String> cbTur;
    private JComboBox<String> cbMarka;
    private JComboBox<String> cbModel;
    private String id;

    public StokFrame(String id) {
        this.id = id;

        setTitle("Stok");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1540, 512);
        setResizable(false);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#202020"));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        String[] columns = {"Grup", "Tür", "Marka", "Model", "Adet"};

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableStok = new JTable(tableModel);
        tableStok.setRowHeight(22);
        tableStok.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tableStok.setBackground(Color.decode("#333332"));
        tableStok.setForeground(Color.WHITE);
        tableStok.setGridColor(Color.decode("#444444"));
        tableStok.setSelectionBackground(Color.decode("#555555"));
        tableStok.setSelectionForeground(Color.WHITE);

        tableStok.getTableHeader().setBackground(Color.decode("#444444"));
        tableStok.getTableHeader().setForeground(Color.WHITE);
        tableStok.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));

        scrollPane = new JScrollPane(tableStok);
        scrollPane.setBounds(10, 45, 1499, 368);
        scrollPane.setBackground(Color.decode("#202020"));
        scrollPane.getViewport().setBackground(Color.decode("#333332"));
        contentPane.add(scrollPane);

        lblSL = new JLabel("STOK LİSTESİ", SwingConstants.CENTER);
        lblSL.setBounds(15, 0, 1494, 45);
        lblSL.setOpaque(true);
        lblSL.setBackground(new Color(32, 32, 32));
        lblSL.setForeground(Color.WHITE);
        lblSL.setFont(new Font("Tahoma", Font.BOLD, 16));
        contentPane.add(lblSL);

        lblGrup = new JLabel("Grup:", SwingConstants.CENTER);
        lblGrup.setBounds(10, 424, 60, 25);
        lblGrup.setForeground(Color.WHITE);
        lblGrup.setFont(new Font("Tahoma", Font.PLAIN, 13));
        contentPane.add(lblGrup);

        cbGrup = new JComboBox<>();
        cbGrup.setBounds(70, 424, 175, 25);
        cbGrup.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cbGrup.setBackground(Color.decode("#444444"));
        cbGrup.setForeground(Color.WHITE);
        contentPane.add(cbGrup);

        lblMarka = new JLabel("Marka:", SwingConstants.CENTER);
        lblMarka.setBounds(480, 424, 60, 25);
        lblMarka.setForeground(Color.WHITE);
        lblMarka.setFont(new Font("Tahoma", Font.PLAIN, 13));
        contentPane.add(lblMarka);

        cbMarka = new JComboBox<>();
        cbMarka.setBounds(540, 424, 175, 25);
        cbMarka.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cbMarka.setBackground(Color.decode("#444444"));
        cbMarka.setForeground(Color.WHITE);
        contentPane.add(cbMarka);

        btnGuncelle = new JButton("Miktar Güncelle");
        btnGuncelle.setBounds(1244, 424, 125, 25);
        btnGuncelle.setBackground(Color.decode("#555555"));
        btnGuncelle.setForeground(Color.WHITE);
        contentPane.add(btnGuncelle);

        btnSil = new JButton("Sil");
        btnSil.setBounds(1384, 424, 125, 25);
        btnSil.setBackground(Color.decode("#555555"));
        btnSil.setForeground(Color.WHITE);
        contentPane.add(btnSil);

        btnAra = new JButton("Ara");
        btnAra.setForeground(Color.WHITE);
        btnAra.setBackground(new Color(85, 85, 85));
        btnAra.setBounds(960, 424, 125, 25);
        contentPane.add(btnAra);

        lblModel = new JLabel("Model:", SwingConstants.CENTER);
        lblModel.setForeground(Color.WHITE);
        lblModel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblModel.setBounds(715, 424, 60, 25);
        contentPane.add(lblModel);

        cbModel = new JComboBox<String>();
        cbModel.setForeground(Color.WHITE);
        cbModel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cbModel.setBackground(new Color(68, 68, 68));
        cbModel.setBounds(775, 424, 175, 25);
        contentPane.add(cbModel);

        lblTur = new JLabel("Tür", SwingConstants.CENTER);
        lblTur.setForeground(Color.WHITE);
        lblTur.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblTur.setBounds(245, 424, 60, 25);
        contentPane.add(lblTur);

        cbTur = new JComboBox<String>();
        cbTur.setForeground(Color.WHITE);
        cbTur.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cbTur.setBackground(new Color(68, 68, 68));
        cbTur.setBounds(305, 424, 175, 25);
        contentPane.add(cbTur);

        btnSifirla = new JButton("Aramayı Sıfırla");
        btnSifirla.setForeground(Color.WHITE);
        btnSifirla.setBackground(new Color(85, 85, 85));
        btnSifirla.setBounds(1099, 424, 125, 25);
        contentPane.add(btnSifirla);

        btnGuncelle.addActionListener(new BtnGuncelle());
        btnSil.addActionListener(new BtnSil());
        btnAra.addActionListener(new BtnAra());
        btnSifirla.addActionListener(new BtnSifirla());
        loadCb();
        loadTable();
        setVisible(true);
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> rows = db.readFile("db/stock_info.txt");
        for (String[] parts : rows) {
            if (id.equals(parts[0])) {
                Object[] row = {parts[1], parts[2], parts[3], parts[4], parts[5]};
                tableModel.addRow(row);
            }
        }
    }

    private void loadCb() {
        cbGrup.removeAllItems();
        cbTur.removeAllItems();
        cbMarka.removeAllItems();
        cbModel.removeAllItems();

        ArrayList<String> grupList = new ArrayList<>();
        ArrayList<String> markaList = new ArrayList<>();
        ArrayList<String[]> allRows = new ArrayList<>();

        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> rows = db.readFile("db/stock_info.txt");
        for (String[] parts : rows) {
            if (parts[0].equals(id)) {
                allRows.add(parts);
                if (!grupList.contains(parts[1])) grupList.add(parts[1]);
                if (!markaList.contains(parts[3])) markaList.add(parts[3]);
            }
        }

        Collections.sort(grupList, String.CASE_INSENSITIVE_ORDER);
        Collections.sort(markaList, String.CASE_INSENSITIVE_ORDER);

        for (String g : grupList) cbGrup.addItem(g);
        for (String m : markaList) cbMarka.addItem(m);

        cbGrup.addActionListener(e -> {
            String selectedGrup = (String) cbGrup.getSelectedItem();
            cbTur.removeAllItems();
            ArrayList<String> filteredTurs = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[1].equals(selectedGrup) && !filteredTurs.contains(row[2])) {
                    filteredTurs.add(row[2]);
                }
            }
            Collections.sort(filteredTurs, String.CASE_INSENSITIVE_ORDER);
            for (String t : filteredTurs) cbTur.addItem(t);
        });

        cbMarka.addActionListener(e -> {
            String selectedMarka = (String) cbMarka.getSelectedItem();
            cbModel.removeAllItems();
            ArrayList<String> filteredModels = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[3].equals(selectedMarka) && !filteredModels.contains(row[4])) {
                    filteredModels.add(row[4]);
                }
            }
            Collections.sort(filteredModels, String.CASE_INSENSITIVE_ORDER);
            for (String mo : filteredModels) cbModel.addItem(mo);
        });
    }

    private class BtnGuncelle implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableStok.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(StokFrame.this, "Lütfen tablodan güncellenecek bir ürün seçin!");
                return;
            }

            String selectedGrup = tableModel.getValueAt(selectedRow, 0).toString();
            String selectedTur = tableModel.getValueAt(selectedRow, 1).toString();
            String selectedMarka = tableModel.getValueAt(selectedRow, 2).toString();
            String selectedModel = tableModel.getValueAt(selectedRow, 3).toString();
            String selectedAdet = tableModel.getValueAt(selectedRow, 4).toString();

            String yeniAdetStr = JOptionPane.showInputDialog(StokFrame.this, selectedMarka + " " + selectedModel + " için yeni stok adedini giriniz:", selectedAdet);

            if (yeniAdetStr == null || yeniAdetStr.trim().isEmpty()) return;

            try {
                int yeniAdet = Integer.parseInt(yeniAdetStr);
                DatabaseManager db = DatabaseManager.getInstance();
                ArrayList<String[]> rows = db.readFile("db/stock_info.txt");
                boolean updated = false;

                for (String[] parts : rows) {
                    if (parts[0].equals(id) && parts[1].equals(selectedGrup) &&
                        parts[2].equals(selectedTur) && parts[3].equals(selectedMarka) &&
                        parts[4].equals(selectedModel)) {
                        parts[5] = String.valueOf(yeniAdet);
                        updated = true;
                    }
                }

                if (updated) {
                    db.writeFile("db/stock_info.txt", rows);
                    JOptionPane.showMessageDialog(StokFrame.this, "Stok başarıyla güncellendi!");
                    loadTable();
                } else {
                    JOptionPane.showMessageDialog(StokFrame.this, "Hata: Seçilen kayıt bulunamadı.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(StokFrame.this, "Lütfen geçerli bir sayı giriniz!");
            }
        }
    }

    private class BtnSil implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = tableStok.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(StokFrame.this, "Lütfen tablodan silinecek bir ürün seçin!");
                return;
            }

            String selectedGrup = tableModel.getValueAt(selectedRow, 0).toString();
            String selectedTur = tableModel.getValueAt(selectedRow, 1).toString();
            String selectedMarka = tableModel.getValueAt(selectedRow, 2).toString();
            String selectedModel = tableModel.getValueAt(selectedRow, 3).toString();

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> rows = db.readFile("db/stock_info.txt");
            ArrayList<String[]> linesToKeep = new ArrayList<>();
            boolean deleted = false;

            for (String[] parts : rows) {
                if (parts[0].equals(id) && parts[1].equals(selectedGrup) &&
                    parts[2].equals(selectedTur) && parts[3].equals(selectedMarka) &&
                    parts[4].equals(selectedModel)) {
                    deleted = true;
                } else {
                    linesToKeep.add(parts);
                }
            }

            if (deleted) {
                db.writeFile("db/stock_info.txt", linesToKeep);
                JOptionPane.showMessageDialog(StokFrame.this, "Ürün başarıyla silindi.");
                loadTable();
                loadCb();
            } else {
                JOptionPane.showMessageDialog(StokFrame.this, "Hata: Silinecek kayıt dosyada bulunamadı.");
            }
        }
    }

    private class BtnAra implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            tableModel.setRowCount(0);
            String selectedGrup = (String) cbGrup.getSelectedItem();
            String selectedTur = (String) cbTur.getSelectedItem();
            String selectedMarka = (String) cbMarka.getSelectedItem();
            String selectedModel = (String) cbModel.getSelectedItem();

            DatabaseManager db = DatabaseManager.getInstance();
            ArrayList<String[]> rows = db.readFile("db/stock_info.txt");
            for (String[] parts : rows) {
                if (id.equals(parts[0]) && parts[1].equals(selectedGrup) &&
                    parts[2].equals(selectedTur) && parts[3].equals(selectedMarka) &&
                    parts[4].equals(selectedModel)) {
                    Object[] row = {parts[1], parts[2], parts[3], parts[4], parts[5]};
                    tableModel.addRow(row);
                }
            }
        }
    }

    private class BtnSifirla implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            loadTable();
        }
    }

    public static void main(String[] args) {
        new StokFrame("100");
    }
}