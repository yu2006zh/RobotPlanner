import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Logger {
    public void log(String message) {
        String line = LocalDateTime.now() + " | " + message;
        System.out.println("[日志] " + message);

        try (FileWriter writer = new FileWriter("robot_log.txt", true)) {
            writer.write(line + "\n");
        } catch (IOException e) {
            System.out.println("日志写入失败：" + e.getMessage());
        }
    }
}
