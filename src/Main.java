import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Main {
    public static void main(String[] args) {
        long startTime =System.currentTimeMillis();
        System.out.println("Начало работы: "+startTime+"mc");
        Path source = Paths.get("C:/ahmad22/diab2.txt");
        Path destination = Paths.get("C:/ahmad31/diab_copy.txt");

        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Файл успешно скопирован!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        long endTime =System.currentTimeMillis();
        System.out.println("Программа завершена в:"+endTime+"mc");

        long duration =endTime -startTime;
        System.out.println("Общее время работы: "+ duration+" mc");
    }
}
