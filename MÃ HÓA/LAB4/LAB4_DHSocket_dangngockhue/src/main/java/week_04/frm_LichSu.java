
package week_04;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;

public class frm_LichSu extends JFrame {

    private JTable tbl_history;
    private JButton btn_refresh;
    private JLabel lbl_status;

    public frm_LichSu() {
        initComponents();
        setLocationRelativeTo(null);
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
    }

    private void initComponents() {

        setTitle("Lịch sử thao tác (SQL Server)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 420);
        setLayout(new BorderLayout(10, 10));

        // Tiêu đề
        JLabel lbl_title = new JLabel(
                "LỊCH SỬ THAO TÁC - BẢNG DBO.EVENTHISTORY",
                SwingConstants.CENTER
        );

        lbl_title.setFont(
                new Font("Segoe UI", Font.BOLD, 18)
        );

        add(lbl_title, BorderLayout.NORTH);

        // Bảng lịch sử
        tbl_history = new JTable();
        tbl_history.setRowHeight(25);
        tbl_history.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );

        JScrollPane scrollPane = new JScrollPane(tbl_history);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Khu vực phía dưới
        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 5)
        );

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
        );

        btn_refresh = new JButton("Tải lại");
        buttonPanel.add(btn_refresh);

        lbl_status = new JLabel("Đang tải...");

        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(lbl_status, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Sự kiện nút
        btn_refresh.addActionListener(e -> loadData());
    }

    /** Đọc 50 dòng mới nhất từ SQL Server và hiện lên JTable. */
    private void loadData() {

        try {
            tbl_history.setModel(
                    HistoryDao.loadLatest(50)
            );

            lbl_status.setText(
                    "Đã tải " + tbl_history.getRowCount()
                    + " dòng mới nhất từ dbo.EventHistory."
            );

        } catch (SQLException ex) {

            lbl_status.setText(
                    "Không đọc được lịch sử: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new frm_LichSu().setVisible(true);
        });
    }
}
