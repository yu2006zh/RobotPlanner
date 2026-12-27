import java.util.ArrayList;
import java.util.List;

public class TaskPlanner {
    private Environment environment;
    private Robot robot;
    private Logger logger;

    public TaskPlanner(Environment environment, Robot robot, Logger logger) {
        this.environment = environment;
        this.robot = robot;
        this.logger = logger;
    }

    public List<String> createPlan(String task) {
        List<String> steps = new ArrayList<>();

        if (task.contains("前进")) {
            steps.add("检测前方障碍");
            steps.add("判断是否有障碍");
            steps.add("无障碍时前进");
        }

        if (task.contains("左转")) {
            steps.add("向左转");
        }

        if (task.contains("右转")) {
            steps.add("向右转");
        }

        if (task.contains("抓取")) {
            steps.add("抓取物品");
        }

        return steps;
    }
    public void execute(String task) {
        List<String> steps = createPlan(task);
        logger.log("开始处理任务：" + task);

        if (steps.isEmpty()) {
            logger.log("无法识别该任务");
            return;
        }

        boolean blocked = false;

        for (String step : steps) {
            if (blocked) {
                logger.log("前方有障碍，跳过：" + step);
                continue;
            }

            logger.log("执行步骤：" + step);

            if (step.equals("检测前方障碍")) {
                boolean hasObstacle = environment.hasObstacle();
                blocked = hasObstacle;

                logger.log("感知结果："
                        + (hasObstacle ? "有障碍" : "无障碍"));

                if (hasObstacle) {
                    logger.log("停止执行，不前进");
                }
            } else if (step.equals("判断是否有障碍")) {
                if (blocked) {
                    logger.log("判断结果：有障碍，停止后续动作");
                } else {
                    logger.log("判断结果：无障碍，继续执行");
                }
            } else if (step.equals("无障碍时前进")) {
                if (!blocked) {
                    robot.moveForward();
                    logger.log("当前位置：("
                            + robot.getX() + ", " + robot.getY() + ")");
                }
            } else if (step.equals("向左转")) {
                robot.turnLeft();
                logger.log("当前朝向：" + robot.getDirection());
            } else if (step.equals("向右转")) {
                robot.turnRight();
                logger.log("当前朝向：" + robot.getDirection());
            } else if (step.equals("抓取物品")) {
                robot.grab();
            }
        }

        logger.log("任务执行结束");


        }
}
