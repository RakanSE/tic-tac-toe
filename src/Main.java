public class Main {
    public static void main(String[] args) {

        char board [] [] = new char[3][3];
        char num = '1';

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                board [i][j] = num;
                num++;
            }
        }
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
}