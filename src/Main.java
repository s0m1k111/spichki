int[][] board = {
        {1,2,3,4},
        {5,2,7,8},
        {9,10,11,12},
        {13,14,15,0}
};


void main(){
    while(true){

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                IO.println(board[i][j] + "\t");
            }
            IO.println();
        }

        int num = Integer.parseInt(IO.readln("->"));
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                if (i > 0 && board[i-1][j] == 0) {
                    swap(i, j, i-1, j);
                    break;
                } else if (i < 3 && board[i+1][j] == 0) {
                    swap(i, j, i+1, j);
                    break;
                } else if (j > 0 && board[i][j-1] == 0) {
                    swap(i, j, i, j-1);
                    break;
                } else if (j < 3 && board[i][j+1] == 0) {
                    swap(i, j, i, j+1);
                    break;
                }
            }
        }
    }
}
void swap(int i, int j, int x, int y){
    try {
        if(board[x][y]==0){
            board[x][y] = board[i][j];
            board[i][j] = 0;
        }
    }catch (RuntimeException e){}
}