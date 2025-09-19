public class GamePlatform {
    public static double calculateFinalSpeed(double initialSpeed, int[] inclinations) {

        if (initialSpeed <= 0) return 0;

        double speed = initialSpeed;

        for (int i = 0; i < inclinations.length; i++) {

            speed = speed - inclinations[i];
            System.out.println("in the loop: " + i + " speed:" + speed);

            if (speed <= 0) return 0;

        }
        return speed;
    }

    public static void main(String[] args) {
        System.out.println(calculateFinalSpeed(60, new int[]{0, 30, 0, -45, 0}));
    }
}