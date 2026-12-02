class Node{
    int id;
    int parentId;
    List<Integer> neighbourIds;
    Node(int id){
        neighbourIds = new ArrayList<>();
        this.id=id;
        parentId = -1;
    }
}
class Solution {
    public boolean validTree(int n, int[][] edges) {
        //build the graph
        List<Node> nodes = new ArrayList<>();
        for(int i=0; i<n; i++){
            nodes.add(new Node(i));
        }
        for(int[] edge:edges){
            int from = edge[0];
            int to = edge[1];
            nodes.get(from).neighbourIds.add(to);
            nodes.get(to).neighbourIds.add(from);
        }
        //check for edges in an undirected graph: use a visited set, do dfs and if we see a neighbour that is NOT the parent and IS visited -> invalid
        Set<Integer> visitedIds = new HashSet<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        visitedIds.add(0);
        while(!stack.isEmpty()){
            int current = stack.pop();
            Node currentNode = nodes.get(current);
            for(int ne : currentNode.neighbourIds){
                if(currentNode.parentId!=ne){
                    if(visitedIds.contains(ne)){
                        return false;
                    } 
                    nodes.get(ne).parentId = current;
                    stack.push(ne);
                    visitedIds.add(ne);
                }

            }
        }
        return visitedIds.size()==n;
    }
}