package FilesHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Program1 {
    public static void main(String[] args) throws IOException {
        File file=new File("FilesHandling/data.txt");
        if(!file.exists())
        {
            file.createNewFile();
        }
        FileInputStream fis=new FileInputStream(file);
        String test="";
        int val;
        while((val=fis.read())!=-1)
        {
            test+=String.valueOf((char)val);
            System.out.print((char)val);
        }
        fis.close();
    }
}
