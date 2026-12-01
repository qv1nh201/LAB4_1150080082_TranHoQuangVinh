package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_DESCS extends JFrame {

    private JTextField txt_key;
    private JButton btn_alicekey, btn_bobkey, btn_encrypt, btn_decrypt, btn_save, btn_open;
    private JTextArea txt_plaintext, txt_ciphertext;
    private JLabel lbl_status;

    public frm_DESCS() {
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 440);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.15;
        panel.add(new JLabel("Key (HEX):"), gbc);
        txt_key = new JTextField();
        gbc.gridx = 1; gbc.weightx = 0.35;
        panel.add(txt_key, gbc);
        btn_alicekey = new JButton("Open Alice's Key");
        gbc.gridx = 2; gbc.weightx = 0.25;
        panel.add(btn_alicekey, gbc);
        btn_bobkey = new JButton("Open Bob's Key");
        gbc.gridx = 3; gbc.weightx = 0.25;
        panel.add(btn_bobkey, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        panel.add(new JLabel("Plaintext:"), gbc);
        txt_plaintext = new JTextArea(4, 40);
        txt_plaintext.setLineWrap(true);
        gbc.gridx = 0; gbc.gridy = 3; gbc.weighty = 0.4; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txt_plaintext), gbc);

        gbc.weighty = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Ciphertext:"), gbc);
        txt_ciphertext = new JTextArea(4, 40);
        txt_ciphertext.setLineWrap(true);
        gbc.gridx = 0; gbc.gridy = 5; gbc.weighty = 0.4; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txt_ciphertext), gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_encrypt = new JButton("Encrypt");
        btn_decrypt = new JButton("Decrypt");
        btn_save = new JButton("Save to File");
        btn_open = new JButton("Open File");
        btnPanel.add(btn_encrypt);
        btnPanel.add(btn_decrypt);
        btnPanel.add(btn_save);
        btnPanel.add(btn_open);
        gbc.weighty = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(btnPanel, gbc);

        lbl_status = new JLabel("Bấm Open Alice's Key hoặc Open Bob's Key.");
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(lbl_status, gbc);

        add(panel);

        btn_alicekey.addActionListener(e -> {
            try {
                txt_key.setText(LocalExchange.loadText("A.txt"));
                lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_bobkey.addActionListener(e -> {
            try {
                txt_key.setText(LocalExchange.loadText("B.txt"));
                lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_encrypt.addActionListener(e -> {
            String plaintext = txt_plaintext.getText();
            try {
                txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
                lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
            } catch (Exception ex) {
                HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_decrypt.addActionListener(e -> {
            try {
                txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
                lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
            } catch (Exception ex) {
                HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
                JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_save.addActionListener(e -> {
            String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
            if (path != null) {
                lbl_status.setText("Đã lưu: " + path);
            }
        });

        btn_open.addActionListener(e -> {
            String path = FileTextIO.openText(this, txt_ciphertext);
            if (path != null) {
                lbl_status.setText("Đã mở: " + path);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}