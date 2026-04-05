package service;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.MyData;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class FileProcessor {

    private final ObjectMapper mapper;

    public FileProcessor() {
        this.mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void processFile (Path inputFile, Path outputFile) throws IOException {
        try (
                JsonGenerator generator = mapper.getFactory().createGenerator(Files.newOutputStream(outputFile));
                Stream<String> lines = Files.lines(inputFile, StandardCharsets.UTF_8)
                ) {

            generator.writeStartArray();

            lines.filter(line -> !line.isBlank())
                    .forEach(line -> {
                        MyData data = new MyData(line.split("\t"));
                        try {
                            mapper.writeValue(generator, data);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
            generator.writeEndArray();
        }
    }
}