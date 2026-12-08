import java.io.FileNotFoundException;
import java.io.IOException;

class FileProcessor {
    void process() throws IOException {
        System.out.println("Base FileProcessor running...");
    }

    // Overloaded process(): filename only
    void process(String fileName) throws IOException {
        System.out.println("Processing file: " + fileName);
    }

    // Overloaded process(): filename + mode
    void process(String fileName, String mode) throws IOException {
        System.out.println("Processing file: " + fileName + " in mode: " + mode);
    }
}

class TextProcessor extends FileProcessor {
    // Valid: narrower checked exception (FileNotFoundException is a subclass of IOException)
    @Override
    void process() throws FileNotFoundException {
        System.out.println("TextProcessor scanning text file...");
    }

    /*
     * INVALID (would fail to compile):
     * @Override
     * void process() throws Exception { }
     * Reason: Exception is broader than IOException.
     */
}

class ImageProcessor extends FileProcessor {
    // Valid: declaring NO checked exception is also allowed
    @Override
    void process() {
        System.out.println("ImageProcessor decoding image safely...");
    }
}

public class FileProcessorDemo {
    public static void main(String[] args) {
        FileProcessor[] processors = {
            new TextProcessor(),
            new ImageProcessor()
        };

        for (FileProcessor fp : processors) {
            try {
                fp.process();
                fp.process("data.bin", "READ_ONLY");
            } catch (IOException e) {
                System.out.println("Handled IOException: " + e.getMessage());
            }
        }
    }
}
