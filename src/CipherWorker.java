import java.io.*;

public class CipherWorker {

    // Зашифр
    public void encryptFile(String inputPath, String outputPath, char key) throws IOException {
        try (Reader r = new FileReader(inputPath);
             Writer w = new ShiftWriter(new FileWriter(outputPath), key)) {
            r.transferTo(w);
        }
    }

    // Розшифр
    public void decryptFile(String inputPath, String outputPath, char key) throws IOException {
        try (Reader r = new ShiftReader(new FileReader(inputPath), key);
             Writer w = new FileWriter(outputPath)) {
            r.transferTo(w);
        }
    }

    private static class ShiftWriter extends FilterWriter {
        private final int shift;
        public ShiftWriter(Writer out, char keyChar) {
            super(out);
            this.shift = keyChar;
        }

        @Override
        public void write(int c) throws IOException {
            super.write(c + shift);
        }

        @Override
        public void write(char[] cbuf, int off, int len) throws IOException {
            for (int i = off; i < off + len; i++) cbuf[i] += shift;
            super.write(cbuf, off, len);
        }
    }

    private static class ShiftReader extends FilterReader {
        private final int shift;
        public ShiftReader(Reader in, char keyChar) {
            super(in);
            this.shift = keyChar;
        }

        @Override
        public int read() throws IOException {
            int r = super.read();
            return (r == -1) ? -1 : (r - shift);
        }

        @Override
        public int read(char[] cbuf, int off, int len) throws IOException {
            int n = super.read(cbuf, off, len);
            if (n > 0)
                for (int i = off; i < off + n; i++)
                    cbuf[i] -= shift;
            return n;
        }
    }
}
