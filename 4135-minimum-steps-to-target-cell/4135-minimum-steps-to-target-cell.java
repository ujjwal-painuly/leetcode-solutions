class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int n=grid.length;
        int m=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        boolean[][] visit=new boolean[n][m];

        int[][] di={
            {-1,0},
            {0,1},
            {1,0},
            {0,-1}
        };
        int[] mask={1,2,4,8};
        for(int r=0;r<n;r++){
            for(int c=0;c<m;c++){
                for(int d=0;d<4;d++){
                    int nr=r+di[d][0];
                    int nc=c+di[d][1];
                    if(nr<0  ||  nr>=n  ||  nc<0  ||  nc>=m){
                        if((grid[r][c]&mask[d])!=0 &&  !visit[r][c]){
                            visit[r][c]=true;
                            q.add(new int[]{r,c,1});
                        }
                    }
                }
            }
        }
     
        while(!q.isEmpty()){
            int[] cur=q.poll();
            int r=cur[0];
            int c=cur[1];
            int s=cur[2];
            if(r==target[0]  &&   c==target[1]){
                return s;
            }
            for(int d=0;d<4;d++){
                int nr=r+di[d][0];
                int nc=c+di[d][1];

                if(nr<0  ||  nr>=n  ||  nc<0  ||  nc>=m){
                    continue;
                }
                int o=mask[(d+2)%4];
                if((grid[nr][nc]  & o)==0 ){
                    continue;
                }
                if(!visit[nr][nc]){
                    visit[nr][nc]=true;
                    q.add(new int[]{nr,nc,s+1});
                }
            }
        }
        return -1;
    }
}