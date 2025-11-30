package aracKiralamaSistemi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.time.Year;

public class AracIslemleri extends JPanel {
    private JTable aracTable;
    private DefaultTableModel tableModel;
    private JTextField tfPlaka, tfMarka, tfModel, tfPaket, tfYil, tfKM, tfFiyat;
    private JComboBox<String> cbYakit, cbVites;
    private JCheckBox cbMusait, cbKirada;
    private JTextField tfSearch;
    private static final String FILE_PATH = "C:\\Users\\hakan\\OneDrive\\Masaüstü\\kullanici\\araci.txt";

    public AracIslemleri() {
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc;



        GridBagConstraints gbcPlaka = new GridBagConstraints();
        gbcPlaka.insets = new Insets(10, 5, 5, 5);
        gbcPlaka.fill = GridBagConstraints.HORIZONTAL;
        gbcPlaka.gridx = 0;
        gbcPlaka.gridy = 0;
        formPanel.add(new JLabel("Plaka:"), gbcPlaka);
        gbcPlaka.gridx = 1;
        tfPlaka = new JTextField(10);
        formPanel.add(tfPlaka, gbcPlaka);

        // Marka
        GridBagConstraints gbcMarka = new GridBagConstraints();
        gbcMarka.insets = new Insets(10, 5, 5, 5);
        gbcMarka.gridx = 0;
        gbcMarka.gridy = 1;
        formPanel.add(new JLabel("Marka:"), gbcMarka);
        gbcMarka.gridx = 1;
        tfMarka = new JTextField(10);
        formPanel.add(tfMarka, gbcMarka);

        // Model
        GridBagConstraints gbcModel = new GridBagConstraints();
        gbcModel.insets = new Insets(10, 5, 5, 5);
        gbcModel.gridx = 0;
        gbcModel.gridy = 2;
        formPanel.add(new JLabel("Model:"), gbcModel);
        gbcModel.gridx = 1;
        tfModel = new JTextField(10);
        formPanel.add(tfModel, gbcModel);

        // Paket
        GridBagConstraints gbcPaket = new GridBagConstraints();
        gbcPaket.insets = new Insets(10, 5, 5, 5);
        gbcPaket.gridx = 0;
        gbcPaket.gridy = 3;
        formPanel.add(new JLabel("Paket:"), gbcPaket);
        gbcPaket.gridx = 1;
        tfPaket = new JTextField(10);
        formPanel.add(tfPaket, gbcPaket);

        // Yıl
        GridBagConstraints gbcYil = new GridBagConstraints();
        gbcYil.insets = new Insets(10, 5, 5, 5);
        gbcYil.gridx = 0;
        gbcYil.gridy = 4;
        formPanel.add(new JLabel("Yıl:"), gbcYil);
        gbcYil.gridx = 1;
        tfYil = new JTextField(10);
        formPanel.add(tfYil, gbcYil);

        // KM
        GridBagConstraints gbcKM = new GridBagConstraints();
        gbcKM.insets = new Insets(10, 5, 5, 5);
        gbcKM.gridx = 0;
        gbcKM.gridy = 5;
        formPanel.add(new JLabel("KM:"), gbcKM);
        gbcKM.gridx = 1;
        tfKM = new JTextField(10);
        formPanel.add(tfKM, gbcKM);

        // Fiyat
        GridBagConstraints gbcFiyat = new GridBagConstraints();
        gbcFiyat.insets = new Insets(10, 5, 5, 5);
        gbcFiyat.gridx = 0;
        gbcFiyat.gridy = 6;
        formPanel.add(new JLabel("Fiyat:"), gbcFiyat);
        gbcFiyat.gridx = 1;
        tfFiyat = new JTextField(10);
        formPanel.add(tfFiyat, gbcFiyat);

        // Yakıt
        GridBagConstraints gbcYakit = new GridBagConstraints();
        gbcYakit.insets = new Insets(10, 5, 5, 5);
        gbcYakit.gridx = 0;
        gbcYakit.gridy = 7;
        formPanel.add(new JLabel("Yakıt:"), gbcYakit);
        gbcYakit.gridx = 1;
        cbYakit = new JComboBox<>(new String[]{"Benzin", "Dizel", "Elektrik"});
        formPanel.add(cbYakit, gbcYakit);

        // Vites
        GridBagConstraints gbcVites = new GridBagConstraints();
        gbcVites.insets = new Insets(10, 5, 5, 5);
        gbcVites.gridx = 0;
        gbcVites.gridy = 8;
        formPanel.add(new JLabel("Vites:"), gbcVites);
        gbcVites.gridx = 1;
        cbVites = new JComboBox<>(new String[]{"Manuel", "Otomatik"});
        formPanel.add(cbVites, gbcVites);
        
        
        

        

        // Durum
        GridBagConstraints gbcDurum = new GridBagConstraints();
        gbcDurum.insets = new Insets(10, 5, 5, 5);
        gbcDurum.gridx = 0;
        gbcDurum.gridy = 10;
        formPanel.add(new JLabel("Durum:"), gbcDurum);
        gbcDurum.gridx = 1;
        JPanel durumPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbMusait = new JCheckBox("Müsait");
        cbKirada = new JCheckBox("Kullanım Dışı"); // Kirada
        durumPanel.add(cbMusait);
        durumPanel.add(cbKirada);
        formPanel.add(durumPanel, gbcDurum);
        
        cbMusait.addActionListener(e -> {
            if (cbMusait.isSelected()) {
                cbKirada.setSelected(false);
            }
        });

        cbKirada.addActionListener(e -> {
            if (cbKirada.isSelected()) {
                cbMusait.setSelected(false);
            }
        });
        
        
     // Arama çubuğunu formPanel içinde yerleştiriyoruz
        GridBagConstraints gbcSearch = new GridBagConstraints();
        gbcSearch.insets = new Insets(10, 5, 5, 5);
        gbcSearch.gridx = 0;
        gbcSearch.gridy = 11;  // Yeni satırda olacak
        formPanel.add(new JLabel("Ara:"), gbcSearch);
        gbcSearch.gridx = 1;
        tfSearch = new JTextField(15);
        formPanel.add(tfSearch, gbcSearch);

        add(formPanel, BorderLayout.WEST);

        // Tablo oluşturma
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{"Plaka", "Marka", "Model", "Paket", "Yıl", "Yakıt", "Vites", "KM", "Fiyat", "Durum"});
        aracTable = new JTable(tableModel){
        	@Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tüm hücreler düzenlenemez
            }
        };
        
        aracTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
            	int selectedRow = aracTable.getSelectedRow();
            	if (selectedRow != -1) {
            	    // Görüntüleme indeksini model indeksine dönüştür
            	    int modelIndex = aracTable.convertRowIndexToModel(selectedRow);

            	    // Model indeksine göre tablo verilerini al
            	    tfPlaka.setText(tableModel.getValueAt(modelIndex, 0).toString());
            	    tfMarka.setText(tableModel.getValueAt(modelIndex, 1).toString());
            	    tfModel.setText(tableModel.getValueAt(modelIndex, 2).toString());
            	    tfPaket.setText(tableModel.getValueAt(modelIndex, 3).toString());
            	    tfYil.setText(tableModel.getValueAt(modelIndex, 4).toString());
            	    tfKM.setText(tableModel.getValueAt(modelIndex, 7).toString());
            	    tfFiyat.setText(tableModel.getValueAt(modelIndex, 8).toString());
            	    cbYakit.setSelectedItem(tableModel.getValueAt(modelIndex, 5).toString());
            	    cbVites.setSelectedItem(tableModel.getValueAt(modelIndex, 6).toString());
            	    String durum = tableModel.getValueAt(modelIndex, 9).toString();
            	    cbMusait.setSelected(durum.equals("Müsait"));
            	    cbKirada.setSelected(durum.equals("Kullanım Dışı"));
            	}

            }
        });
        
 
        
        
        // siralama
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        aracTable.setRowSorter(sorter);
        
        JScrollPane tableScrollPane = new JScrollPane(aracTable);
        add(tableScrollPane, BorderLayout.CENTER);
        
        
     // Arama çubuğuna filtreleme özelliği ekle
        tfSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filterTable();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filterTable();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filterTable();
            }

            private void filterTable() {
                String searchText = tfSearch.getText().toLowerCase();
                if (searchText.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));
                }
            }
        });
        
        

        // Buton paneli
        JPanel buttonPanel = new JPanel();
        JButton btnKaydet = new JButton("Kaydet");
        JButton btnDüzenle = new JButton("Düzenle");
        JButton btnSil = new JButton("Sil");
        JButton btnReset = new JButton("Sıfırla"); // Reset butonunu ekledik

        // Kaydet butonu
        btnKaydet.addActionListener(e -> {
        	if (!aracBilgisiDogrula(false)) return;
            String plaka = tfPlaka.getText();
            String marka = tfMarka.getText();
            String model = tfModel.getText();
            String paket = tfPaket.getText();
            String yil = tfYil.getText();
            String km = tfKM.getText();
            String fiyat = tfFiyat.getText();
            String yakit = (String) cbYakit.getSelectedItem();
            String vites = (String) cbVites.getSelectedItem();
            String durum = cbMusait.isSelected() ? "Müsait" : cbKirada.isSelected() ? "Kullanım Dışı" : "Mevcut Değil";

            tableModel.addRow(new Object[]{plaka, marka, model, paket, yil, yakit, vites, km, fiyat, durum});
            saveToFile(); // Veriyi tabloya ekledikten sonra dosyaya kaydet
            resetForm();
        });

        // Düzenle butonu
     
        btnDüzenle.addActionListener(e -> {
            int selectedRow = aracTable.getSelectedRow();
            if (selectedRow != -1) {
                if (!aracBilgisiDogrula(true)) return;

                // Seçilen satırı yeni değerlerle güncelle
                tableModel.setValueAt(tfPlaka.getText(), selectedRow, 0);
                tableModel.setValueAt(tfMarka.getText(), selectedRow, 1);
                tableModel.setValueAt(tfModel.getText(), selectedRow, 2);
                tableModel.setValueAt(tfPaket.getText(), selectedRow, 3);
                tableModel.setValueAt(tfYil.getText(), selectedRow, 4);
                tableModel.setValueAt(tfKM.getText(), selectedRow, 7);
                tableModel.setValueAt(tfFiyat.getText(), selectedRow, 8);
                tableModel.setValueAt(cbYakit.getSelectedItem(), selectedRow, 5);
                tableModel.setValueAt(cbVites.getSelectedItem(), selectedRow, 6);
                
                // Durum sütununu güncelle
                String durum = cbMusait.isSelected() ? "Müsait" : cbKirada.isSelected() ? "Kullanım Dışı" : "Mevcut Değil";
                tableModel.setValueAt(durum, selectedRow, 9);

                saveToFile(); // Değişiklikleri dosyaya kaydet
                resetForm(); // Form alanlarını sıfırla
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen düzenlemek için bir satır seçin.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            }
        });

        
        
        
     
        btnReset.addActionListener(e -> resetForm());


        
        

        // Sil butonu
        btnSil.addActionListener(e -> {
            int selectedRow = aracTable.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
                saveToFile(); // Tablodaki veriyi sildikten sonra dosyayı güncelle
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen silmek için bir satır seçin.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            }
        });

        buttonPanel.add(btnKaydet);
        buttonPanel.add(btnDüzenle);
        buttonPanel.add(btnSil);
        buttonPanel.add(btnReset);
        add(buttonPanel, BorderLayout.SOUTH);

        loadFromFile(); // Uygulama açıldığında dosyadan verileri yükle
    }
    
    
    private boolean plakaDogruMu(String plaka) {
        
    	String regex = "^[0-9]{2}[A-Z]{1,3}[0-9]{1,4}$";

        if (!plaka.matches(regex)) {
            JOptionPane.showMessageDialog(this, "Lütfen geçerli bir plaka formatı girin (örn: 01 T 0208).", 
                                          "Uyarı", JOptionPane.WARNING_MESSAGE);
            return false;  // Geçersiz plaka formatı
        }
        return true;  // Geçerli plaka formatı
    }
    
    
    
    private boolean isValidString(String input) {
        // Boşluk veya sayısal değer içeriyorsa false döner
        return input.matches("[a-z]+");
    }

    
    
    
    private boolean aracBilgisiDogrula(boolean isUpdate) {
        // Alanlarda boşluk kontrolü
        if (tfPlaka.getText().contains(" ") || tfMarka.getText().contains(" ") || tfModel.getText().contains(" ") ||
            tfPaket.getText().contains(" ") || tfYil.getText().contains(" ") || tfKM.getText().contains(" ") || tfFiyat.getText().contains(" ")) {
            JOptionPane.showMessageDialog(this, "Lütfen boşluk karakteri kullanmayın.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        // Diğer doğrulama işlemleri
        if (tfPlaka.getText().isEmpty() || tfMarka.getText().isEmpty() || tfModel.getText().isEmpty() ||
            tfPaket.getText().isEmpty() || tfYil.getText().isEmpty() || tfKM.getText().isEmpty() || tfFiyat.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        
        // Marka, Model ve Paket alanlarını küçük harf ve sayılar için doğrulama
        if (!tfMarka.getText().matches("[a-z0-9]+") || 
            !tfModel.getText().matches("[a-z0-9]+") || 
            !tfPaket.getText().matches("[a-z0-9]+")) {
            JOptionPane.showMessageDialog(this, 
                "Marka, Model ve Paket sadece küçük harflerden ve sayılardan oluşabilir.", 
                "Uyarı", 
                JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        // Plaka kontrolü
        if (!plakaDogruMu(tfPlaka.getText())) {
            return false;
        }

        try {
            int yil = Integer.parseInt(tfYil.getText());
            int km = Integer.parseInt(tfKM.getText());
            double fiyat = Double.parseDouble(tfFiyat.getText());

            int currentYear = Year.now().getValue(); // Şu anki yılı alıyoruz.

            if (yil <= 1900 || yil > currentYear) {
                JOptionPane.showMessageDialog(this, "Yıl şimdiki yıldan küçük veya eşit olmalıdır.", "Uyarı", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            if (km <= 0 || fiyat <= 0) {
                JOptionPane.showMessageDialog(this, "KM ve Fiyat pozitif bir değer olmalıdır.", "Uyarı", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Yıl, KM ve Fiyat alanlarına geçerli sayısal değerler girilmelidir.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        // Plaka kontrolü
        String plaka = tfPlaka.getText(); // Plakayı formdan al
        if (!isUpdate) { // Eğer güncelleme değilse
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).toString().equals(plaka)) {
                    JOptionPane.showMessageDialog(this, "Bu plaka zaten mevcut!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                    return false;
                }
            }
        } else { // Eğer güncelleme ise
            int selectedRow = aracTable.getSelectedRow();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                // Eğer i seçili satırın indeksi değilse ve plaka değerleri eşitse
                if (i != selectedRow && tableModel.getValueAt(i, 0).toString().equals(plaka)) {
                    JOptionPane.showMessageDialog(this, "Bu plaka zaten mevcut!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                    return false;
                }
            }
        }
        
        return true;
    }



    
    

    private void resetForm() {
        tfPlaka.setText("");
        tfMarka.setText("");
        tfModel.setText("");
        tfPaket.setText("");
        tfYil.setText("");
        tfKM.setText("");
        tfFiyat.setText("");
        cbYakit.setSelectedIndex(0);
        cbVites.setSelectedIndex(0);
        cbMusait.setSelected(false);
        cbKirada.setSelected(false);
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                for (int j = 0; j < tableModel.getColumnCount(); j++) {
                    writer.write(tableModel.getValueAt(i, j).toString());
                    if (j < tableModel.getColumnCount() - 1) writer.write(",");
                }
                writer.newLine();
            }
            JOptionPane.showMessageDialog(this, "Veri başarıyla kaydedildi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Veri kaydı başarısız oldu.", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                tableModel.addRow(values);
            }
            JOptionPane.showMessageDialog(this, "Veriler başarıyla yüklendi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Veri yüklemesi başarısız oldu.", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
}