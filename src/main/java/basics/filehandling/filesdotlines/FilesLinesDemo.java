package basics.filehandling.filesdotlines;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

/**
 * NIO line reading: {@code Files.lines(path)} returns a lazy {@code Stream<String>} that
 * is collected into a List here. {@code data.txt} must exist under
 * src/main/java/basics/filehandling/filesdotlines. (The stream should ideally be closed;
 * try-with-resources would do that.)
 */
public class FilesLinesDemo {

    public static void main(String[] args) throws IOException {

        List<String> lines = Files.lines(Paths.get("src//main//java//basics//filehandling//filesdotlines//data.txt"))
                .collect(Collectors.toList());

        //[this is line 1, this is line 2, this is line 3]

        System.out.println(lines);

    }
}
