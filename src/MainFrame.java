
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainFrame extends JFrame implements StokObserver {
    private JFrame mainFrame;
    private JLabel lblTamir;
    private JLabel lblBugun;
    private JLabel lblHG;
    private JLabel lblTitle;
    private JButton btnStokKayit;
    private JButton btnMusteriKayit;
    private JButton btnCihazKayit;
    private JButton btnCikis;
    private JButton btnYenile;
    private JButton btnStok;
    private JButton btnMusteriBilgileri;
    private JButton btnBekleyenCihaz;
    private JPanel panelCenter;
    private int yeniGelen;
    private int tamirde;
    private String id;

    public MainFrame(String name,String id){
        this.id=id;
        mainFrame = new JFrame();
        mainFrame.setTitle("T-TEK Takip");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(510,300);
        mainFrame.setResizable(false);
        mainFrame.getContentPane().setLayout(null);
        mainFrame.getContentPane().setBackground(Color.decode("#202020"));
        
        btnStokKayit = new JButton("Stok Kayıt");
        btnStokKayit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
        	new StokKayitFrame(id);
            }
        });
        btnStokKayit.setBounds(20, 43, 140, 25);
        mainFrame.getContentPane().add(btnStokKayit);
        
        btnMusteriKayit = new JButton("Müşteri Kayıt");
        btnMusteriKayit.setBounds(180, 43, 140, 25);
        mainFrame.getContentPane().add(btnMusteriKayit);
        btnMusteriKayit.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                new MusteriKayitFrame(id);
        	}
        });
        
        btnCihazKayit = new JButton("Cihaz Kayıt");
        btnCihazKayit.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new CihazKayitFrame(id);
        	}
        });
        btnCihazKayit.setBounds(340, 43, 140, 25);
        mainFrame.getContentPane().add(btnCihazKayit);
        
        btnCikis = new JButton("Çıkış");
        btnCikis.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                mainFrame.dispose();
                new LoginFrame();
        	}
        });
        btnCikis.setBounds(340, 223, 140, 25);
        mainFrame.getContentPane().add(btnCikis);
        
        lblHG = new JLabel("Hoş Geldin "+name);
        lblHG.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblHG.setForeground(new Color(255, 255, 255));
        lblHG.setBounds(20, 221, 319, 20);
        mainFrame.getContentPane().add(lblHG);
        
        panelCenter = new JPanel();
        panelCenter.setLayout(null);
        panelCenter.setBounds(20, 80, 460, 130);
        panelCenter.setBackground(Color.GRAY);
        mainFrame.getContentPane().add(panelCenter);

        lblTitle = new JLabel("Genel Durum", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(0, 0, 460, 25);
        panelCenter.add(lblTitle);

        lblBugun = new JLabel("Bugün gelen cihaz sayısı: " + yeniGelen);
        lblBugun.setForeground(Color.WHITE);
        lblBugun.setBounds(10, 36, 170, 20);
        panelCenter.add(lblBugun);

        lblTamir = new JLabel("Tamirdeki cihaz sayısı: " + tamirde);
        lblTamir.setForeground(Color.WHITE);
        lblTamir.setBounds(10, 67, 170, 20);
        panelCenter.add(lblTamir);
        
        btnYenile = new JButton("Yenile");
        btnYenile.setBounds(10, 96, 89, 23);
        panelCenter.add(btnYenile);
        
        btnStok = new JButton("Stok");
        btnStok.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                new StokFrame(id);
        	}
        });
        btnStok.setBounds(20, 11, 140, 25);
        mainFrame.getContentPane().add(btnStok);
        
        btnMusteriBilgileri = new JButton("Müşteri Bilgileri");
        btnMusteriBilgileri.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new MusteriFrame(id);
        	}
        });
        btnMusteriBilgileri.setBounds(180, 11, 140, 25);
        mainFrame.getContentPane().add(btnMusteriBilgileri);
        
        btnBekleyenCihaz = new JButton("Bekleyen Cihazlar");
        btnBekleyenCihaz.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                new CihazTeslimFrame(id);
        	}
        });
        btnBekleyenCihaz.setBounds(340, 11, 140, 25);
        mainFrame.getContentPane().add(btnBekleyenCihaz);

        ButtonDecorator.decoratePrimary(btnStokKayit);
        ButtonDecorator.decoratePrimary(btnMusteriKayit);
        ButtonDecorator.decoratePrimary(btnCihazKayit);
        ButtonDecorator.decorateSecondary(btnStok);
        ButtonDecorator.decorateSecondary(btnMusteriBilgileri);
        ButtonDecorator.decorateSecondary(btnBekleyenCihaz);
        ButtonDecorator.decorateDanger(btnCikis);
        ButtonDecorator.decorateSecondary(btnYenile);

        mainFrame.setVisible(true);
        btnYenile.addActionListener(new BtnYenile());
        StokSubject.getInstance().addObserver(this);
    }

    private class BtnYenile implements ActionListener{
        public void actionPerformed(ActionEvent evt){
            tamirde=0;
            yeniGelen=0;
            LocalDateTime bugun = LocalDateTime.now();
            String tarihBilgisi = bugun.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

            try (BufferedReader br = new BufferedReader(new FileReader("db/on_repair_device_info.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    
                    String[] parts = line.split(",");
                    
                    if (id.equals(parts[0])) {
                        tamirde++;
                    }
                    if (id.equals(parts[0]) && tarihBilgisi.equals(parts[7])) {
                        yeniGelen++;
                    }
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }

            lblTamir.setText("Tamirdeki cihaz sayısı: " + tamirde);
            lblBugun.setText("Bugün gelen cihaz sayısı: " + yeniGelen);
        }
    }
    
    public void stokGuncellendi(String mesaj) {
        javax.swing.JOptionPane.showMessageDialog(mainFrame, mesaj);
    }
    public static void main(String[] args) {
        new MainFrame("deneme","100");
    }
}