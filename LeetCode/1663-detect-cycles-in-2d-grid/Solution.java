class Solution {
    static class Pair{
        int r,c;
        int pr,pc;
        Pair(int r, int c, int pr, int pc){
            this.r=r;
            this.c=c;
            this.pr=pr;
            this.pc=pc;
        }
    }
    int rows, cols;
    int[] rDir={-1,1,0,0};
    int[] cDir={0,0,-1,1};

    public boolean containsCycle(char[][] grid) {
        rows=grid.length;
        cols=grid[0].length;

        boolean[][] vis=new boolean[rows][cols];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(!vis[i][j]){
                    if(bfs(i,j,grid,vis)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    boolean bfs(int row, int col, char[][] grid, boolean[][] vis){
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(row,col,-1,-1));
        vis[row][col]=true;

        char target=grid[row][col];

        while(!q.isEmpty()){
            Pair curr=q.poll();
            int currR=curr.r;
            int currC=curr.c;
            int parR=curr.pr;
            int parC=curr.pc;

            for(int i=0; i<4; i++){
                int nR=currR+rDir[i];
                int nC=currC+cDir[i];

                if(isValid(nR,nC) && grid[nR][nC]==target){
                    if(!vis[nR][nC]){
                        vis[nR][nC]=true;

                        q.add(new Pair(nR,nC,currR,currC));
                    } else if(nR != parR || nC!=parC){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    boolean isValid(int r, int c){
        return r>=0 && r<rows && c>=0 && c<cols;
    }
}