package FilesHandling;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
public class FileReaderex {

    public static void countCharacters(String path) throws IOException{
        try(FileReader file=new FileReader(path))
        {
            int totalChars=0,vowels=0,consonants=0,spaces=0;
            int data;
            while((data=file.read())!=-1)
            {
                totalChars++;
                char ch=(char)data;
                ch=Character.toLowerCase(ch);
//                if ("aeiou".indexOf(ch) != -1) {
//                    vowels++;
//                }
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                {
                    vowels++;
                }
                else if (Character.isLetter(ch)) {
                    consonants++;
                }
                else if(ch==' ') spaces++;
            }
            System.out.println("Total characters : "+ totalChars);
            System.out.println("No of Vowels : "+vowels);
            System.out.println("No of Consonents : "+consonants);
            System.out.println("N of spaces : "+spaces);
        }
    }

    public static void main(String[] args) throws IOException {
        try {
            countCharacters("FilesHandling/data.txt");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
