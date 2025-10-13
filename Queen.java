public class Queen {
    public static void nqueen(char[][]board,int row,int col) {
        int n = board.length;
        if(row==n){
            for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.println(board[i][j]);
            }
            System.out.println();
            }
            return;
        }
        for(int j=0;j<n;j++){
            if(issafe(board,row,col)){
                board[row][j]='Q';
                nqueen(board,row+1, j);
                board[row][j]='.';
            }
        }
    }

    private static boolean issafe(char[][] board, int row, int col) {
        throw new UnsupportedOperationException("Unimplemented method 'issafe'");
    }
}