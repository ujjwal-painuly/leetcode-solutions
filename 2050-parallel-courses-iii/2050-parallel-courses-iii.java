class Solution {
    public class Edge{
        int src;
        int dest;
        Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
        }
    }
    public int minimumTime(int n, int[][] relations, int[] time) {
        ArrayList<Edge> graph[]=new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }
        int[] degree=new int[n];
        for(int i=0;i<relations.length;i++){
            int u=relations[i][0]-1;// declare the first idx are zero
            int v=relations[i][1]-1;
            graph[u].add(new Edge(u,v));// for directed
            degree[v]++;//for prerequisite

        }
        int[] finish=new int[n];
        for(int ujjwal=0;ujjwal<n;ujjwal++){
            finish[ujjwal]=time[ujjwal];
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(degree[i]==0){
                q.add(i);

            }
        }
        while(!q.isEmpty()){
            int cur=q.poll();
            for(int i=0;i<graph[cur].size();i++){
                Edge e=graph[cur].get(i);
                finish[e.dest]=Math.max(finish[e.dest],time[e.dest]+finish[e.src]);
                degree[e.dest]--;
                if(degree[e.dest]==0){
                    q.add(e.dest);
                }
            }
        }
     int ans=0;
     for(int i=0;i<n;i++){
        ans=Math.max(finish[i],ans);
     }
     return ans;
    }
}