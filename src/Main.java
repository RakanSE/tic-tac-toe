import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;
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
        while (true){

            printBoard(board);
            playerMove(board, in);

            if (checkWin(board, 'X')){
                printBoard(board);

                System.out.println("You win!");
                break;
            }
            if (isFull(board)){
                printBoard(board);

                System.out.println("It's a draw!");
                break;
            }

            computerMove(board);

            if (checkWin(board, 'O')){
                printBoard(board);

                System.out.println("Computer wins!");
                break;
            }
        }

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
            int pos;
            try {
                pos = in.nextInt();
            }catch (InputMismatchException e){
                System.out.println("Please enter number!");
                in.nextLine();
                continue;
            }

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

    public static boolean checkWin(char board[][], char player){

        for (int i = 0; i < 3; i++){
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player){
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player){
                return true;
            }
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player){
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player){
            return true;
        }

        return false;
    }

    public static boolean isFull (char board[][]){

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){

                if (board[i][j] != 'X' && board[i][j] != 'O'){
                    return false;
                }
            }
        }
        return true;
    }
}