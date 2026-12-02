class Solution {
    public class Edge{
        int src;
        int dest;
        Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
        }
    }
    int find(int[] p,int u){
        if(p[u]!=u){
         p[u]= find(p,p[u]);
        }
        return p[u];
    }
  int union(int[] p,int u,int v){
    
     return    p[u]=v;
     
     }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        ArrayList<Edge> graph[]=new ArrayList[n];
        boolean[] ans=new boolean[requests.length];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }
        int[] p=new int[n];
        for(int i=0;i<n;i++){
            p[i]=i;
        }
        for(int i=0;i<restrictions.length;i++){
            int u=restrictions[i][0];
            int v=restrictions[i][1];
            graph[u].add(new Edge(u,v));
            graph[v].add(new Edge(v,u));
          

        }
    boolean[] visit=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int u=requests[i][0];
            int v=requests[i][1];
            int pu=find(p,u);
            int pv=find(p,v);
            if(pu!=pv ){
                boolean flag=false;
              for(int k=0;k<restrictions.length;k++){
                  int x=restrictions[k][0];
                  int y=restrictions[k][1];
                 int px=find(p,x);
                 int py=find(p,y);

                 if(px==pu  &&  py==pv  ||  px==pv  &&  py==pu){
                    flag=true;
                 }
                  
                
            }
            if(!flag){
                ans[i]=true;
                 union(p,pu,pv);
            }
             
            
        

        }
            else if(pu==pv){
              
                ans[i]=true;
            }
        }
         

    return ans;
      
    }
}