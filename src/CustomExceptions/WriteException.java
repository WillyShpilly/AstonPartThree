package CustomExceptions;

import java.io.IOException;

public class WriteException extends IOException {
    public WriteException(IOException e) {}
}
