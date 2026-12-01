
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

public class frm_DESCS extends JFrame {

    // Các điều khiển giao diện
    private JTextField txt_key;

    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;

    private JButton btn_alicekey;
    private JButton btn_bobkey;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_save;
    private JButton btn_open;

    private JLabel lbl_status;

    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 620);
        setMinimumSize(new Dimension(700, 550));
        setLayout(new BorderLayout(10, 10));

        // Tiêu đề
        JLabel lbl_title = new JLabel(
                "MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN",
                SwingConstants.CENTER
        );

        lbl_title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl_title.setBorder(
                BorderFactory.createEmptyBorder(15, 5, 10, 5)
        );

        add(lbl_title, BorderLayout.NORTH);

        // Nội dung chính
        JPanel content = new JPanel();
        content.setLayout(new javax.swing.BoxLayout(
                content, javax.swing.BoxLayout.Y_AXIS));

        content.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        // 1. Khóa HEX
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txt_key = new JTextField(22);

        row1.add(new JLabel("Key (HEX):"));
        row1.add(txt_key);

        content.add(row1);

        // 2. Nút mở khóa Alice và Bob
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btn_alicekey = new JButton("Open Alice's Key");
        btn_bobkey = new JButton("Open Bob's Key");

        row2.add(btn_alicekey);
        row2.add(btn_bobkey);

        content.add(row2);

        // 3. Plaintext
        content.add(new JLabel("Plaintext:"));

        txt_plaintext = createTextArea(3);

        content.add(createScrollPane(
                txt_plaintext, 650, 85));

        // 4. Ciphertext
        content.add(new JLabel("Ciphertext:"));

        txt_ciphertext = createTextArea(3);

        content.add(createScrollPane(
                txt_ciphertext, 650, 85));

        // 5. Các nút mã hóa và giải mã
        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btn_encrypt = new JButton("Encrypt");
        btn_decrypt = new JButton("Decrypt");

        row3.add(btn_encrypt);
        row3.add(btn_decrypt);

        content.add(row3);

        // 6. Các nút lưu và mở tệp
        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btn_save = new JButton("Save to File");
        btn_open = new JButton("Open File");

        row4.add(btn_save);
        row4.add(btn_open);

        content.add(row4);

        // 7. Trạng thái
        lbl_status = new JLabel(
                "Bấm Open Alice's Key hoặc Open Bob's Key."
        );

        lbl_status.setBorder(
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(lbl_status, BorderLayout.CENTER);

        add(new JScrollPane(content), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Gắn sự kiện
        btn_alicekey.addActionListener(
                e -> btn_alicekeyActionPerformed());

        btn_bobkey.addActionListener(
                e -> btn_bobkeyActionPerformed());

        btn_encrypt.addActionListener(
                e -> btn_encryptActionPerformed());

        btn_decrypt.addActionListener(
                e -> btn_decryptActionPerformed());

        btn_save.addActionListener(
                e -> btn_saveActionPerformed());

        btn_open.addActionListener(
                e -> btn_openActionPerformed());
    }

    private JTextArea createTextArea(int rows) {

        JTextArea area = new JTextArea(rows, 60);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        return area;
    }

    private JScrollPane createScrollPane(
            JTextArea area, int width, int height) {

        JScrollPane scroll = new JScrollPane(area);

        scroll.setPreferredSize(
                new Dimension(width, height));

        return scroll;
    }

    // ================================================
    // NÚT 1: OPEN ALICE'S KEY
    // ================================================

    private void btn_alicekeyActionPerformed() {

        try {
            txt_key.setText(
                    LocalExchange.loadText("A.txt"));

            lbl_status.setText(
                    "Đã nạp khóa DES của Alice từ A.txt.");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================================================
    // NÚT 2: OPEN BOB'S KEY
    // ================================================

    private void btn_bobkeyActionPerformed() {

        try {
            txt_key.setText(
                    LocalExchange.loadText("B.txt"));

            lbl_status.setText(
                    "Đã nạp khóa DES của Bob từ B.txt.");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================================================
    // NÚT 3: ENCRYPT
    // ================================================

    private void btn_encryptActionPerformed() {

        String plaintext = txt_plaintext.getText();

        try {
            txt_ciphertext.setText(
                    CryptoUtil.encryptDes(
                            plaintext,
                            txt_key.getText())
            );

            lbl_status.setText(
                    "Đã mã hóa DES. "
                    + HistoryDao.tryInsert(
                            "DESCS", "ENCRYPT", "SUCCESS"));

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "DESCS", "ENCRYPT", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================================================
    // NÚT 4: DECRYPT
    // ================================================

    private void btn_decryptActionPerformed() {

        try {
            txt_plaintext.setText(
                    CryptoUtil.decryptDes(
                            txt_ciphertext.getText(),
                            txt_key.getText())
            );

            lbl_status.setText(
                    "Đã giải mã DES. "
                    + HistoryDao.tryInsert(
                            "DESCS", "DECRYPT", "SUCCESS"));

        } catch (Exception ex) {

            HistoryDao.tryInsert(
                    "DESCS", "DECRYPT", "FAIL");

            JOptionPane.showMessageDialog(
                    this,
                    "Giải mã thất bại (sai khóa hoặc bản mã hỏng): "
                    + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================================================
    // NÚT 5: SAVE TO FILE
    // ================================================

    private void btn_saveActionPerformed() {

        String path = FileTextIO.saveText(
                this,
                txt_ciphertext,
                "descs_ciphertext.txt");

        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }

    // ================================================
    // NÚT 6: OPEN FILE
    // ================================================

    private void btn_openActionPerformed() {

        String path = FileTextIO.openText(
                this,
                txt_ciphertext);

        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }

    // Chạy độc lập để kiểm tra form
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new frm_DESCS().setVisible(true);
        });
    }
}
