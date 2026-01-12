import java.io.*;
import java.nio.file.*;

public class filestorage {

    private static final String DATA_DIR = "data";

    static {
        new File(DATA_DIR).mkdir();
    }

    public static void append(String fileName, String data) {
        try {
            Files.write(
                Path.of(DATA_DIR, fileName),
                (data + System.lineSeparator()).getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
