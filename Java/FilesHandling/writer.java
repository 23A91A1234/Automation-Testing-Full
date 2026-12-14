package FilesHandling;

import java.io.*;

public class writer {
    public static void main(String[] args) throws IOException {
        File file = new File("FilesHandling/data.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
//        FileOutputStream fo =new FileOutputStream(file);
//        String s="hello";
//        for(char ch : s.toCharArray())
//        {
//            fo.write((int)ch);
//        }
//        fo.flush();
//        fo.close();

//        FileWriter fo = new FileWriter(file);
//        String s="hello this";
//        fo.write(s);
//        fo.flush();
//        fo.close();
        BufferedWriter fo =new BufferedWriter(new FileWriter(file,true));
        fo.append("\nhello this bhavana here");
        fo.close();
    }
}
