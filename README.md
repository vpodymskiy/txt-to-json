# TXT to JSON Converter

Converts CSV/TSV files of Spanish postal code data into formatted JSON.

## Features
- Reads text files with tab- or comma-separated columns
- Validates column count and fills missing data with "N/A"
- Writes output as a pretty-formatted JSON array

## Usage

Example Java code to run the converter:

    import service.FileProcessor;
    import java.nio.file.Path;

    public class Main {
        public static void main(String[] args) throws Exception {
            Path inputFile = Path.of("files/cp.txt");
            Path outputFile = Path.of("output.json");

            FileProcessor processor = new FileProcessor();
            processor.processFile(inputFile, outputFile);

            System.out.println("Done! JSON saved to " + outputFile.toAbsolutePath());
        }
    }

## Requirements
- Java 17+
- Jackson Databind library

## License
MIT
