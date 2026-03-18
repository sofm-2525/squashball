public class Globals {
    /**
     * Pauses execution for the specified number of milliseconds.
     * Used to control animation speed in the SquashBall thread.
     */
    public static void delay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
