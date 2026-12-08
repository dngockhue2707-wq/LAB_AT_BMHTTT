
package week_05;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Bài 5.3 - Kiểm tra tính toàn vẹn tệp bằng SHA-256.
 */
public final class FileHashUtil {

    private FileHashUtil() {
    }

    /**
     * Tính SHA-256 của tệp.
     */
    public static String sha256(Path file) throws Exception {

        return HashUtil.hashFile(file, "SHA-256");
    }

    /**
     * Đường dẫn tệp lưu giá trị băm.
     */
    public static Path sidecar(Path file) {

        return file.resolveSibling(
            file.getFileName() + ".sha256"
        );
    }

    /**
     * Tính và lưu giá trị băm.
     */
    public static Path saveHash(Path file) throws Exception {

        Path side = sidecar(file);

        Files.writeString(
            side,
            sha256(file)
                + " "
                + file.getFileName()
                + System.lineSeparator(),
            StandardCharsets.UTF_8
        );

        return side;
    }

    /**
     * Kiểm tra tính toàn vẹn.
     * true = MATCH
     * false = MISMATCH
     */
    public static boolean verify(Path file) throws Exception {

        Path side = sidecar(file);

        if (!Files.exists(side)) {

            throw new IllegalStateException(
                "Chưa có tệp "
                + side.getFileName()
                + ". Hãy bấm Save Hash trước."
            );
        }

        String saved = Files.readString(
            side,
            StandardCharsets.UTF_8
        ).trim().split("\\s+")[0];

        return saved.equalsIgnoreCase(
            sha256(file)
        );
    }
}
