import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Environment environment = new Environment();
        Robot robot = new Robot();
        Logger logger = new Logger();
        TaskPlanner planner = new TaskPlanner(environment, robot, logger);

        while (true) {
            System.out.println("\n请输入任务：");
            System.out.println("例如：前进、左转、右转、抓取、前进并抓取");
            System.out.println("输入 exit 退出");

            String task = scanner.nextLine();

            if (task.equals("exit")) {
                logger.log("程序退出");
                break;
            }

            planner.execute(task);
        }

        scanner.close();
    }
}