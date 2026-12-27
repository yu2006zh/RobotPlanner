import java.util.Random;

public class Environment {
    private Random random = new Random();

    public boolean hasObstacle() {
        return random.nextBoolean();
    }
}
