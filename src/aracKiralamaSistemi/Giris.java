package aracKiralamaSistemi;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Giris extends JFrame {
    private JTextField userText;
    private JPasswordField passwordText;

    public Giris() {
        setTitle("Personel Girişi");
        setSize(350, 350); // Boyutu biraz artırdık
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false); // Pencerenin büyütülmesini engelle
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 255, 255)); // Arkaplan rengi
        add(panel);
        placeComponents(panel);
        setLocationRelativeTo(null); // Ortaya yerleştirme
        
        String simgeYolu = "src/images/resim.jpg"; // Simge dosyanızın yolunu belirtin
        ImageIcon simge = new ImageIcon(simgeYolu);
        setIconImage(simge.getImage());
    }

    private void placeComponents(JPanel panel) {
        panel.setLayout(null);

        // Başlık Labelı
        JLabel titleLabel = new JLabel("Araç Kiralama Sistemi");
        titleLabel.setBounds(60, 5, 220, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16)); // Yazı tipi ve boyut
        titleLabel.setForeground(new Color(0, 102, 204)); // Renk
        panel.add(titleLabel);

        // Resim Labelı
        ImageIcon imageIcon = new ImageIcon("C:\\Users\\hakan\\Downloads\\rentacar.jpg");
        Image img = imageIcon.getImage(); // Resmi al
        Image newImg = img.getScaledInstance(260, 100, Image.SCALE_SMOOTH); // Boyutlandır
        JLabel imageLabel = new JLabel(new ImageIcon(newImg)); // Yeni boyutlandırılmış resmi set et
        imageLabel.setBounds(10, 30, 320, 100); // Resmin konumunu ayarlayın
        panel.add(imageLabel);

        // Kullanıcı Adı Etiketi
        JLabel isimLabel = new JLabel("Kullanıcı Adı:");
        isimLabel.setBounds(10, 140, 100, 25);
        isimLabel.setFont(new Font("Arial", Font.PLAIN, 14)); // Yazı tipi
        isimLabel.setForeground(new Color(0, 102, 204)); // Renk
        panel.add(isimLabel);

        // Kullanıcı Adı TextField
        userText = new JTextField(20);
        userText.setBounds(120, 140, 165, 25);
        userText.setFont(new Font("Arial", Font.PLAIN, 14));
        userText.setBackground(new Color(240, 240, 240)); // Hafif gri arka plan
        panel.add(userText);

        // Şifre Etiketi
        JLabel passwordLabel = new JLabel("Şifre:");
        passwordLabel.setBounds(10, 170, 100, 25);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14)); // Yazı tipi
        passwordLabel.setForeground(new Color(0, 102, 204)); // Renk
        panel.add(passwordLabel);

        // Şifre TextField
        passwordText = new JPasswordField(20);
        passwordText.setBounds(120, 170, 165, 25);
        passwordText.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordText.setBackground(new Color(240, 240, 240)); // Hafif gri arka plan
        panel.add(passwordText);

        // Giriş Butonu
        JButton loginButton = new JButton("Giriş");
        loginButton.setBounds(120, 210, 100, 30);
        loginButton.setBackground(new Color(0, 102, 204)); // Buton arka plan rengi
        loginButton.setForeground(Color.WHITE); // Yazı rengi
        loginButton.setFont(new Font("Arial", Font.BOLD, 14)); // Yazı tipi ve kalınlık
        loginButton.setFocusPainted(false); // Focus kenarlığını kaldır
        loginButton.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2)); // Kenarlık
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR)); // El simgesi
        panel.add(loginButton);

        // Butona tıklama işlemi
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userName = userText.getText();
                String password = new String(passwordText.getPassword());
                if ("deneme".equals(userName.trim()) && "1234".equals(password.trim())) {
                    // AnaSayfa'yı aç ve Giris'i kapat
                    AnaSayfa anaSayfa = new AnaSayfa();
                    anaSayfa.setVisible(true); // AnaSayfa'nın görünürlüğünü sağla
                    dispose(); // Giris'i kapat
                } else {
                    JOptionPane.showMessageDialog(null, "Hatalı kullanıcı adı veya şifre");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Giris giris = new Giris();
            giris.setVisible(true); // Arayüzün görünürlüğünü burada ayarladık
        });
    }
}
