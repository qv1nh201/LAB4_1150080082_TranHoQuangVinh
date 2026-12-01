package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_KetNoiSQL extends JFrame {

    private JTextField txt_server, txt_port, txt_database, txt_user;
    private JPasswordField txt_password;
    private JButton btn_test, btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(520, 360);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.25;
        panel.add(new JLabel("Server:"), gbc);
        txt_server = new JTextField("127.0.0.1");
        gbc.gridx = 1; gbc.weightx = 0.75;
        panel.add(txt_server, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.25;
        panel.add(new JLabel("Port:"), gbc);
        txt_port = new JTextField("14333");
        gbc.gridx = 1; gbc.weightx = 0.75;
        panel.add(txt_port, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.25;
        panel.add(new JLabel("Database:"), gbc);
        txt_database = new JTextField("LAB4_DHSocket");
        gbc.gridx = 1; gbc.weightx = 0.75;
        panel.add(txt_database, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.25;
        panel.add(new JLabel("User:"), gbc);
        txt_user = new JTextField("lab4_user");
        gbc.gridx = 1; gbc.weightx = 0.75;
        panel.add(txt_user, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.25;
        panel.add(new JLabel("Password:"), gbc);
        txt_password = new JPasswordField();
        gbc.gridx = 1; gbc.weightx = 0.75;
        panel.add(txt_password, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_test = new JButton("Test Connection");
        btn_history = new JButton("Xem lịch sử");
        btnPanel.add(btn_test);
        btnPanel.add(btn_history);
        gbc.gridx = 1; gbc.gridy = 6;
        panel.add(btnPanel, gbc);

        lbl_status = new JLabel("Chưa kết nối.");
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        panel.add(lbl_status, gbc);

        add(panel);

        btn_test.addActionListener(e -> {
            try {
                int port = Integer.parseInt(txt_port.getText().trim());
                DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                        txt_user.getText().trim(), txt_password.getPassword());
                lbl_status.setText("<html>" + DbConfig.test() + "</html>");
            } catch (Exception ex) {
                DbConfig.clear();
                lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}