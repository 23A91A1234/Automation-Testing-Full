package FilesHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class BufferReaderex {
    public static void main(String[] args) throws IOException {
        File file = new File("FilesHandling/data.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        BufferedReader fis = new BufferedReader(new FileReader(file));
        String val;
        while ((val = fis.readLine()) != null) {
            System.out.println(val);
        }
        fis.close();
    }
}
