/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/
class Solution {
   public Node clone( HashMap<Node,Node> map,Node node){
     if(node==null){
        return node;
     }
     if(map.containsKey(node)){
        return map.get(node);
     }
     Node clone =new Node(node.val);
      map.put(node, clone);
     for(int i=0;i<node.neighbors.size();i++){
      Node nei=node.neighbors.get(i);
      clone.neighbors.add(clone(map,nei));
      

     }
     return clone;
   }
    public Node cloneGraph(Node node) {
     HashMap<Node,Node> map=new HashMap<>();
   Node a= clone(map,node);
   return a;
 
        
    }
}