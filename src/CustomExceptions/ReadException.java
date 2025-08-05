package CustomExceptions;

import java.io.IOException;

public class ReadException extends IOException {
    public ReadException(IOException e) {}
}
