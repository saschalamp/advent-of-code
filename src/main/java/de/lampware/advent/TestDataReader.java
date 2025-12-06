package de.lampware.advent;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class TestDataReader implements AutoCloseable {

    private final BufferedReader reader;

    private TestDataReader(BufferedReader reader) {
        this.reader = reader;
    }

    public static TestDataReader getReader(String fileName) {
        InputStream is = TestDataReader.class.getResourceAsStream(fileName);
        if (is == null) {
            throw new RuntimeException("Input file not found");
        }

        InputStreamReader isr = new InputStreamReader(is);
        BufferedReader reader = new BufferedReader(isr);
        return new TestDataReader(reader);
    }

    public List<String> readLines() {
        return this.reader.lines().toList();
    }

    @Override
    public void close() {
        if (this.reader != null) {
            try {
                this.reader.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
