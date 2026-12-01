package week_04;

import java.awt.*;
import java.net.Socket;
import javax.swing.*;

public class frm_socket_Client extends JFrame {

    private SocketProtocol.Channel channel;
    private JTextField txt_host, txt_port;
    private JButton btn_connect, btn_disconnect, btn_send;
    private JTextArea txt_message, txt_log;
    private JLabel lbl_status;

    public frm_socket_Client() {
        initUI();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private void initUI() {
        setTitle("Socket Client - DH + AES-GCM");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 6;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Server IP:"), gbc);
        txt_host = new JTextField("127.0.0.1", 12);
        gbc.gridx = 1; gbc.weightx = 0.4;
        panel.add(txt_host, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(new JLabel("Port:"), gbc);
        txt_port = new JTextField("12345", 6);
        gbc.gridx = 3; gbc.weightx = 0.2;
        panel.add(txt_port, gbc);

        btn_connect = new JButton("Connect");
        gbc.gridx = 4; gbc.weightx = 0.2;
        panel.add(btn_connect, gbc);
        btn_disconnect = new JButton("Disconnect");
        gbc.gridx = 5; gbc.weightx = 0.2;
        panel.add(btn_disconnect, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 6; gbc.weightx = 1.0;
        panel.add(new JLabel("Thông điệp:"), gbc);
        txt_message = new JTextArea(3, 40);
        txt_message.setLineWrap(true);
        gbc.gridx = 0; gbc.gridy = 3; gbc.weighty = 0.3; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txt_message), gbc);

        btn_send = new JButton("Send to Server");
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.weighty = 0; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(btn_send, gbc);

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 6;
        panel.add(new JLabel("Nhật ký phía Client:"), gbc);
        txt_log = new JTextArea(6, 40);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        gbc.gridx = 0; gbc.gridy = 6; gbc.weighty = 0.7; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txt_log), gbc);

        lbl_status = new JLabel("Chưa kết nối.");
        gbc.gridx = 0; gbc.gridy = 7; gbc.weighty = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lbl_status, gbc);

        add(panel);

        btn_connect.addActionListener(e -> {
            try {
                String host = txt_host.getText().trim();
                int port = Integer.parseInt(txt_port.getText().trim());
                Socket socket = new Socket(host, port);
                channel = SocketProtocol.client(socket);
                txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
                btn_connect.setEnabled(false);
                btn_send.setEnabled(true);
                btn_disconnect.setEnabled(true);
                lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
            } catch (Exception ex) {
                HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
                JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_send.addActionListener(e -> {
            String message = txt_message.getText();
            if (message.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
                return;
            }
            try {
                String ciphertext = channel.send(message);
                txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
                lbl_status.setText("Đã gửi " + message.length() + " ký tự. " + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
            } catch (Exception ex) {
                HistoryDao.tryInsert("Client", "SEND", "FAIL");
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_disconnect.addActionListener(e -> {
            try {
                channel.close();
            } catch (Exception ex) {
                // bỏ qua lỗi khi đóng
            }
            channel = null;
            txt_log.append("Đã ngắt kết nối.\n");
            btn_connect.setEnabled(true);
            btn_send.setEnabled(false);
            btn_disconnect.setEnabled(false);
            lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}