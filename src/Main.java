import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        char board [] [] = new char[3][3];
        char num = '1';

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                board [i][j] = num;
                num++;
            }
        }
        printBoard(board);
        playerMove(board, in);
        printBoard(board);
        computerMove(board);
        printBoard(board);

    }
    public static void printBoard(char board[][]){

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){

                System.out.print(" " + board[i][j] +" ");
                if (j < 2){
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < 2){
                System.out.println("---+---+---");
            }
        }
    }

    public static void playerMove(char board[][], Scanner in){

        while (true){
            System.out.print("Enter position (1-9): ");
            int pos = in.nextInt();

            if (pos < 1 || pos > 9){
                System.out.println("Invalid position! Chose from 1 to 9");
                continue;
            }

            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if (board[row][col] == 'X' || board[row][col] == 'O'){
                System.out.println("This position is taken! Try again");
            }
            else {
                board[row][col] ='X';
                break;
            }
        }
    }

    public static void computerMove(char board[][]){

        Random rand = new Random();

        while (true){

            int pos = rand.nextInt(9) + 1;

            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if (board[row][col] != 'X' && board[row][col] != 'O'){
                board[row][col] = 'O';

                System.out.println("computer chose: " + pos);
                break;
            }
        }
    }
}