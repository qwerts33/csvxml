import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
public class CsvParser {
    public List<AddressData> parse(File file){
        try (Scanner scanner = new Scanner(new FileReader(file))){
            List<AddressData> list = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            boolean firstLine = true;
            while((line=br.readLine())!=null){
                if(firstLine){
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(";");
                String city = parts[0].replaceAll("^\"|\"$", "");
                String street = parts[1].replaceAll("^\"|\"$", "");;
                int house =  Integer.parseInt(parts[2].replaceAll("^\"|\"$", ""));
                int floor =  Integer.parseInt(parts[3].replaceAll("^\"|\"$", ""));
                AddressData data = new AddressData(city, street, house, floor);
                list.add(data);
            }
            return list;
        } catch (Exception e){
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
        return null;
    }
}