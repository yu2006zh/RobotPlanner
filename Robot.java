public class Robot {
    private int x;
    private int y;
    private String direction;

    public Robot() {
        this.x = 0;
        this.y = 0;
        this.direction = "东";
    }

    public void moveForward() {
        switch (direction) {
            case "东":
                x++;
                break;
            case "西":
                x--;
                break;
            case "南":
                y--;
                break;
            case "北":
                y++;
                break;
        }
    }

    public void turnLeft() {
        switch (direction) {
            case "东":
                direction = "北";
                break;
            case "北":
                direction = "西";
                break;
            case "西":
                direction = "南";
                break;
            case "南":
                direction = "东";
                break;
        }
    }

    public void turnRight() {
        switch (direction) {
            case "东":
                direction = "南";
                break;
            case "南":
                direction = "西";
                break;
            case "西":
                direction = "北";
                break;
            case "北":
                direction = "东";
                break;
        }
    }

    public void grab() {
        System.out.println("机器人执行：抓取物品");
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getDirection() {
        return direction;
    }
}
