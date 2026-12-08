
package week_05;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.FlowLayout;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * Bài 5.5 - Băm mật khẩu bằng BCrypt.
 * Thiết kế giao diện hoàn toàn bằng code.
 */
public class frm_BCrypt extends JFrame {

    // Khai báo các điều khiển
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JTextArea txt_hash;

    private JButton btn_hash;
    private JButton btn_verify;
    private JButton btn_register;
    private JButton btn_login;

    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {

        setTitle("BCrypt Password");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();

        setSize(720, 480);
        setMinimumSize(new Dimension(650, 440));
        setLocationRelativeTo(null);
    }

    /**
     * Khởi tạo toàn bộ giao diện.
     */
    private void initComponents() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // =========================
        // TIÊU ĐỀ
        // =========================

        JLabel lbl_title = new JLabel(
            "BĂM MẬT KHẨU BẰNG BCRYPT",
            SwingConstants.CENTER
        );

        lbl_title.setFont(
            new Font("Segoe UI", Font.BOLD, 22)
        );

        mainPanel.add(lbl_title, BorderLayout.NORTH);

        // =========================
        // PANEL NHẬP THÔNG TIN
        // =========================

        JPanel inputPanel = new JPanel(new GridBagLayout());

        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Thông tin mật khẩu")
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        inputPanel.add(
            new JLabel("Username:"),
            gbc
        );

        txt_user = new JTextField("sinhvien01", 25);

        gbc.gridx = 1;
        gbc.weightx = 1;

        inputPanel.add(txt_user, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        inputPanel.add(
            new JLabel("Password:"),
            gbc
        );

        txt_password = new JPasswordField(25);

        gbc.gridx = 1;
        gbc.weightx = 1;

        inputPanel.add(txt_password, gbc);

        // Ghi chú
        gbc.gridx = 1;
        gbc.gridy = 2;

        JLabel lbl_note = new JLabel(
            "(Ít nhất 8 ký tự)"
        );

        lbl_note.setForeground(Color.GRAY);

        inputPanel.add(lbl_note, gbc);

        // =========================
        // PANEL CÁC NÚT
        // =========================

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        btn_hash = new JButton("Hash Password");
        btn_verify = new JButton("Verify Password");
        btn_register = new JButton("Register SQL");
        btn_login = new JButton("Login SQL");

        buttonPanel.add(btn_hash);
        buttonPanel.add(btn_verify);
        buttonPanel.add(btn_register);
        buttonPanel.add(btn_login);

        // =========================
        // PANEL HIỂN THỊ HASH
        // =========================

        JPanel hashPanel = new JPanel(new BorderLayout(5, 8));

        hashPanel.setBorder(
            BorderFactory.createTitledBorder("Kết quả BCrypt")
        );

        hashPanel.add(
            new JLabel("BCrypt hash:"),
            BorderLayout.NORTH
        );

        txt_hash = new JTextArea(3, 40);

        txt_hash.setLineWrap(true);
        txt_hash.setWrapStyleWord(true);

        txt_hash.setFont(
            new Font("Monospaced", Font.PLAIN, 12)
        );

        JScrollPane scrollHash = new JScrollPane(txt_hash);

        hashPanel.add(
            scrollHash,
            BorderLayout.CENTER
        );

        // =========================
        // PANEL KẾT QUẢ
        // =========================

        JPanel resultPanel = new JPanel(
            new BorderLayout(5, 8)
        );

        resultPanel.add(
            new JLabel("Kết quả:"),
            BorderLayout.NORTH
        );

        lbl_result = new JLabel(
            "",
            SwingConstants.CENTER
        );

        lbl_result.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        resultPanel.add(
            lbl_result,
            BorderLayout.CENTER
        );

        // =========================
        // PANEL TRUNG TÂM
        // =========================

        JPanel centerPanel = new JPanel(
            new BorderLayout(10, 12)
        );

        centerPanel.add(
            inputPanel,
            BorderLayout.NORTH
        );

        centerPanel.add(
            buttonPanel,
            BorderLayout.CENTER
        );

        JPanel bottomPanel = new JPanel(
            new BorderLayout(8, 10)
        );

        bottomPanel.add(
            hashPanel,
            BorderLayout.NORTH
        );

        bottomPanel.add(
            resultPanel,
            BorderLayout.CENTER
        );

        centerPanel.add(
            bottomPanel,
            BorderLayout.SOUTH
        );

        mainPanel.add(
            centerPanel,
            BorderLayout.CENTER
        );

        // =========================
        // TRẠNG THÁI
        // =========================

        lbl_status = new JLabel(
            "Nhập mật khẩu rồi bấm Hash Password."
        );

        lbl_status.setForeground(
            new Color(70, 70, 70)
        );

        lbl_status.setBorder(
            BorderFactory.createEmptyBorder(8, 5, 0, 5)
        );

        mainPanel.add(
            lbl_status,
            BorderLayout.SOUTH
        );

        setContentPane(mainPanel);

        // =========================
        // GẮN SỰ KIỆN CÁC NÚT
        // =========================

        btn_hash.addActionListener(e -> hashPassword());

        btn_verify.addActionListener(e -> verifyPassword());

        btn_register.addActionListener(e -> registerSQL());

        btn_login.addActionListener(e -> loginSQL());
    }

    /**
     * Băm mật khẩu bằng BCrypt.
     */
    private void hashPassword() {

        String password = new String(
            txt_password.getPassword()
        );

        try {

            long start = System.currentTimeMillis();

            String hash = BCryptUtil.hash(password);

            long elapsed =
                System.currentTimeMillis() - start;

            txt_hash.setText(hash);

            lbl_result.setText("");

            lbl_status.setText(
                "Băm mất " + elapsed
                + " ms. Bấm lại: chuỗi khác (salt mới)."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Mật khẩu không hợp lệ",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Kiểm tra mật khẩu bằng BCrypt.
     */
    private void verifyPassword() {

        String password = new String(
            txt_password.getPassword()
        );

        try {

            boolean ok = BCryptUtil.verify(
                password,
                txt_hash.getText().trim()
            );

            lbl_result.setText(
                ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu"
            );

            lbl_result.setForeground(
                ok
                    ? new Color(0, 128, 0)
                    : Color.RED
            );

            lbl_status.setText(
                "Đã kiểm tra mật khẩu bằng BCrypt."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Đăng ký tài khoản vào SQL Server.
     */
    private void registerSQL() {

        String username = txt_user.getText().trim();

        String password = new String(
            txt_password.getPassword()
        );

        try {

            UserDao.register(username, password);

            lbl_result.setText(
                "ĐĂNG KÝ THÀNH CÔNG"
            );

            lbl_result.setForeground(
                new Color(0, 128, 0)
            );

            lbl_status.setText(
                "SQL Server chỉ lưu chuỗi BCrypt."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Lỗi SQL Server: " + ex.getMessage(),
                "Lỗi SQL Server",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Đăng nhập bằng tài khoản SQL Server.
     */
    private void loginSQL() {

        String username = txt_user.getText().trim();

        String password = new String(
            txt_password.getPassword()
        );

        try {

            boolean ok = UserDao.login(
                username,
                password
            );

            lbl_result.setText(
                ok
                    ? "ĐĂNG NHẬP THÀNH CÔNG"
                    : "SAI USERNAME/MẬT KHẨU"
            );

            lbl_result.setForeground(
                ok
                    ? new Color(0, 128, 0)
                    : Color.RED
            );

            lbl_status.setText(
                "Đã kiểm tra tài khoản trên SQL Server."
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Lỗi SQL Server: " + ex.getMessage(),
                "Lỗi SQL Server",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Chạy riêng form để kiểm tra.
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new frm_BCrypt().setVisible(true);
        });
    }
}
