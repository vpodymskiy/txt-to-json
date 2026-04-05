import service.FileProcessor;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {

        Path inputFile = Path.of("files/cp.txt");
        Path outputFile = Path.of("output.json");

        FileProcessor processor = new FileProcessor();
        processor.processFile(inputFile, outputFile);

        System.out.println("Done! The JSON has been saved to " + outputFile.toAbsolutePath());
    }
}