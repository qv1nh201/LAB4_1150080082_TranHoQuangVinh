package week_04;

import java.awt.*;
import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.*;

public class frm_Bob extends JFrame {

    private KeyPair myKeys;
    private PublicKey peerKey;
    private byte[] secret;

    private JButton btn_generate, btn_display, btn_secret, btn_encryptkey;
    private JTextArea txt_mykey, txt_peerkey, txt_secret;
    private JTextField txt_fingerprint, txt_deskey;
    private JLabel lbl_status;

    public frm_Bob() {
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setTitle("Bob - Diffie-Hellman");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 580);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        btn_generate = new JButton("Bob's Key Generate");
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        panel.add(btn_generate, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.weightx = 0.7;
        panel.add(new JLabel("→ lưu data_lab4\\B.pub"), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Bob public key:"), gbc);
        txt_mykey = new JTextArea(2, 40);
        txt_mykey.setLineWrap(true);
        txt_mykey.setEditable(false);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        panel.add(new JScrollPane(txt_mykey), gbc);

        gbc.gridwidth = 1;
        btn_display = new JButton("Alice's Key Display");
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(btn_display, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        panel.add(new JLabel("← đọc data_lab4\\A.pub"), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("Alice public key:"), gbc);
        txt_peerkey = new JTextArea(2, 40);
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setEditable(false);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 3;
        panel.add(new JScrollPane(txt_peerkey), gbc);

        gbc.gridwidth = 1;
        btn_secret = new JButton("Make Secret Key");
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(btn_secret, gbc);

        gbc.gridx = 0; gbc.gridy = 8;
        panel.add(new JLabel("Shared secret:"), gbc);
        txt_secret = new JTextArea(2, 40);
        txt_secret.setLineWrap(true);
        txt_secret.setEditable(false);
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 3;
        panel.add(new JScrollPane(txt_secret), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 10;
        panel.add(new JLabel("Vân tay SHA-256:"), gbc);
        txt_fingerprint = new JTextField(18);
        txt_fingerprint.setEditable(false);
        gbc.gridx = 1; gbc.weightx = 0.35;
        panel.add(txt_fingerprint, gbc);
        gbc.gridx = 2; gbc.weightx = 0.35;
        panel.add(new JLabel("(so sánh với form bên kia: phải giống nhau)"), gbc);

        btn_encryptkey = new JButton("Encrypt Secret Key");
        gbc.gridx = 0; gbc.gridy = 11;
        panel.add(btn_encryptkey, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        panel.add(new JLabel("→ tạo khóa DES, lưu data_lab4\\B.txt"), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 12;
        panel.add(new JLabel("Khóa DES (HEX):"), gbc);
        txt_deskey = new JTextField(18);
        txt_deskey.setEditable(false);
        gbc.gridx = 1; gbc.gridwidth = 2;
        panel.add(txt_deskey, gbc);

        lbl_status = new JLabel("Sẵn sàng.");
        gbc.gridx = 0; gbc.gridy = 13; gbc.gridwidth = 3;
        panel.add(lbl_status, gbc);

        add(panel);

        btn_generate.addActionListener(e -> {
            try {
                PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
                myKeys = CryptoUtil.generateDhKeyPair(aliceKey);
                LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
                txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
                txt_mykey.setCaretPosition(0);
                secret = null;
                txt_secret.setText("");
                txt_fingerprint.setText("");
                txt_deskey.setText("");
                lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                        + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
            } catch (Exception ex) {
                HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_display.addActionListener(e -> {
            try {
                peerKey = LocalExchange.loadPublicKey("A.pub");
                txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
                txt_peerkey.setCaretPosition(0);
                lbl_status.setText("Đã đọc khóa công khai của Alice. "
                        + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
            } catch (Exception ex) {
                HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_secret.addActionListener(e -> {
            if (myKeys == null || peerKey == null) {
                JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
                return;
            }
            try {
                secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
                txt_secret.setText(CryptoUtil.toHex(secret));
                txt_secret.setCaretPosition(0);
                txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
                lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                        + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
            } catch (Exception ex) {
                HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_encryptkey.addActionListener(e -> {
            if (secret == null) {
                JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
                return;
            }
            try {
                String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
                LocalExchange.saveText("B.txt", desKey);
                txt_deskey.setText(desKey);
                lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                        + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
            } catch (Exception ex) {
                HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Bob().setVisible(true));
    }
}