
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JButton;
import javax.swing.JCheckBox;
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

public class CihazTeslimFrame extends JFrame {

    private JPanel contentPane;
    private JPanel Degisen;
    private JPanel Degisen2;
    private JPanel Degisen3;
    private JPanel Degisen4;
    private JTable table;
    private DefaultTableModel tableModel;
    private JCheckBox cbxIslem;
    private JLabel lblCihazList;
    private JLabel lblDegisen;
    private JLabel lblGrup;
    private JLabel lblTur;
    private JLabel lblDegisen2;
    private JLabel lblGrup2;
    private JLabel lblTur2;
    private JLabel lblDegisen3;
    private JLabel lblGrup3;
    private JLabel lblTur3;
    private JLabel lblDegisen4;
    private JLabel lblGrup4;
    private JLabel lblTur4;
    private JScrollPane scrollPane;
    private JComboBox<String> cbGrup;
    private JComboBox<String> cbTur;
    private JComboBox<String> cbGrup2;
    private JComboBox<String> cbTur2;
    private JComboBox<String> cbGrup3;
    private JComboBox<String> cbTur3;
    private JComboBox<String> cbGrup4;
    private JComboBox<String> cbTur4;
    private JButton btnTeslim;
    private JButton btnYenile;
    private String id;

    public CihazTeslimFrame(String id) {
        this.id = id;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 560);
        setTitle("Tamirdeki Cihazlar");
        setLocationRelativeTo(null);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(32, 32, 32));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        lblCihazList = new JLabel("Tamirdeki Cihazlar");
        lblCihazList.setHorizontalAlignment(SwingConstants.CENTER);
        lblCihazList.setForeground(new Color(255, 255, 255));
        lblCihazList.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblCihazList.setBounds(10, 11, 830, 20);
        contentPane.add(lblCihazList);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 42, 830, 430);
        scrollPane.setBackground(Color.decode("#202020"));
        scrollPane.getViewport().setBackground(Color.decode("#333332"));
        contentPane.add(scrollPane);

        String[] columns = {"Cihaz ID", "Arıza", "Marka", "Model", "İsim", "Soyisim", "Numara", "Getirildiği tarih"};

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(22);
        table.setFont(new Font("Tahoma", Font.PLAIN, 12));
        table.setBackground(Color.decode("#333332"));
        table.setForeground(Color.WHITE);
        table.setGridColor(Color.decode("#444444"));
        table.setSelectionBackground(Color.decode("#555555"));
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setBackground(Color.decode("#444444"));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        scrollPane.setViewportView(table);

        Degisen = new JPanel();
        Degisen.setBackground(new Color(50, 50, 50));
        Degisen.setBounds(850, 42, 220, 100);
        contentPane.add(Degisen);
        Degisen.setLayout(null);

        lblDegisen = new JLabel("Değişen parça 1");
        lblDegisen.setForeground(new Color(255, 255, 255));
        lblDegisen.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblDegisen.setBounds(10, 5, 120, 15);
        Degisen.add(lblDegisen);

        lblGrup = new JLabel("Grup");
        lblGrup.setBounds(10, 35, 46, 22);
        lblGrup.setForeground(new Color(255, 255, 255));
        lblGrup.setFont(new Font("Tahoma", Font.PLAIN, 13));
        Degisen.add(lblGrup);

        cbGrup = new JComboBox<String>();
        cbGrup.setBounds(60, 35, 150, 22);
        Degisen.add(cbGrup);

        cbTur = new JComboBox<String>();
        cbTur.setBounds(60, 65, 150, 22);
        Degisen.add(cbTur);

        lblTur = new JLabel("Tür");
        lblTur.setBounds(10, 65, 46, 22);
        lblTur.setForeground(Color.WHITE);
        lblTur.setFont(new Font("Tahoma", Font.PLAIN, 13));
        Degisen.add(lblTur);

        Degisen2 = new JPanel();
        Degisen2.setLayout(null);
        Degisen2.setBackground(new Color(50, 50, 50));
        Degisen2.setBounds(850, 152, 220, 100);
        contentPane.add(Degisen2);

        lblDegisen2 = new JLabel("Değişen parça 2");
        lblDegisen2.setForeground(Color.WHITE);
        lblDegisen2.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblDegisen2.setBounds(10, 5, 120, 15);
        Degisen2.add(lblDegisen2);

        lblGrup2 = new JLabel("Grup");
        lblGrup2.setForeground(Color.WHITE);
        lblGrup2.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblGrup2.setBounds(10, 35, 46, 22);
        Degisen2.add(lblGrup2);

        cbGrup2 = new JComboBox<String>();
        cbGrup2.setBounds(60, 35, 150, 22);
        Degisen2.add(cbGrup2);

        cbTur2 = new JComboBox<String>();
        cbTur2.setBounds(60, 65, 150, 22);
        Degisen2.add(cbTur2);

        lblTur2 = new JLabel("Tür");
        lblTur2.setForeground(Color.WHITE);
        lblTur2.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblTur2.setBounds(10, 65, 46, 22);
        Degisen2.add(lblTur2);

        Degisen3 = new JPanel();
        Degisen3.setLayout(null);
        Degisen3.setBackground(new Color(50, 50, 50));
        Degisen3.setBounds(850, 262, 220, 100);
        contentPane.add(Degisen3);

        lblDegisen3 = new JLabel("Değişen parça 3");
        lblDegisen3.setForeground(Color.WHITE);
        lblDegisen3.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblDegisen3.setBounds(10, 5, 120, 15);
        Degisen3.add(lblDegisen3);

        lblGrup3 = new JLabel("Grup");
        lblGrup3.setForeground(Color.WHITE);
        lblGrup3.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblGrup3.setBounds(10, 35, 46, 22);
        Degisen3.add(lblGrup3);

        cbGrup3 = new JComboBox<String>();
        cbGrup3.setBounds(60, 35, 150, 22);
        Degisen3.add(cbGrup3);

        cbTur3 = new JComboBox<String>();
        cbTur3.setBounds(60, 65, 150, 22);
        Degisen3.add(cbTur3);

        lblTur3 = new JLabel("Tür");
        lblTur3.setForeground(Color.WHITE);
        lblTur3.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblTur3.setBounds(10, 65, 46, 22);
        Degisen3.add(lblTur3);

        Degisen4 = new JPanel();
        Degisen4.setLayout(null);
        Degisen4.setBackground(new Color(50, 50, 50));
        Degisen4.setBounds(850, 372, 220, 100);
        contentPane.add(Degisen4);

        lblDegisen4 = new JLabel("Değişen parça 4");
        lblDegisen4.setForeground(Color.WHITE);
        lblDegisen4.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblDegisen4.setBounds(10, 5, 120, 15);
        Degisen4.add(lblDegisen4);

        lblGrup4 = new JLabel("Grup");
        lblGrup4.setForeground(Color.WHITE);
        lblGrup4.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblGrup4.setBounds(10, 35, 46, 22);
        Degisen4.add(lblGrup4);

        cbGrup4 = new JComboBox<String>();
        cbGrup4.setBounds(60, 35, 150, 22);
        Degisen4.add(cbGrup4);

        cbTur4 = new JComboBox<String>();
        cbTur4.setBounds(60, 65, 150, 22);
        Degisen4.add(cbTur4);

        lblTur4 = new JLabel("Tür");
        lblTur4.setForeground(Color.WHITE);
        lblTur4.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblTur4.setBounds(10, 65, 46, 22);
        Degisen4.add(lblTur4);

        cbxIslem = new JCheckBox("İşlem Yapıldı");
        cbxIslem.setBounds(850, 485, 110, 23);
        contentPane.add(cbxIslem);

        btnTeslim = new JButton("Teslim Edin");
        btnTeslim.setBounds(965, 485, 105, 23);
        contentPane.add(btnTeslim);

        btnYenile = new JButton("Yenile");
        btnYenile.setBounds(10, 485, 105, 23);
        contentPane.add(btnYenile);

        btnYenile.addActionListener(new BtnYenile());
        btnTeslim.addActionListener(new BtnTeslim());
        loadTable();
        loadCB();
        setVisible(true);
    }

    private void loadCB() {
        cbGrup.removeAllItems();
        cbTur.removeAllItems();
        cbGrup2.removeAllItems();
        cbTur2.removeAllItems();
        cbGrup3.removeAllItems();
        cbTur3.removeAllItems();
        cbGrup4.removeAllItems();
        cbTur4.removeAllItems();

        ArrayList<String> grupList = new ArrayList<>();
        ArrayList<String[]> allRows = new ArrayList<>();

        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> allData = db.readFile("db/device_part_db.txt");
        for (String[] parts : allData) {
            allRows.add(parts);
            if (!grupList.contains(parts[0])) grupList.add(parts[0]);
        }

        Collections.sort(grupList, String.CASE_INSENSITIVE_ORDER);

        for (String g : grupList) cbGrup.addItem(g);
        for (String g : grupList) cbGrup2.addItem(g);
        for (String g : grupList) cbGrup3.addItem(g);
        for (String g : grupList) cbGrup4.addItem(g);

        cbGrup.addActionListener(e -> {
            String selectedGroup = (String) cbGrup.getSelectedItem();
            cbTur.removeAllItems();
            ArrayList<String> filteredTurs = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[0].equals(selectedGroup) && !filteredTurs.contains(row[1])) {
                    filteredTurs.add(row[1]);
                }
            }
            Collections.sort(filteredTurs, String.CASE_INSENSITIVE_ORDER);
            for (String t : filteredTurs) cbTur.addItem(t);
        });

        cbGrup2.addActionListener(e -> {
            String selectedGroup = (String) cbGrup2.getSelectedItem();
            cbTur2.removeAllItems();
            ArrayList<String> filteredTurs = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[0].equals(selectedGroup) && !filteredTurs.contains(row[1])) {
                    filteredTurs.add(row[1]);
                }
            }
            Collections.sort(filteredTurs, String.CASE_INSENSITIVE_ORDER);
            for (String t : filteredTurs) cbTur2.addItem(t);
        });

        cbGrup3.addActionListener(e -> {
            String selectedGroup = (String) cbGrup3.getSelectedItem();
            cbTur3.removeAllItems();
            ArrayList<String> filteredTurs = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[0].equals(selectedGroup) && !filteredTurs.contains(row[1])) {
                    filteredTurs.add(row[1]);
                }
            }
            Collections.sort(filteredTurs, String.CASE_INSENSITIVE_ORDER);
            for (String t : filteredTurs) cbTur3.addItem(t);
        });

        cbGrup4.addActionListener(e -> {
            String selectedGroup = (String) cbGrup4.getSelectedItem();
            cbTur4.removeAllItems();
            ArrayList<String> filteredTurs = new ArrayList<>();
            for (String[] row : allRows) {
                if (row[0].equals(selectedGroup) && !filteredTurs.contains(row[1])) {
                    filteredTurs.add(row[1]);
                }
            }
            Collections.sort(filteredTurs, String.CASE_INSENSITIVE_ORDER);
            for (String t : filteredTurs) cbTur4.addItem(t);
        });
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        ArrayList<String[]> musteriListesi = new ArrayList<>();

        DatabaseManager db = DatabaseManager.getInstance();
        ArrayList<String[]> customers = db.readFile("db/customer_info.txt");
        for (String[] parts : customers) {
            if (id.equals(parts[0])) {
                musteriListesi.add(parts);
            }
        }

        ArrayList<String[]> devices = db.readFile("db/on_repair_device_info.txt");
        for (String[] parts1 : devices) {
            if (id.equals(parts1[0])) {
                String cihazSahibiCID = parts1[5];
                for (String[] musteriParts : musteriListesi) {
                    if (musteriParts[4].equals(cihazSahibiCID)) {
                        Object[] row = {
                            parts1[6], parts1[4], parts1[1], parts1[2],
                            musteriParts[2], musteriParts[3], musteriParts[1], parts1[7]
                        };
                        tableModel.addRow(row);
                        break;
                    }
                }
            }
        }
    }

    private class BtnTeslim implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(CihazTeslimFrame.this, "Lütfen tablodan bir cihaz seçin!");
                return;
            }

            String selectedGrup = (String) cbGrup.getSelectedItem();
            String selectedTur = (String) cbTur.getSelectedItem();
            String selectedGrup2 = (String) cbGrup2.getSelectedItem();
            String selectedTur2 = (String) cbTur2.getSelectedItem();
            String selectedGrup3 = (String) cbGrup3.getSelectedItem();
            String selectedTur3 = (String) cbTur3.getSelectedItem();
            String selectedGrup4 = (String) cbGrup4.getSelectedItem();
            String selectedTur4 = (String) cbTur4.getSelectedItem();

            String selectedCihaz = table.getValueAt(selectedRow, 0).toString();
            String selectedMarka = table.getValueAt(selectedRow, 2).toString();
            String selectedModel = table.getValueAt(selectedRow, 3).toString();

            boolean deleted = false;
            boolean updated = false;

            DatabaseManager db = DatabaseManager.getInstance();

            if (cbxIslem.isSelected()) {
                if (selectedTur == null && selectedTur2 == null && selectedTur3 == null && selectedTur4 == null) {
                    JOptionPane.showMessageDialog(CihazTeslimFrame.this, "En az 1 parça seçimi yapınız!");
                } else {
                    ArrayList<String[]> stockRows = db.readFile("db/stock_info.txt");
                    for (String[] parts : stockRows) {
                        if (parts.length > 5) {
                            int currentAdet = Integer.parseInt(parts[5].trim());
                            if (id.equals(parts[0]) && selectedGrup.equals(parts[1]) && selectedTur.equals(parts[2]) && selectedMarka.equals(parts[3]) && selectedModel.equals(parts[4])) {
                                if (currentAdet > 0) { currentAdet--; updated = true; }
                            }
                            if (id.equals(parts[0]) && selectedGrup2.equals(parts[1]) && selectedTur2.equals(parts[2]) && selectedMarka.equals(parts[3]) && selectedModel.equals(parts[4])) {
                                if (currentAdet > 0) { currentAdet--; updated = true; }
                            }
                            if (id.equals(parts[0]) && selectedGrup3.equals(parts[1]) && selectedTur3.equals(parts[2]) && selectedMarka.equals(parts[3]) && selectedModel.equals(parts[4])) {
                                if (currentAdet > 0) { currentAdet--; updated = true; }
                            }
                            if (id.equals(parts[0]) && selectedGrup4.equals(parts[1]) && selectedTur4.equals(parts[2]) && selectedMarka.equals(parts[3]) && selectedModel.equals(parts[4])) {
                                if (currentAdet > 0) { currentAdet--; updated = true; }
                            }
                            parts[5] = String.valueOf(currentAdet);
                        }
                    }

                    if (updated) {
                        db.writeFile("db/stock_info.txt", stockRows);

                        ArrayList<String[]> deviceRows = db.readFile("db/on_repair_device_info.txt");
                        ArrayList<String[]> linesToKeep = new ArrayList<>();
                        for (String[] parts : deviceRows) {
                            if (selectedCihaz.equals(parts[6])) {
                                deleted = true;
                            } else {
                                linesToKeep.add(parts);
                            }
                        }

                        if (deleted) {
                            db.writeFile("db/on_repair_device_info.txt", linesToKeep);
                            JOptionPane.showMessageDialog(CihazTeslimFrame.this, selectedCihaz + " ID'li cihaz başarıyla teslim edildi.");
                            loadTable();
                        } else {
                            JOptionPane.showMessageDialog(CihazTeslimFrame.this, "Hata: Cihaz tamir listesinde bulunamadı.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(CihazTeslimFrame.this, "Stok bulunamadı veya yetersiz!");
                    }
                }
            } else {
                ArrayList<String[]> deviceRows = db.readFile("db/on_repair_device_info.txt");
                ArrayList<String[]> linesToKeep = new ArrayList<>();
                for (String[] parts : deviceRows) {
                    if (selectedCihaz.equals(parts[6])) {
                        deleted = true;
                    } else {
                        linesToKeep.add(parts);
                    }
                }

                if (deleted) {
                    db.writeFile("db/on_repair_device_info.txt", linesToKeep);
                    JOptionPane.showMessageDialog(CihazTeslimFrame.this, selectedCihaz + " ID'li cihaz başarıyla teslim edildi.");
                    loadTable();
                } else {
                    JOptionPane.showMessageDialog(CihazTeslimFrame.this, "Hata: Silinecek kayıt dosyada bulunamadı.");
                }
            }
        }
    }

    private class BtnYenile implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            loadTable();
        }
    }

    public static void main(String[] args) {
        new CihazTeslimFrame("100");
    }
}