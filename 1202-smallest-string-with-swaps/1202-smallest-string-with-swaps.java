class Solution {
    public class Edge{
        int src;
        int dest;
        Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
        }
    }
    void dfs(ArrayList<Edge> graph[],int cur,boolean[] visit,  char[] arr,  List<Integer> idx,  List<Character>  chars){
        visit[cur]=true;
     idx.add(cur);
     chars.add(arr[cur]);
        for(int i=0;i<graph[cur].size();i++){
            Edge e=graph[cur].get(i);
            if(!visit[e.dest]){
                dfs(graph,e.dest,visit,arr,idx,chars);
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        ArrayList<Edge> graph[]=new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<pairs.size();i++){
           int u=pairs.get(i).get(0);
           int v=pairs.get(i).get(1);
           graph[u].add(new Edge(u,v));
           graph[v].add(new Edge(v,u));
        }
      
        boolean[] visit=new boolean[n];
      StringBuilder ans=new StringBuilder();
      char[] arr=s.toCharArray();
       char[] res=new char[n];
        for(int i=0;i<n;i++){
            
              
            if(!visit[i]){
                List<Integer> idx=new ArrayList<>();
               List<Character> chars = new ArrayList<>();
                dfs(graph,i,visit,arr,idx,chars);
                 Collections.sort(idx);
                  Collections.sort(chars);
                 for(int j=0;j<idx.size();j++){
                    res[idx.get(j)]=chars.get(j);
                 }
               


               
            }

        }
      
         return new String(res);
        
    }
}