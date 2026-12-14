import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;

public class InventoryManager {
    public static void main(String args[]) throws IOException
    {
        File file=new File("./invenory.csv");
        if(!file.exists())
        {
            file.createNewFile();
        }
        BufferedWriter bw=new BufferedWriter();
        file.append();
    }
}
