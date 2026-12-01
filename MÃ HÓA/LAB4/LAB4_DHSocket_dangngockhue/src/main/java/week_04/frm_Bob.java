
package week_04;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.security.KeyPair;
import java.security.PublicKey;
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

public class frm_Bob extends JFrame {

    // Các biến xử lý Diffie-Hellman
    private KeyPair myKeys;
    private PublicKey peerKey;
    private byte[] secret;

    // Các điều khiển giao diện
    private JTextArea txt_mykey;
    private JTextArea txt_peerkey;
    private JTextArea txt_secret;

    private JTextField txt_fingerprint;
    private JTextField txt_deskey;

    private JLabel lbl_status;

    private JButton btn_generate;
    private JButton btn_display;
    private JButton btn_secret;
    private JButton btn_encryptkey;

    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setTitle("Bob - Diffie-Hellman");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 680);
        setMinimumSize(new Dimension(700, 620));
        setLayout(new BorderLayout(10, 10));

        // Tiêu đề
        JLabel lbl_title = new JLabel(
                "BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN",
                SwingConstants.CENTER
        );

        lbl_title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl_title.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(lbl_title, BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new javax.swing.BoxLayout(
                content, javax.swing.BoxLayout.Y_AXIS));

        content.setBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );

        // 1. Bob Generate
        btn_generate = new JButton("Bob's Key Generate");

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.add(btn_generate);
        row1.add(new JLabel("→ lưu data_lab4\\B.pub"));
        content.add(row1);

        // 2. Bob public key
        txt_mykey = createTextArea();

        content.add(new JLabel("Bob public key:"));
        content.add(createScrollPane(txt_mykey, 600, 55));

        // 3. Alice Display
        btn_display = new JButton("Alice's Key Display");

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.add(btn_display);
        row2.add(new JLabel("← đọc data_lab4\\A.pub"));
        content.add(row2);

        // 4. Alice public key
        txt_peerkey = createTextArea();

        content.add(new JLabel("Alice public key:"));
        content.add(createScrollPane(txt_peerkey, 600, 55));

        // 5. Make Secret Key
        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btn_secret = new JButton("Make Secret Key");
        row3.add(btn_secret);
        content.add(row3);

        // 6. Shared secret
        txt_secret = createTextArea();

        content.add(new JLabel("Shared secret:"));
        content.add(createScrollPane(txt_secret, 600, 55));

        // 7. Fingerprint
        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txt_fingerprint = new JTextField(22);
        txt_fingerprint.setEditable(false);

        row4.add(new JLabel("Vân tay SHA-256:"));
        row4.add(txt_fingerprint);
        row4.add(new JLabel(
                "(so sánh với form bên kia: phải giống nhau)"
        ));

        content.add(row4);

        // 8. Encrypt Secret Key
        JPanel row5 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btn_encryptkey = new JButton("Encrypt Secret Key");

        row5.add(btn_encryptkey);
        row5.add(new JLabel(
                "→ tạo khóa DES, lưu data_lab4\\B.txt"
        ));

        content.add(row5);

        // 9. DES Key
        JPanel row6 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txt_deskey = new JTextField(22);
        txt_deskey.setEditable(false);

        row6.add(new JLabel("Khóa DES (HEX):"));
        row6.add(txt_deskey);

        content.add(row6);

        // Trạng thái
        lbl_status = new JLabel("Sẵn sàng.");

        lbl_status.setBorder(
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(lbl_status, BorderLayout.CENTER);

        add(new JScrollPane(content), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Gắn sự kiện các nút
        btn_generate.addActionListener(
                e -> btn_generateActionPerformed());

        btn_display.addActionListener(
                e -> btn_displayActionPerformed());

        btn_secret.addActionListener(
                e -> btn_secretActionPerformed());

        btn_encryptkey.addActionListener(
                e -> btn_encryptkeyActionPerformed());
    }

    private JTextArea createTextArea() {
        JTextArea area = new JTextArea(2, 60);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        return area;
    }

    private JScrollPane createScrollPane(
            JTextArea area, int width, int height) {

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(
                new Dimension(width, height)
        );
        return scroll;
    }

    // =====================================================
    // NÚT 1: BOB'S KEY GENERATE
    // =====================================================

    private void btn_generateActionPerformed() {

        try {
            // Bob đọc khóa công khai của Alice
            PublicKey aliceKey =
                    LocalExchange.loadPublicKey("A.pub");

            // Bob sử dụng cùng tham số p, g của Alice
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey);

            // Lưu khóa công khai Bob
            LocalExchange.savePublicKey(
                    "B.pub", myKeys.getPublic());

            txt_mykey.setText(
                    CryptoUtil.toBase64(
                            myKeys.getPublic().getEncoded())
            );

            txt_mykey.setCaretPosition(0);

            secret = null;
            peerKey = null;

            txt_peerkey.setText("");
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");

            lbl_status.setText(
                    "<html>Đã tạo khóa Bob, lưu "
                    + LocalExchange.path("B.pub") + " "
                    + HistoryDao.tryInsert(
                            "Bob", "GENERATE_KEY", "SUCCESS")
                    + "</html>"
            );

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "Bob", "GENERATE_KEY", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // NÚT 2: ALICE'S KEY DISPLAY
    // =====================================================

    private void btn_displayActionPerformed() {

        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");

            txt_peerkey.setText(
                    CryptoUtil.toBase64(peerKey.getEncoded())
            );

            txt_peerkey.setCaretPosition(0);

            lbl_status.setText(
                    "Đã đọc khóa công khai của Alice. "
                    + HistoryDao.tryInsert(
                            "Bob", "READ_A.PUB", "SUCCESS")
            );

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "Bob", "READ_A.PUB", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // NÚT 3: MAKE SECRET KEY
    // =====================================================

    private void btn_secretActionPerformed() {

        if (myKeys == null || peerKey == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cần bấm Bob's Key Generate và "
                    + "Alice's Key Display trước."
            );

            return;
        }

        try {
            secret = CryptoUtil.sharedSecret(
                    myKeys.getPrivate(), peerKey);

            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);

            txt_fingerprint.setText(
                    CryptoUtil.fingerprint(secret)
            );

            lbl_status.setText(
                    "Bí mật chung " + secret.length
                    + " byte. "
                    + HistoryDao.tryInsert(
                            "Bob", "MAKE_SECRET", "SUCCESS")
            );

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "Bob", "MAKE_SECRET", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // NÚT 4: ENCRYPT SECRET KEY
    // =====================================================

    private void btn_encryptkeyActionPerformed() {

        if (secret == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Hãy bấm Make Secret Key trước."
            );

            return;
        }

        try {
            String desKey = CryptoUtil.toHex(
                    CryptoUtil.deriveDesKey(secret)
            );

            LocalExchange.saveText("B.txt", desKey);

            txt_deskey.setText(desKey);

            lbl_status.setText(
                    "<html>Đã lưu khóa DES vào "
                    + LocalExchange.path("B.txt") + " "
                    + HistoryDao.tryInsert(
                            "Bob", "SAVE_B.TXT", "SUCCESS")
                    + "</html>"
            );

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "Bob", "SAVE_B.TXT", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Chạy độc lập để kiểm tra form Bob
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new frm_Bob().setVisible(true);
        });
    }
}
