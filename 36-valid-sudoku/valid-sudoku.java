class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[]rows = new HashSet[9];
        HashSet<Character>[]columns = new HashSet[9];
        HashSet<Character>[]box = new HashSet[9];
        for(int i=0;i<9;i++)
        {
            rows[i]= new HashSet<>();
            columns[i]= new HashSet<>();
            box[i]= new HashSet<>();

        }
        for(int row =0;row<board[0].length;row++)
        {
            for(int column =0;column<board.length;column++)
            {
                char num = board[row][column];
                if(num == '.')
                {
                    continue;
                }
                int boxindex = (row/3)*3+(column/3);
                if(!box[boxindex].add(num)||!rows[row].add(num)||!columns[column].add(num))
                {
                    return false;
                }
            }
        }
        return true;
        
    }
}