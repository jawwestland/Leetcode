import java.util.List;

public class BoatMovements {
    public static boolean canTravelTo(boolean[][] gameMatrix, int fromRow, int fromColumn, int toRow, int toColumn) {
        //check if the coordinates are valid
        // if not return false right away.
        //I am assuming the input is clean...we could have negative in rows, in columns
        // ok so this is VERY confusing!!!!!!!!!!! it's one turn and just one grid movement grrr

        boolean validMove = true;

        for (int i = 0; i < gameMatrix.length; i++) {
            //check our

            for (int j = 0; j < gameMatrix[i].length; j++) {

            }
        }

        return validMove;

    }

    public static void main(String[] args) {
        boolean[][] gameMatrix = {
                {false, true,  true,  false, false, false},
                {true,  true,  true,  false, false, false},
                {true,  true,  true,  true,  true,  true},
                {false, true,  true,  false, true,  true},
                {false, true,  true,  true,  false, true},
                {false, false, false, false, false, false},
        };

        //there is something not covered here... a scenario where you have to go AROUND a false
        System.out.println(canTravelTo(gameMatrix, 3, 2, 2, 2)); // true, Valid move
        System.out.println(canTravelTo(gameMatrix, 3, 2, 3, 4)); // false, Can't travel through land
        System.out.println(canTravelTo(gameMatrix, 3, 2, 6, 2)); // false, Out of bounds
    }
}