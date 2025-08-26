public class powerBallTicket {
    public static void main(String[] args) {
        int[] whiteBalls = new int[5];
        int[] powerBall = new int[1];

        /*Selecting white balls*/
        for (int i= 0; i< whiteBalls.length; i++){
            whiteBalls[i] = (int)(Math.random()*69) + 1;
        }

        /*Selecting powerBall */

        powerBall[0] = (int)(Math.random()*26) + 1;

        /*printing the ticket */

        System.out.print("White Balls: ");
        for (int ball : whiteBalls){
            System.out.print(ball + " ");
        }

        System.out.println("\nPowerBall: " + powerBall[0]);


    }
}