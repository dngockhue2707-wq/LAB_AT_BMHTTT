
package week_05;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * LAB 5 - Hàm băm, chứng chỉ số và BCrypt.
 * Menu chính của chương trình.
 */
public class frm_Menu extends JFrame {

    private JButton btn_md5;
    private JButton btn_sha;
    private JButton btn_file;
    private JButton btn_ssl;
    private JButton btn_bcrypt;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {

        setTitle("LAB 5 - Hàm băm");

        setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        initComponents();

        setSize(650, 540);
        setMinimumSize(new Dimension(600, 500));
        setLocationRelativeTo(null);
    }

    /**
     * Thiết kế giao diện menu.
     */
    private void initComponents() {

        JPanel mainPanel = new JPanel(
            new BorderLayout(15, 20)
        );

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(
                25, 35, 25, 35
            )
        );

        // =========================
        // TIÊU ĐỀ
        // =========================

        JLabel lbl_title = new JLabel(
            "<html><center>"
            + "LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ,<br>"
            + "BCRYPT"
            + "</center></html>",
            SwingConstants.CENTER
        );

        lbl_title.setFont(
            new Font("Segoe UI", Font.BOLD, 22)
        );

        lbl_title.setForeground(
            new Color(35, 65, 110)
        );

        mainPanel.add(
            lbl_title,
            BorderLayout.NORTH
        );

        // =========================
        // KHU VỰC CÁC NÚT
        // =========================

        JPanel buttonPanel = new JPanel(
            new GridLayout(7, 1, 10, 10)
        );

        btn_md5 = new JButton("5.1 MD5");

        btn_sha = new JButton("5.2 SHA");

        btn_file = new JButton("5.3 File Hash");

        btn_ssl = new JButton(
            "5.4 Chứng chỉ X.509"
        );

        btn_bcrypt = new JButton("5.5 BCrypt");

        btn_sql = new JButton(
            "Kết nối SQL Server"
        );

        btn_history = new JButton(
            "Xem lịch sử băm"
        );

        // Thêm các nút vào giao diện
        buttonPanel.add(btn_md5);
        buttonPanel.add(btn_sha);
        buttonPanel.add(btn_file);
        buttonPanel.add(btn_ssl);
        buttonPanel.add(btn_bcrypt);
        buttonPanel.add(btn_sql);
        buttonPanel.add(btn_history);

        // Định dạng nút
        JButton[] buttons = {
            btn_md5,
            btn_sha,
            btn_file,
            btn_ssl,
            btn_bcrypt,
            btn_sql,
            btn_history
        };

        for (JButton button : buttons) {

            button.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
            );

            button.setFocusPainted(false);

            button.setBackground(
                new Color(240, 245, 252)
            );

            button.setForeground(
                new Color(35, 55, 85)
            );

            button.setMargin(
                new Insets(8, 15, 8, 15)
            );
        }

        mainPanel.add(
            buttonPanel,
            BorderLayout.CENTER
        );

        // =========================
        // HƯỚNG DẪN
        // =========================

        JPanel footerPanel = new JPanel(
            new BorderLayout(5, 5)
        );

        JLabel lbl_instruction = new JLabel(
            "Chọn bài để mở form tương ứng:",
            SwingConstants.CENTER
        );

        lbl_instruction.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        JLabel lbl_footer = new JLabel(
            "LAB 5 - An toàn và Bảo mật Hệ thống thông tin",
            SwingConstants.CENTER
        );

        lbl_footer.setFont(
            new Font("Segoe UI", Font.ITALIC, 11)
        );

        lbl_footer.setForeground(Color.GRAY);

        footerPanel.add(
            lbl_instruction,
            BorderLayout.NORTH
        );

        footerPanel.add(
            lbl_footer,
            BorderLayout.SOUTH
        );

        mainPanel.add(
            footerPanel,
            BorderLayout.SOUTH
        );

        setContentPane(mainPanel);

        // =========================
        // SỰ KIỆN CÁC NÚT
        // =========================

        btn_md5.addActionListener(e ->
            new frm_MD5().setVisible(true)
        );

        btn_sha.addActionListener(e ->
            new frm_SHA().setVisible(true)
        );

        btn_file.addActionListener(e ->
            new frm_FileHash().setVisible(true)
        );

        btn_ssl.addActionListener(e ->
            new frm_SSL().setVisible(true)
        );

        btn_bcrypt.addActionListener(e ->
            new frm_BCrypt().setVisible(true)
        );

        btn_sql.addActionListener(e ->
            new frm_KetNoiSQL().setVisible(true)
        );

        btn_history.addActionListener(e ->
            new frm_LichSu().setVisible(true)
        );
    }

    /**
     * Chạy chương trình từ menu chính.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new frm_Menu().setVisible(true);
        });
    }
}
