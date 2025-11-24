import java.util.Scanner;

public class Input {
    public static void inputpath() {
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.print("Введите путь к файлу или напиши 'exit' для завершения работы программы: ");
            String input = scanner.nextLine();
            if (input.equals("exit")) {
                System.out.println("Завершение работы программы.");
                break;
            }
            FileProcessor fileProcessor = new FileProcessor();
            fileProcessor.process(input);
        }
    }
}
