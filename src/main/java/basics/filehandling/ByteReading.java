package basics.filehandling;

import java.io.*;

/**
 * Byte-oriented reading sketch: read a text file line by line, rebuild it while dropping
 * lines containing "Delete", then work with the bytes. NOTE: mostly exploratory - the
 * {@link java.io.ByteArrayOutputStream} at the end is created but nothing is written to
 * it, and "sample.txt" must exist for the read to succeed.
 */
public class ByteReading {

    public static void main(String[] args) throws IOException {

//        BufferedWriter bw=new BufferedWriter(new FileWriter("sample.txt"));
//        bw.write("some text");
//        bw.close();
        BufferedReader reader=new BufferedReader(new FileReader("sample.txt"));

        StringBuilder contentBuilder = new StringBuilder();

        String line;
        while ((line = reader.readLine()) != null) {
            // Example: Modify content — remove lines with "Delete"
            if (!line.contains("Delete")) {
                contentBuilder.append(line).append(System.lineSeparator());
            }
        }
        reader.close();

        contentBuilder.toString().getBytes();

        ByteArrayOutputStream baos=new ByteArrayOutputStream();

       // baos.write();

    }
}
