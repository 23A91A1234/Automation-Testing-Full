import java.io.*;
import java.util.Arrays;
import java.util.List;

public class InventoryManager {
    public static void main(String args[]) throws IOException
    {
                File file=new File("Inventory.csv");
                if(!file.exists())
                {
                    file.createNewFile();
                }
                List<String[]> data = Arrays.asList(
                        new String[]{"1234", "Bhavana", "CSE"},
                        new String[]{"1209", "Mounika", "IT"},
                        new String[]{"1231", "Bhuvan", "AIML"}
                );
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

                    writer.write("ID,Name,Department");
                    writer.newLine();
                    for (String[] row : data) {
                        writer.write(String.join(",", row));
                        writer.newLine();
                    }

                    System.out.println("CSV file written successfully.");

                } catch (IOException e) {
                    e.printStackTrace();
                }
                BufferedReader reader=new BufferedReader((new FileReader(file)));
                    String col;
                    while((col=reader.readLine())!=null) {
                        System.out.println(col);
                    }

    }
}
