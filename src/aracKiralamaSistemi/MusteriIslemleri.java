package aracKiralamaSistemi;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public class MusteriIslemleri extends JPanel {
    private DefaultTableModel tableModel;
    private HashMap<String, String[]> customerData;
    private static final String FILE_PATH = "C:\\Users\\hakan\\OneDrive\\Masaüstü\\kullanici\\musteri_verileri.txt";
    private JTextField tcField, nameField, surnameField, dobField;
    private JTextField phoneField, emailField, addressField, drivingLicenseField;
    private JTextField vehiclePlateField, rentalStartField, rentalEndField;
    private JTextField totalPriceField;
    private JTextField tfSearch;  // Arama kutusu
    private static int faturaSayaci = 1000;

    public MusteriIslemleri() {
        setLayout(new BorderLayout());
        
        
        customerData = new HashMap<>();
        
 
        // Üst panel: Kişisel ve iletişim bilgileri
        JPanel formPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel personalInfoPanel = new JPanel(new GridLayout(4, 2, 10, 35));  // 5 satır 2 sütun  
        personalInfoPanel.setBorder(BorderFactory.createTitledBorder("Kişisel Bilgiler"));
        personalInfoPanel.add(new JLabel("T.C Kimlik No:"));
        tcField = new JTextField(); // T.C Kimlik No input alanı
        personalInfoPanel.add(tcField);
        personalInfoPanel.add(new JLabel("İsim:"));
        nameField = new JTextField();
        personalInfoPanel.add(nameField);
        personalInfoPanel.add(new JLabel("Soyisim:"));
        surnameField = new JTextField();
        personalInfoPanel.add(surnameField);
        personalInfoPanel.add(new JLabel("Doğum Tarihi (YYYY-AA-GG):"));
        dobField = new JTextField();
        personalInfoPanel.add(dobField);

        JPanel contactInfoPanel = new JPanel(new GridLayout(4, 2, 10, 35));  // 4 satır 
        contactInfoPanel.setBorder(BorderFactory.createTitledBorder("İletişim Bilgileri")); 
        contactInfoPanel.add(new JLabel("Cep Telefonu:"));
        phoneField = new JTextField();
        contactInfoPanel.add(phoneField);
        contactInfoPanel.add(new JLabel("E-mail:"));
        emailField = new JTextField();
        contactInfoPanel.add(emailField);
        contactInfoPanel.add(new JLabel("Adres:"));
        addressField = new JTextField();
        contactInfoPanel.add(addressField);
        contactInfoPanel.add(new JLabel("Ehliyet No:"));
        drivingLicenseField = new JTextField();
        contactInfoPanel.add(drivingLicenseField);
        
        
     // Kiralama Bilgileri
        JPanel rentalInfoPanel = new JPanel(new GridLayout(4, 2, 10, 35));  // 3 satır 2 sütun
        rentalInfoPanel.setBorder(BorderFactory.createTitledBorder("Kiralama Bilgileri"));
        rentalInfoPanel.add(new JLabel("Araç Plakası:"));
        vehiclePlateField = new JTextField();
        rentalInfoPanel.add(vehiclePlateField);
        rentalInfoPanel.add(new JLabel("Kira Başlangıç Tarihi:"));
        rentalStartField = new JTextField();
        rentalInfoPanel.add(rentalStartField);
        rentalInfoPanel.add(new JLabel("Kira Bitiş Tarihi:"));
        rentalEndField = new JTextField();
        rentalInfoPanel.add(rentalEndField);
     // Arama kutusu (yeni satır)
        rentalInfoPanel.add(new JLabel("Ara:"));
        JTextField tfSearch = new JTextField();
        rentalInfoPanel.add(tfSearch);
        
        
     
        
        
        
        
        
       
        // Form paneline kişisel ve iletişim bilgileri panellerini ekliyoruz
        formPanel.add(personalInfoPanel);
        formPanel.add(contactInfoPanel);
        formPanel.add(rentalInfoPanel); // Kiralama bilgilerini de ekliyoruz
        add(formPanel, BorderLayout.NORTH); // Form panelini üst kısma ekliyoruz

        // Orta panel: Tablo
        String[] columnNames = {"T.C", "İsim", "Soyisim", "Doğum Tarihi", "Cep Telefonu", "E-mail", "Adres", "Ehliyet No","Araç Plakası", "Kira Başlangıç", "Kira Bitiş","Toplam Tutar"};
        tableModel = new DefaultTableModel(columnNames, 0);
        
        // JTable oluşturuluyor ve model atanıyor
        JTable customerTable = new JTable(tableModel) {
            // Bu metodu override ederek tüm hücrelerin düzenlenmesini engelliyoruz
            public boolean isCellEditable(int row, int column) {
                return false; // Tablodaki tüm hücreler düzenlenemez
            }
        };
        
     // TableRowSorter ekliyoruz
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        customerTable.setRowSorter(sorter);
        
        JScrollPane tableScrollPane = new JScrollPane(customerTable);
        add(tableScrollPane, BorderLayout.CENTER); // Tabloyu ortada gösteriyoruz
        
       
        
     // Arama çubuğunun işlevi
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
                String searchText = tfSearch.getText().toLowerCase(); // Kullanıcının girdiği metni küçük harfe çevir
                if (searchText.trim().isEmpty()) {
                    sorter.setRowFilter(null); // Arama kutusu boşsa, filtreyi kaldır
                } else {
                    // Arama metnini büyük/küçük harfe duyarsız hale getirerek filtrele
                    RowFilter<DefaultTableModel, Object> rf = RowFilter.regexFilter("(?i)" + searchText);
                    sorter.setRowFilter(rf);
                }
            }
        });
        
        
        // Sağ panel: Butonlar
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));  
        JButton saveButton = new JButton("Kirala");
        JButton editButton = new JButton("Düzenle");
        JButton deleteButton = new JButton("Kira Sil");
        JButton resetButton = new JButton("Sıfırla");
        JButton faturaButton = new JButton("Fatura");

        buttonPanel.add(saveButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(faturaButton); // Butonu panelinize ekleyin

        add(buttonPanel, BorderLayout.EAST);
        
        
        faturaButton.addActionListener(e -> {
            int selectedRow = customerTable.getSelectedRow(); // Seçilen satır numarasını al
            if (selectedRow >= 0) {  // Eğer bir satır seçilmişse
                // Tablo verilerini seçilen satırdan al
                String tc = (String) tableModel.getValueAt(selectedRow, 0);
                String isim = (String) tableModel.getValueAt(selectedRow, 1);
                String soyisim = (String) tableModel.getValueAt(selectedRow, 2);
                String dogumTarihi = (String) tableModel.getValueAt(selectedRow, 3);
                String telefon = (String) tableModel.getValueAt(selectedRow, 4);
                String email = (String) tableModel.getValueAt(selectedRow, 5);
                String adres = (String) tableModel.getValueAt(selectedRow, 6);
                String ehliyetNo = (String) tableModel.getValueAt(selectedRow, 7);
                String aracPlakasi = (String) tableModel.getValueAt(selectedRow, 8);
                String kiralamaBaslangic = (String) tableModel.getValueAt(selectedRow, 9);
                String kiralamaBitis = (String) tableModel.getValueAt(selectedRow, 10);
                String toplamTutar = (String) tableModel.getValueAt(selectedRow, 11);
                
             
             

                // Fatura metnini oluştur
                String faturaText = faturaOlustur(tc, isim, soyisim, dogumTarihi, telefon, email, adres, ehliyetNo, aracPlakasi, kiralamaBaslangic, kiralamaBitis, toplamTutar);
                
                // Faturayı text dosyasına yaz
                try {
                	String dosyaAdi = "C:\\Users\\hakan\\OneDrive\\Masaüstü\\musteri_faturası\\fatura_" + tc + ".txt"; // Dosya ismi olarak TC Kimlik No kullanılıyor
                    FileWriter fileWriter = new FileWriter(dosyaAdi);
                    BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                    bufferedWriter.write(faturaText);
                    bufferedWriter.close();
                    JOptionPane.showMessageDialog(this, "Fatura başarıyla " + dosyaAdi + " dosyasına kaydedildi.", "Fatura Kaydedildi", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Fatura kaydedilirken bir hata oluştu.", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                // Satır seçilmediyse uyarı ver
                JOptionPane.showMessageDialog(this, "Lütfen fatura almak için bir satır seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        

        // Kaydet butonunun işlevi
        saveButton.addActionListener(e -> {
        	
        	if (!girislerinDogrulugu()) {
                return; // Doğrulama başarısızsa kaydetme işlemi yapılmaz
            }
        	
            String tc = tcField.getText();
            String name = nameField.getText();
            String surname = surnameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String address = addressField.getText();
            String license = drivingLicenseField.getText();
            String dob = dobField.getText();
            String vehiclePlate = vehiclePlateField.getText();
            String rentalStart = rentalStartField.getText();
            String rentalEnd = rentalEndField.getText();
            
            
            

            // T.C. Kimlik No kontrolü
            if (customerData.containsKey(tc)) {
                JOptionPane.showMessageDialog(this, "Bu T.C. Kimlik Numarası zaten mevcut!", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Plaka kontrolü
            if (!isVehicleAvailable(vehiclePlate)) {
                JOptionPane.showMessageDialog(this, "Girilen araç plakası Mevcut değil veya araç Kullanım Dışı.", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
         // Tarihleri LocalDate formatına çevir
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate newRentalStart = LocalDate.parse(rentalStart, formatter);
            LocalDate newRentalEnd = LocalDate.parse(rentalEnd, formatter);

            // Plaka kontrolü ve tarih çakışması
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String existingPlate = (String) tableModel.getValueAt(i, 8); // Araç plakası (sütun 8)
                
                // Eğer plaka çakışıyorsa, tarih kontrolüne geç
                if (vehiclePlate.equals(existingPlate)) {
                    // Mevcut kiralama tarihleri
                    LocalDate existingRentalStart = LocalDate.parse((String) tableModel.getValueAt(i, 9), formatter); // Başlangıç tarihi (sütun 9)
                    LocalDate existingRentalEnd = LocalDate.parse((String) tableModel.getValueAt(i, 10), formatter); // Bitiş tarihi (sütun 10)

                    // Tarihlerin çakışıp çakışmadığını kontrol et
                    if (newRentalStart.isBefore(existingRentalEnd) && newRentalEnd.isAfter(existingRentalStart)) {
                        JOptionPane.showMessageDialog(this, "Bu araç plakası kullanımda veya tarih çakışması!", "Hata", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }
            
         // T.C. Kimlik No kontrolü - Tablo içinde
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tc.equals(tableModel.getValueAt(i, 0))) {
                    JOptionPane.showMessageDialog(this, "Bu T.C. Kimlik Numarası zaten mevcut!", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
         // Fiyatı al
            double pricePerDay = getVehiclePrice(vehiclePlate);
            if (pricePerDay == -1) {
                JOptionPane.showMessageDialog(this, "Fiyat bilgisi alınamadı.", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Kiralama süresi hesapla
            long rentalStartMillis = 0;
            long rentalEndMillis = 0;
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                rentalStartMillis = sdf.parse(rentalStart).getTime();
                rentalEndMillis = sdf.parse(rentalEnd).getTime();
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Tarih formatı hatalı!", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Kiralama süresi
            long diffInMillis = rentalEndMillis - rentalStartMillis;
            long rentalDays = TimeUnit.MILLISECONDS.toDays(diffInMillis);

            // Toplam tutar
            double totalPrice = rentalDays * pricePerDay;

            if (!tc.isEmpty() && !name.isEmpty() && !surname.isEmpty() && !phone.isEmpty() && !email.isEmpty() && !dob.isEmpty()) {
                // Veriyi müşteriData'ya ekle
                customerData.put(tc, new String[]{name, surname, phone, email, address, license, dob, vehiclePlate, rentalStart, rentalEnd, String.valueOf(totalPrice)});
                // Tabloya ekle
                tableModel.addRow(new Object[]{tc, name, surname, dob, phone, email, address, license, vehiclePlate, rentalStart, rentalEnd, totalPrice});

                // Alanları temizle
                resetForm();
                saveToFile(); // Veriyi tabloya ekledikten sonra dosyaya kaydet
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen gerekli alanları doldurun.", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });


        // Silme butonu işlevi
        deleteButton.addActionListener(e -> {
            int selectedRow = customerTable.getSelectedRow();
            if (selectedRow >= 0) {
                String tc = (String) tableModel.getValueAt(selectedRow, 0);
                customerData.remove(tc);
                tableModel.removeRow(selectedRow);
                
                saveToFile(); // Değişiklikleri dosyaya kaydet
                
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen silinecek bir satır seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Düzenleme butonu işlevi
        editButton.addActionListener(e -> {
        	
        	if (!girislerinDogrulugu()) {
                return; // Doğrulama başarısızsa düzenleme işlemi yapılmaz
            }
        	
            int selectedRow = customerTable.getSelectedRow();
            if (selectedRow >= 0) {
                String oldTc = (String) tableModel.getValueAt(selectedRow, 0);
                String tc = tcField.getText();
                String name = nameField.getText();
                String surname = surnameField.getText();
                String phone = phoneField.getText();
                String email = emailField.getText();
                String address = addressField.getText();
                String license = drivingLicenseField.getText();
                String dob = dobField.getText();
                String vehiclePlate = vehiclePlateField.getText();
                String rentalStart = rentalStartField.getText();
                String rentalEnd = rentalEndField.getText();

                // Eğer TC numarası değişmişse ve yeni TC başka bir müşteriyle çakışıyorsa
                if (!oldTc.equals(tc) && customerData.containsKey(tc)) {
                    JOptionPane.showMessageDialog(this, "Bu T.C. Kimlik Numarası zaten mevcut!", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
             // Tarihleri LocalDate formatına çevir
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate newRentalStart = LocalDate.parse(rentalStart, formatter);
                LocalDate newRentalEnd = LocalDate.parse(rentalEnd, formatter);

                // Plaka kontrolü ve tarih çakışması
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    // Seçilen satır dışındaki satırlar
                    if (i != selectedRow && vehiclePlate.equals(tableModel.getValueAt(i, 8))) {
                        
                        // Mevcut kiralama tarihlerini al
                        LocalDate existingRentalStart = LocalDate.parse((String) tableModel.getValueAt(i, 9), formatter); // Başlangıç tarihi (sütun 9)
                        LocalDate existingRentalEnd = LocalDate.parse((String) tableModel.getValueAt(i, 10), formatter); // Bitiş tarihi (sütun 10)

                        // Tarihlerin çakışıp çakışmadığını kontrol et
                        if (newRentalStart.isBefore(existingRentalEnd) && newRentalEnd.isAfter(existingRentalStart)) {
                            JOptionPane.showMessageDialog(this, "Bu araç plakası başka bir kiralamada mevcut veya tarih çakışma!", "Hata", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
                
                
                
                
             // Fiyatı al
                double pricePerDay = getVehiclePrice(vehiclePlate);
                if (pricePerDay == -1) {
                    JOptionPane.showMessageDialog(this, "Fiyat bilgisi alınamadı.", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Kiralama süresi hesapla
                long rentalStartMillis = 0;
                long rentalEndMillis = 0;
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    rentalStartMillis = sdf.parse(rentalStart).getTime();
                    rentalEndMillis = sdf.parse(rentalEnd).getTime();
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(this, "Tarih formatı hatalı!", "Hata", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Kiralama süresi
                long diffInMillis = rentalEndMillis - rentalStartMillis;
                long rentalDays = TimeUnit.MILLISECONDS.toDays(diffInMillis);

                // Toplam tutar
                double totalPrice = rentalDays * pricePerDay;
                

                if (!name.isEmpty() && !surname.isEmpty() && !phone.isEmpty() && !email.isEmpty() && !dob.isEmpty()) {
                    // Eski TC kaydını kaldır ve yeni TC ile ekle
                    customerData.remove(oldTc);
                    customerData.put(tc, new String[]{name, surname, phone, email, address, license, dob, vehiclePlate, rentalStart, rentalEnd,String.valueOf(totalPrice)});
                    
                    // Tabloyu güncelle
                    tableModel.setValueAt(tc, selectedRow, 0);
                    tableModel.setValueAt(name, selectedRow, 1);
                    tableModel.setValueAt(surname, selectedRow, 2);
                    tableModel.setValueAt(dob, selectedRow, 3);
                    tableModel.setValueAt(phone, selectedRow, 4);
                    tableModel.setValueAt(email, selectedRow, 5);
                    tableModel.setValueAt(address, selectedRow, 6);
                    tableModel.setValueAt(license, selectedRow, 7);
                    tableModel.setValueAt(vehiclePlate, selectedRow, 8);
                    tableModel.setValueAt(rentalStart, selectedRow, 9);
                    tableModel.setValueAt(rentalEnd, selectedRow, 10);
                    tableModel.setValueAt(totalPrice, selectedRow, 11); // Toplam tutarı güncelle

                    saveToFile(); // Değişiklikleri dosyaya kaydet
                    resetForm();  // Form alanlarını sıfırla
                } else {
                    JOptionPane.showMessageDialog(this, "Lütfen gerekli alanları doldurun.", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen düzenlenecek bir satır seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

     // Tablo Seçimi ile Veriyi Forma Getirme
        customerTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent event) {
                if (!event.getValueIsAdjusting()) { // Çift çağrımı önler
                    int selectedRow = customerTable.getSelectedRow(); // Görünümdeki satır
                    if (selectedRow >= 0) {
                        // Görünüm satır indeksini model indeksine dönüştür
                        int modelRow = customerTable.convertRowIndexToModel(selectedRow);

                        // Modelden verileri alarak forma doldur
                        tcField.setText((String) tableModel.getValueAt(modelRow, 0));
                        nameField.setText((String) tableModel.getValueAt(modelRow, 1));
                        surnameField.setText((String) tableModel.getValueAt(modelRow, 2));
                        dobField.setText((String) tableModel.getValueAt(modelRow, 3));
                        phoneField.setText((String) tableModel.getValueAt(modelRow, 4));
                        emailField.setText((String) tableModel.getValueAt(modelRow, 5));
                        addressField.setText((String) tableModel.getValueAt(modelRow, 6));
                        drivingLicenseField.setText((String) tableModel.getValueAt(modelRow, 7));
                        vehiclePlateField.setText((String) tableModel.getValueAt(modelRow, 8));
                        rentalStartField.setText((String) tableModel.getValueAt(modelRow, 9));
                        rentalEndField.setText((String) tableModel.getValueAt(modelRow, 10));
                    }
                }
            }
        });


        // Sıfırla butonu işlevi
        resetButton.addActionListener(e -> resetForm());
        
        loadFromFile();
        
    }
    
    private void resetForm() {
        tcField.setText("");
        nameField.setText("");
        surnameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        drivingLicenseField.setText("");
        dobField.setText(""); // Doğum Tarihi alanını sıfırlamak için
        vehiclePlateField.setText("");
        rentalStartField.setText("");
        rentalEndField.setText("");
    }
    
    
    
    
    private boolean girislerinDogrulugu() {
        String tc = tcField.getText();
        String name = nameField.getText();
        String surname = surnameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String address = addressField.getText();
        String license = drivingLicenseField.getText();
        String dob = dobField.getText();
        String vehiclePlate = vehiclePlateField.getText();
        String rentalStart = rentalStartField.getText();
        String rentalEnd = rentalEndField.getText();

        // Alanların boş olup olmadığını kontrol et
        if (tc.isEmpty() || name.isEmpty() || surname.isEmpty() || phone.isEmpty() || email.isEmpty() || dob.isEmpty() || address.isEmpty() || license.isEmpty() || vehiclePlate.isEmpty() || rentalStart.isEmpty() || rentalEnd.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
     // Boşluk karakteri kontrolü
        if (tc.contains(" ") || name.contains(" ") || surname.contains(" ") || phone.contains(" ") || 
            email.contains(" ") || dob.contains(" ") || address.contains(" ") || license.contains(" ") || vehiclePlate.contains(" ") || rentalStart.contains(" ") || rentalEnd.contains(" ")) {
            JOptionPane.showMessageDialog(this, "Lütfen alanlarda boşluk karakteri kullanmayın.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
     // Ad ve soyad kontrolü (Sadece küçük harflerden oluşmalı)
        if (!name.matches("^[a-zçğıöşü]+$") || !surname.matches("^[a-zçğıöşü]+$")) {
            JOptionPane.showMessageDialog(this, "Ad ve soyad sadece küçük harflerden oluşmalıdır.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // TC Kimlik numarası kontrolü (11 haneli ve sayısal olmalı)
        if (!tc.matches("\\d{11}")) {
            JOptionPane.showMessageDialog(this, "Geçersiz TC Kimlik Numarası. 11 haneli olmalı ve sadece rakamlardan oluşmalı.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Telefon numarası kontrolü (Genellikle 10 haneli ve sadece rakamlardan oluşmalı)
        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Geçersiz telefon numarası. Başında 0 Olmadan yazılacak", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // E-mail adresi kontrolü (Geçerli bir e-mail formatı olmalı)
        if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(this, "Geçersiz e-mail adresi.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Doğum tarihi kontrolü (YYYY-MM-DD formatı)
        try {
            LocalDate dobDate = LocalDate.parse(dob);
            if (dobDate.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "Doğum tarihi gelecekte olamaz.", "Hata", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Geçersiz doğum tarihi. Format: YYYY-AA-GG.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }

     // Ehliyet numarası kontrolü (6 haneli sayı olmalı)
        if (!license.matches("\\d{6}")) {
            JOptionPane.showMessageDialog(this, "Geçersiz ehliyet numarası. 6 haneli bir sayı olmalı.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            // Tarihleri parse et
            LocalDate startDate = LocalDate.parse(rentalStart);
            LocalDate endDate = LocalDate.parse(rentalEnd);

            // Kira başlangıç tarihi bugünden önce olamaz
            if (startDate.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "Kira başlangıç tarihi bugünden önce olamaz.", "Hata", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Kira bitiş tarihi başlangıç tarihinden önce olamaz
            if (endDate.isBefore(startDate.plusDays(1))) {
                JOptionPane.showMessageDialog(this, 
                    "Kira bitiş tarihi, başlangıç tarihinden en az 1 gün sonra olmalıdır.", 
                    "Hata", 
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }


        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Geçersiz kiralama tarih formatı. Lütfen YYYY-AA-GG formatında giriniz.", "Hata", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        
        
        // Eğer tüm kontroller başarılıysa
        return true;
    }
    
    private boolean isVehicleAvailable(String plate) {
        String vehiclesFilePath = "C:\\Users\\hakan\\OneDrive\\Masaüstü\\kullanici\\araci.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(vehiclesFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // Plaka, marka, model, durum gibi ayrıştırma
                if (parts[0].equals(plate)) { // Plaka eşleşmesi
                    return parts[parts.length - 1].equalsIgnoreCase("Müsait"); // Durumu kontrol et
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Araç dosyası okunurken bir hata oluştu.", "Hata", JOptionPane.ERROR_MESSAGE);
        }
        return false; // Eğer plaka bulunamazsa veya araç müsait değilse
    }
    
    private double getVehiclePrice(String plate) {
        String vehiclesFilePath = "C:\\Users\\hakan\\OneDrive\\Masaüstü\\kullanici\\araci.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(vehiclesFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // Plaka, marka, model, durum gibi ayrıştırma
                if (parts[0].equals(plate)) { // Plaka eşleşmesi
                    if (parts[parts.length - 1].equalsIgnoreCase("Müsait")) {
                        return Double.parseDouble(parts[parts.length - 2]); // Fiyat kısmını al
                    }
                    return -1; // Araç müsait değilse fiyatı döndürme
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Araç dosyası okunurken bir hata oluştu.", "Hata", JOptionPane.ERROR_MESSAGE);
        }
        return -1; // Plaka bulunamazsa veya araç bilgisi eksikse
    }
    
    private String faturaOlustur(String tc, String isim, String soyisim, String dogumTarihi, String telefon, String email, String adres, String ehliyetNo, String aracPlakasi, String kiralamaBaslangic, String kiralamaBitis, String toplamTutar) {
        StringBuilder fatura = new StringBuilder();

        // Fatura Başlığı
        fatura.append("-------- Fatura --------\n\n");

        // Firma Bilgileri
        fatura.append("Firma Adı: XYZ Araç Kiralama\n");
        fatura.append("Firma Adresi: Örnek Mah. No: 123, Şehir, Ülke\n");
        fatura.append("Telefon: +90 123 456 7890\n");
        fatura.append("E-mail: info@xyzkiralama.com\n");
        fatura.append("\n");

        // Dinamik Fatura Numarası ve Tarihi
        String faturaNumarasi = "FTR-" + (++faturaSayaci); // Fatura numarasını arttırarak oluşturuyoruz
        fatura.append(String.format("Fatura Numarası: %s\n", faturaNumarasi));
        fatura.append("Fatura Tarihi: " + java.time.LocalDate.now() + "\n\n");

        // Müşteri Bilgileri
        fatura.append(String.format("%-20s: %s\n", "T.C. Kimlik No", tc));
        fatura.append(String.format("%-20s: %s %s\n", "İsim", isim, soyisim));
        fatura.append(String.format("%-20s: %s\n", "Doğum Tarihi", dogumTarihi));
        fatura.append(String.format("%-20s: %s\n", "Cep Telefonu", telefon));
        fatura.append(String.format("%-20s: %s\n", "E-mail", email));
        fatura.append(String.format("%-20s: %s\n", "Adres", adres));
        fatura.append(String.format("%-20s: %s\n", "Ehliyet No", ehliyetNo));
        fatura.append("\n");

        // Araç ve Kiralama Bilgileri
        fatura.append("Araç ve Kiralama Bilgileri:\n");
        fatura.append("------------------------------------------------\n");
        fatura.append(String.format("%-20s: %s\n", "Araç Plakası", aracPlakasi));
        fatura.append(String.format("%-20s: %s\n", "Kiralama Başlangıç", kiralamaBaslangic));
        fatura.append(String.format("%-20s: %s\n", "Kiralama Bitiş", kiralamaBitis));
        fatura.append("\n");

        // Toplam Tutar
        fatura.append("Toplam Tutar:\n");
        fatura.append("------------------------------------------------\n");
        fatura.append(String.format("%-20s: %s TL\n", "Toplam Tutar", toplamTutar));

        // Alt çizgi ve kapanış
        fatura.append("\n------------------------\n");

        return fatura.toString(); // Fatura metnini döndür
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                tableModel.addRow(values);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}