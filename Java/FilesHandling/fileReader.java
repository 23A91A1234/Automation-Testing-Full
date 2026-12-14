package FilesHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class fileReader {
    static void main(String[] args) throws IOException {
        File file=new File("FilesHandling/data.txt");
        if(!file.exists())
        {
            file.createNewFile();
        }
       FileReader fis=new FileReader(file);
        String test="";
        int val;
        while((val=fis.read())!=-1)
        {
            test+=String.valueOf((char)val);
//            System.out.print((char)val);
        }
        System.out.println(test);
        fis.close();

    }
}
