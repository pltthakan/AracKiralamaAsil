package aracKiralamaSistemi;

import javax.swing.*;
import java.awt.*;

public class AnaSayfa extends JFrame {
    private JPanel contentPane;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    public AnaSayfa() {
        setTitle("Araç Kiralama Sistemi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Ana panel ve layout ayarı
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);
        
     // Simge ekleme
        String simgeYolu = "src/images/resim.jpg"; // Simge dosyanızın yolunu belirtin
        ImageIcon simge = new ImageIcon(simgeYolu);
        setIconImage(simge.getImage());

        // Sol panel (Menü)
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(0, 102, 102));
        menuPanel.setPreferredSize(new Dimension(200, getHeight()));
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        contentPane.add(menuPanel, BorderLayout.WEST);

        JLabel titleLabel = new JLabel("Araç Kiralama");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuPanel.add(titleLabel);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Menü Butonları
        JButton musteriIslemleriButton = createMenuButton("Müşteri ve Kiralama İşlemi");
        
        JButton aracIslemleriButton = createMenuButton("Araç İşlemleri");
        

        menuPanel.add(musteriIslemleriButton);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Boşluk
        menuPanel.add(aracIslemleriButton);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Boşluk
        

        // CardLayout ayarı
        cardPanel = new JPanel();
        cardLayout = new CardLayout();
        cardPanel.setLayout(cardLayout);
        contentPane.add(cardPanel, BorderLayout.CENTER);

        // Paneller ekle
        JPanel anaPanel = new JPanel();
        anaPanel.add(new JLabel("Ana Sayfa"));
        cardPanel.add(anaPanel, "AnaPanel");

        JPanel musteriIslemleriPanel = new MusteriIslemleri();
        cardPanel.add(musteriIslemleriPanel, "MusteriIslemleriPanel");

        JPanel aracIslemleriPanel = new AracIslemleri();
        cardPanel.add(aracIslemleriPanel, "AracIslemleriPanel");

        //JPanel kiralamaPanel = new KiralamaPanel(); // Yeni Kiralama Paneli
        //cardPanel.add(kiralamaPanel, "KiralamaPanel");

        // Buton tıklama işlemleri
        musteriIslemleriButton.addActionListener(e -> cardLayout.show(cardPanel, "MusteriIslemleriPanel"));
        aracIslemleriButton.addActionListener(e -> cardLayout.show(cardPanel, "AracIslemleriPanel"));
      
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setPreferredSize(new Dimension(180, 40));
        button.setBackground(new Color(0, 153, 153));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFont(new Font("Arial", Font.PLAIN, 16));

        // Hover etkisi
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 204, 204));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 153, 153));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AnaSayfa frame = new AnaSayfa();
            frame.setVisible(true);
        });
    }
}
