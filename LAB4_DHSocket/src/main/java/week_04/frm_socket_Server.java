package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_socket_Server extends JFrame {

    private ServerWorker worker;
    private JTextField txt_port;
    private JButton btn_start, btn_stop;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Server() {
        initUI();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void initUI() {
        setTitle("Socket Server - DH + AES-GCM");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 460);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel top = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel lblTitle = new JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        top.add(lblTitle);

        JPanel ctrl = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        ctrl.add(new JLabel("Port:"));
        txt_port = new JTextField("12345", 8);
        btn_start = new JButton("Start");
        btn_stop = new JButton("Stop");
        ctrl.add(txt_port);
        ctrl.add(btn_start);
        ctrl.add(btn_stop);
        top.add(ctrl);
        panel.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(5, 5));
        center.add(new JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã"), BorderLayout.NORTH);
        txt_log = new JTextArea();
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        center.add(new JScrollPane(txt_log), BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);

        lbl_status = new JLabel("Server chưa chạy.");
        panel.add(lbl_status, BorderLayout.SOUTH);

        add(panel);

        btn_start.addActionListener(e -> {
            try {
                int port = Integer.parseInt(txt_port.getText().trim());
                worker = new ServerWorker(port, this::log);
                worker.start();
                btn_start.setEnabled(false);
                btn_stop.setEnabled(true);
                lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_stop.addActionListener(e -> {
            if (worker != null) {
                worker.stop();
            }
            btn_start.setEnabled(true);
            btn_stop.setEnabled(false);
            lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}