import java.io.File;
import java.util.List;

public class FileProcessor {
    public void process(String path) {
        long startTime = System.currentTimeMillis();
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("Ошибка: файл не найден.");
            return;
        }
        if (!file.isFile()) {
            System.out.println("Ошибка: это не файл.");
            return;
        }
        if (!file.canRead()) {
            System.out.println("Ошибка: нет прав на чтение файла.");
            return;
        }
        List<AddressData> list = null;
        if (path.toLowerCase().endsWith(".csv")) {
            CsvParser parser = new CsvParser();
            list = parser.parse(file);
        } else if (path.toLowerCase().endsWith(".xml")) {
            XmlParser parser = new XmlParser();
            try {
                list = parser.parse(file);
            }
            catch (Exception e) {
                System.out.println("Ошибка Xml");
            }
        } else {
            System.out.println("Ошибка: поддерживаются только CSV и XML файлы.");
            return;
        }
        if (list == null || list.isEmpty()) {
            System.out.println("Файл не содержит данных.");
            return;
        }
        System.out.println("\nСтрок считано: " + list.size());
        StatsProcessor stats = new StatsProcessor();
        stats.process(list);
        long endTime = System.currentTimeMillis();
        System.out.println("\nВремя обработки: " + (endTime - startTime) + " ms (мс)");
    }
}
