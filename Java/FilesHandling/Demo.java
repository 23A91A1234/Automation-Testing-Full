package FilesHandling;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.*;

public class Demo {
    //AbsolutePath--> full path
    //relative Path--> using .
    public static void main(String[] args) throws IOException {
//        File fs=new File("./Manual.txt");
//        fs.createNewFile();//-->give boolean result
        //if(fs.exists()) ->fs.delete();
        //System.out.println(fs.exists());//-->tells whether file exists or no
        //System.out.println(fs.isHidden());//--> tell hidden file or not
        //fs.setWritable(true);
//        File fs=new File("./Resources");
//        fs.mkdir();
//        fs.delete();
        File fs=new File("../Java");
        System.out.println(Arrays.toString(fs.list()));
        System.out.println(fs.getPath());
        System.out.println(fs.getName());
        System.out.println(fs.getParent());
        System.out.println(new Date(fs.lastModified()));
        System.out.println(fs.isFile());
        System.out.println(fs.isDirectory());
    }
}
