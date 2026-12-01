package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_Menu extends JFrame {

    private JButton btn_alice, btn_bob, btn_descs, btn_server, btn_client, btn_sql, btn_history;

    public frm_Menu() {
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 340);

        JPanel main = new JPanel(new BorderLayout(10, 15));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel lblTitle = new JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel lblSub = new JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):", SwingConstants.CENTER);
        header.add(lblTitle);
        header.add(lblSub);
        main.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(4, 2, 12, 12));
        btn_alice = new JButton("4.1 Alice");
        btn_bob = new JButton("4.1 Bob");
        btn_descs = new JButton("4.1 DESCS");
        btn_server = new JButton("4.2 Socket Server");
        btn_client = new JButton("4.2 Socket Client");
        btn_sql = new JButton("Kết nối SQL Server");
        btn_history = new JButton("Xem lịch sử");

        grid.add(btn_alice);
        grid.add(btn_bob);
        grid.add(btn_descs);
        grid.add(btn_server);
        grid.add(btn_client);
        grid.add(btn_sql);
        grid.add(btn_history);
        main.add(grid, BorderLayout.CENTER);

        add(main);

        btn_alice.addActionListener(e -> new frm_Alice().setVisible(true));
        btn_bob.addActionListener(e -> new frm_Bob().setVisible(true));
        btn_descs.addActionListener(e -> new frm_DESCS().setVisible(true));
        btn_server.addActionListener(e -> new frm_socket_Server().setVisible(true));
        btn_client.addActionListener(e -> new frm_socket_Client().setVisible(true));
        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}