
package week_04;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.net.Socket;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class frm_socket_Client extends JFrame {

    private SocketProtocol.Channel channel;

    private JTextField txt_host;
    private JTextField txt_port;

    private JTextArea txt_message;
    private JTextArea txt_log;

    private JButton btn_connect;
    private JButton btn_disconnect;
    private JButton btn_send;

    private JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);

        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private void initComponents() {

        setTitle("Socket Client - DH + AES-GCM");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 620);
        setMinimumSize(new Dimension(680, 540));
        setLayout(new BorderLayout(10, 10));

        // Tiêu đề
        JLabel lbl_title = new JLabel(
                "TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)",
                SwingConstants.CENTER
        );

        lbl_title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl_title.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(lbl_title, BorderLayout.NORTH);

        JPanel content = new JPanel();

        content.setLayout(
                new javax.swing.BoxLayout(
                        content, javax.swing.BoxLayout.Y_AXIS)
        );

        content.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        // Server IP và Port
        JPanel row1 = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        txt_host = new JTextField("127.0.0.1", 15);
        txt_port = new JTextField("12345", 8);

        btn_connect = new JButton("Connect");
        btn_disconnect = new JButton("Disconnect");

        row1.add(new JLabel("Server IP:"));
        row1.add(txt_host);
        row1.add(new JLabel("Port:"));
        row1.add(txt_port);
        row1.add(btn_connect);
        row1.add(btn_disconnect);

        content.add(row1);

        // Thông điệp
        JLabel lbl_message = new JLabel("Thông điệp:");

        lbl_message.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 5, 0)
        );

        content.add(lbl_message);

        txt_message = new JTextArea(3, 60);
        txt_message.setLineWrap(true);
        txt_message.setWrapStyleWord(true);

        content.add(new JScrollPane(txt_message));

        // Nút gửi
        JPanel row2 = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        btn_send = new JButton("Send to Server");
        row2.add(btn_send);

        content.add(row2);

        // Nhật ký
        JLabel lbl_log = new JLabel("Nhật ký phía Client:");

        lbl_log.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 5, 0)
        );

        content.add(lbl_log);

        txt_log = new JTextArea(3, 60);
        txt_log.setLineWrap(true);
        txt_log.setWrapStyleWord(true);
        txt_log.setEditable(false);

        JScrollPane scroll = new JScrollPane(txt_log);
        scroll.setPreferredSize(new Dimension(680, 130));

        content.add(scroll);

        // Trạng thái
        lbl_status = new JLabel("Chưa kết nối.");

        lbl_status.setBorder(
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        add(new JScrollPane(content), BorderLayout.CENTER);
        add(lbl_status, BorderLayout.SOUTH);

        // Sự kiện
        btn_connect.addActionListener(
                e -> btn_connectActionPerformed()
        );

        btn_disconnect.addActionListener(
                e -> btn_disconnectActionPerformed()
        );

        btn_send.addActionListener(
                e -> btn_sendActionPerformed()
        );
    }

    // =========================================
    // NÚT CONNECT
    // =========================================

    private void btn_connectActionPerformed() {

        try {
            String host = txt_host.getText().trim();

            int port = Integer.parseInt(
                    txt_port.getText().trim()
            );

            Socket socket = new Socket(host, port);

            channel = SocketProtocol.client(socket);

            txt_log.append(
                    "Đã kết nối " + host + ":" + port
                    + " | vân tay khóa AES = "
                    + channel.keyFingerprint() + "\n"
            );

            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);

            lbl_status.setText(
                    "Đã kết nối. "
                    + HistoryDao.tryInsert(
                            "Client",
                            "CONNECT " + host + ":" + port,
                            "SUCCESS")
            );

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "Client", "CONNECT", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    "Không kết nối được (Server đã Start chưa?): "
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================
    // NÚT SEND
    // =========================================

    private void btn_sendActionPerformed() {

        String message = txt_message.getText();

        if (message.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Hãy nhập thông điệp.");

            return;
        }

        try {
            String ciphertext = channel.send(message);

            txt_log.append(
                    "Đã gửi ciphertext: "
                    + ciphertext + "\n"
            );

            lbl_status.setText(
                    "Đã gửi " + message.length() + " ký tự. "
                    + HistoryDao.tryInsert(
                            "Client", "SEND", "SUCCESS")
            );

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "Client", "SEND", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================
    // NÚT DISCONNECT
    // =========================================

    private void btn_disconnectActionPerformed() {

        try {
            if (channel != null) {
                channel.close();
            }

        } catch (Exception ex) {
            // Bỏ qua lỗi khi đóng kết nối
        }

        channel = null;

        txt_log.append("Đã ngắt kết nối.\n");

        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);

        lbl_status.setText(
                "Đã ngắt kết nối. "
                + HistoryDao.tryInsert(
                        "Client", "DISCONNECT", "SUCCESS")
        );
    }

    // Chạy độc lập để kiểm tra
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new frm_socket_Client().setVisible(true);
        });
    }
}
