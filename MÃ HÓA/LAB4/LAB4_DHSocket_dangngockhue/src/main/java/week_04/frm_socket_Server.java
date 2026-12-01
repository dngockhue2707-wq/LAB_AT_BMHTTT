
package week_04;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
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
import javax.swing.SwingUtilities;

public class frm_socket_Server extends JFrame {

    private ServerWorker worker;

    private JTextField txt_port;
    private JTextArea txt_log;

    private JButton btn_start;
    private JButton btn_stop;

    private JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    private void initComponents() {

        setTitle("Socket Server - DH + AES-GCM");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 480);
        setMinimumSize(new Dimension(680, 400));
        setLayout(new BorderLayout(10, 10));

        // Tiêu đề
        JLabel lbl_title = new JLabel(
                "TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)",
                SwingConstants.CENTER
        );

        lbl_title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl_title.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(lbl_title, BorderLayout.NORTH);

        // Khu vực nội dung
        JPanel content = new JPanel();
        content.setLayout(
                new javax.swing.BoxLayout(
                        content, javax.swing.BoxLayout.Y_AXIS)
        );

        content.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        // Port và nút Start Stop
        JPanel row1 = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        txt_port = new JTextField("12345", 10);

        btn_start = new JButton("Start");
        btn_stop = new JButton("Stop");

        row1.add(new JLabel("Port:"));
        row1.add(txt_port);
        row1.add(btn_start);
        row1.add(btn_stop);

        content.add(row1);

        // Nhật ký
        JLabel lbl_log = new JLabel(
                "Nhật ký: bản mã nhận được và bản rõ sau khi giải mã"
        );

        lbl_log.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 5, 0)
        );

        content.add(lbl_log);

        txt_log = new JTextArea(3, 70);
        txt_log.setLineWrap(true);
        txt_log.setWrapStyleWord(true);
        txt_log.setEditable(false);

        JScrollPane scroll = new JScrollPane(txt_log);
        scroll.setPreferredSize(new Dimension(680, 260));

        content.add(scroll);

        // Trạng thái
        lbl_status = new JLabel("Server chưa chạy.");

        lbl_status.setBorder(
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        add(content, BorderLayout.CENTER);
        add(lbl_status, BorderLayout.SOUTH);

        // Sự kiện
        btn_start.addActionListener(
                e -> btn_startActionPerformed()
        );

        btn_stop.addActionListener(
                e -> btn_stopActionPerformed()
        );
    }

    // Ghi nhật ký an toàn từ luồng nền
    private void log(String line) {
        SwingUtilities.invokeLater(
                () -> txt_log.append(line + "\n")
        );
    }

    // =========================================
    // NÚT START
    // =========================================

    private void btn_startActionPerformed() {

        try {
            int port = Integer.parseInt(
                    txt_port.getText().trim()
            );

            worker = new ServerWorker(port, this::log);
            worker.start();

            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);

            lbl_status.setText(
                    "Đang chạy ở cổng " + port + ". "
                    + HistoryDao.tryInsert(
                            "Server", "START " + port, "SUCCESS")
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Không mở được cổng: " + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================
    // NÚT STOP
    // =========================================

    private void btn_stopActionPerformed() {

        if (worker != null) {
            worker.stop();
            worker = null;
        }

        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);

        lbl_status.setText(
                "Đã dừng server. "
                + HistoryDao.tryInsert(
                        "Server", "STOP", "SUCCESS")
        );
    }

    // Chạy độc lập để kiểm tra
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new frm_socket_Server().setVisible(true);
        });
    }
}
