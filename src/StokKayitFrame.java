
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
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

public class StokKayitFrame extends JFrame {

	private JPanel contentPane;
    private JLabel lblTur;
    private JLabel lblAdet;
    private JLabel lblGrup;
    private JLabel lblMarka;
    private JLabel lblModel;
    private JButton btnStokKayit;
	private JTextField tfAdet;
	private JComboBox<String> cbGrup;
	private JComboBox<String> cbTur;
	private JComboBox<String> cbMarka;
	private JComboBox<String> cbModel;
	private String id="";

	public StokKayitFrame(String id) {
		this.id=id;
		setTitle("Stok Kayıt");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 265);
        setResizable(false);
		setLocationRelativeTo(null);
        contentPane = new JPanel();
        contentPane.setBackground(Color.decode("#202020"));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
		
		lblTur = new JLabel("Parça Türü", SwingConstants.CENTER);
		lblTur.setForeground(Color.WHITE);
		lblTur.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblTur.setBounds(23, 49, 70, 25);
		contentPane.add(lblTur);
		
		lblAdet = new JLabel("Adet", SwingConstants.CENTER);
		lblAdet.setForeground(Color.WHITE);
		lblAdet.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAdet.setBounds(23, 157, 70, 25);
		contentPane.add(lblAdet);
		
		tfAdet = new JTextField();
		tfAdet.setForeground(Color.WHITE);
		tfAdet.setBackground(Color.GRAY);
		tfAdet.setBounds(105, 158, 319, 25);
        tfAdet.setColumns(10);
        tfAdet.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
            }
        });
		contentPane.add(tfAdet);
		
		
		lblGrup = new JLabel("Parça Grubu", SwingConstants.CENTER);
		lblGrup.setForeground(Color.WHITE);
		lblGrup.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblGrup.setBounds(23, 12, 70, 25);
		contentPane.add(lblGrup);
		
		lblMarka = new JLabel("Marka", SwingConstants.CENTER);
		lblMarka.setForeground(Color.WHITE);
		lblMarka.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblMarka.setBounds(23, 85, 70, 25);
		contentPane.add(lblMarka);
		
		lblModel = new JLabel("Model", SwingConstants.CENTER);
		lblModel.setForeground(Color.WHITE);
		lblModel.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblModel.setBounds(23, 121, 70, 25);
		contentPane.add(lblModel);
		
		btnStokKayit = new JButton("Stoklara ekle");
		btnStokKayit.setBounds(23, 194, 200, 25);
		contentPane.add(btnStokKayit);
		btnStokKayit.addActionListener(new BtnStokKayit());
		
		cbGrup = new JComboBox<>();
		cbGrup.setBounds(105, 13, 319, 25);
		contentPane.add(cbGrup);
		
		cbTur = new JComboBox<>();
		cbTur.setBounds(105, 50, 319, 25);
		contentPane.add(cbTur);
		
		cbMarka = new JComboBox<>();
		cbMarka.setBounds(105, 86, 319, 25);
		contentPane.add(cbMarka);
		
		cbModel = new JComboBox<>();
		cbModel.setBounds(105, 122, 319, 25);
		contentPane.add(cbModel);

		setVisible(true);
		loadCB();

	}
	
	protected void loadCB() {
    	cbGrup.removeAllItems();
    	cbTur.removeAllItems();
    	cbMarka.removeAllItems();
    	cbModel.removeAllItems();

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
	
	private class BtnStokKayit implements ActionListener{
    	public void actionPerformed(ActionEvent evt){
	        String selectedGrup = (String) cbGrup.getSelectedItem();
	        String selectedTur = (String) cbTur.getSelectedItem();
	        String selectedMarka = (String) cbMarka.getSelectedItem();
	        String selectedModel = (String) cbModel.getSelectedItem();
	        String miktarStr = tfAdet.getText();
	        int miktar = 0;

	        if (miktarStr.isEmpty()) {
 	           JOptionPane.showMessageDialog(StokKayitFrame.this, "Lütfen adet giriniz!");
	            return;
	        }

	        try {
	            miktar = Integer.parseInt(miktarStr);
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(StokKayitFrame.this, "Adet sayısal olmalıdır!");
	            return;
	        }

	        ArrayList<String[]> rows = new ArrayList<>();
	        boolean updated = false;

	        DatabaseManager db = DatabaseManager.getInstance();
			ArrayList<String[]> allRows = db.readFile("db/stock_info.txt");
			for (String[] parts : allRows) {
			    if (parts.length >= 6) {
			        if (parts[0].equals(id) && parts[1].equals(selectedGrup) && parts[2].equals(selectedTur) && parts[3].equals(selectedMarka) && parts[4].equals(selectedModel)) {
			            int existingAmount = Integer.parseInt(parts[5]);
			            parts[5] = String.valueOf(existingAmount + miktar);
			            updated = true;
			        }
			    }
			    rows.add(parts);
			}
		

	        if (!updated) {
	            String[] newRow = {id, selectedGrup, selectedTur, selectedMarka, selectedModel, String.valueOf(miktar)};
	            rows.add(newRow);
	        }

			if(selectedGrup.isBlank()){
				JOptionPane.showMessageDialog(StokKayitFrame.this, "Grup seçimi yapınız!");
			}
			else{
				if(selectedTur.isBlank()){
					JOptionPane.showMessageDialog(StokKayitFrame.this, "Tür seçimi yapınız!");
				}
				else{
					if(selectedMarka.isBlank()){
						JOptionPane.showMessageDialog(StokKayitFrame.this, "Marka seçimi yapınız!");
					}
					else{
						if(selectedModel.isBlank()){
							JOptionPane.showMessageDialog(StokKayitFrame.this, "Model seçimi yapınız!");
						}
						else{
							db.writeFile("db/stock_info.txt", rows);
							JOptionPane.showMessageDialog(StokKayitFrame.this, "Stok güncellemesi başarılı!");
							StokSubject.getInstance().bildirimGonder("Stok güncellendi: " + selectedGrup + " - " + selectedTur + " - " + selectedMarka + " - " + selectedModel);
							StokKayitFrame.this.dispose();
						}
					}
				}
			}   
    	}
	}

	public static void main(String[] args) {
		new StokKayitFrame("100");
	}
}
