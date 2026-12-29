package sandbox;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class ReleaseLabel {
    private ReleaseLabel() {}

    public static String read() throws IOException {
        try (InputStream input = ReleaseLabel.class.getResourceAsStream("/release-label.txt")) {
            if (input == null) {
                throw new IOException("Packaged release label is missing");
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8).trim();
        }
    }
}
