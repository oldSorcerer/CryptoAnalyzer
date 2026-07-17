import lombok.experimental.UtilityClass;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Path;

@UtilityClass
public class ConsoleHelper {

    private static final BufferedReader CONSOLE = new BufferedReader(new InputStreamReader(System.in));

    public void writeMessage(String message) {
        System.out.println(message);
    }

    public String readString() throws IOException {
        return CONSOLE.readLine();
    }

    public int readInt() throws IOException {
        return Integer.parseInt(readString().trim());
    }

    public Path buildFileName(String path, String suffix) {
        Path fullPath = Path.of(path);
        Path parent = fullPath.getParent();
        String fileName = fullPath.getFileName().toString();
        String newFileName;
        if (fileName.contains(".")) {
            int index = fileName.lastIndexOf(".");
            newFileName = fileName.substring(0, index) + suffix + fileName.substring(index);
        } else {
            newFileName = fileName + suffix;
        }
        return parent.resolveSibling(newFileName);
    }
}
/*
* public static Path buildFileName(String path, String suffix) {
        Path fullName = Path.of(path);
        String fileName = fullName.getFileName().toString();
        StringBuilder builder = new StringBuilder(fileName);

        return fullName.getParent().resolve((fileName.lastIndexOf(".") >= 0 ?
                builder.insert(fileName.lastIndexOf("."), suffix) :
                builder.append(suffix)).toString());
*
*
* */