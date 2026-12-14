package FilesHandling;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class scanner {
    static void main(String[] args) throws IOException {
        File file=new File("FilesHandling/data.txt");
        if(!file.exists())
        {
            file.createNewFile();
        }
        Scanner sc=new Scanner(file);
        while(sc.hasNext()) {
            System.out.println(sc.nextLine());
        }
        sc.close();

    }
}
