class Solution {
   void dfs(HashMap<Integer,ArrayList<Integer>> graph,int cur,Stack<Integer> st){
            ArrayList<Integer> list=graph.get(cur);
            while(list!=null  &&   !list.isEmpty()){
                int next=list.remove(list.size()-1);
                dfs(graph,next,st);
            }
            st.push(cur);

    }
    public int[][] validArrangement(int[][] pairs) {
        HashSet<Integer> set=new HashSet<>();
      for(int i=0;i<pairs.length;i++){
            int u=pairs[i][0];
            int v=pairs[i][1];
            set.add(u);
            set.add(v);
      }
        
        int n=set.size();
        
         HashMap<Integer, Integer> in = new HashMap<>();
        HashMap<Integer, Integer> out = new HashMap<>();
        HashMap<Integer,ArrayList<Integer>> graph=new HashMap<>();
        for(int i=0;i<pairs.length;i++){
            int u=pairs[i][0];
            int v=pairs[i][1];
              if(!out.containsKey(u)){
                out.put(u,0);

              }
              out.put(u,out.get(u)+1);

               if(!in.containsKey(v)){
                in.put(v,0);

              }
                in.put(v,in.get(v)+1);


            if(!graph.containsKey(u)){
                graph.put(u,new ArrayList<>());

            }
         graph.get(u).add(v);
        }
        
        int start= pairs[0][0];
        Stack<Integer> st=new Stack<>();
        ArrayList<Integer> t=new ArrayList<>(set);
        for(int i=0;i<t.size();i++){
            int node =t.get(i);
             int indeg = 0;
            if(in.containsKey(node)){
            indeg = in.get(node);
               }

             int outdeg = 0;
          if(out.containsKey(node)){
            outdeg = out.get(node);
            }
            if (outdeg - indeg == 1) {
                start = node;
                break;
            }
        }



        dfs(graph,start,st);
        int[][] ans=new int[pairs.length][2];
        List<Integer> temp=new ArrayList<>();

        while(!st.isEmpty()){
            temp.add(st.pop());
        }
        for(int i=0;i<pairs.length;i++){
            ans[i][0]=temp.get(i);
            ans[i][1]=temp.get(i+1);
        }
        return ans;
        
    }
}