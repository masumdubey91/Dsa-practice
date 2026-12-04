/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode,TreeNode> parentMap=new HashMap<>();
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        TreeNode startNode=null;
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            if(node.val==start){
                startNode=node;
                 }
               if(node.left!=null){
                parentMap.put(node.left,node);
                q.add(node.left);

            }
            if(node.right!=null){
                parentMap.put(node.right,node);
                q.add(node.right);

            }
        }
        q.clear();

        Set<TreeNode> visited=new HashSet<>();
        q.add(startNode);
        visited.add(startNode);
        int time=0;
        while(!q.isEmpty()){
            int size=q.size();
            boolean spread=false;
            for(int i=0;i<size;i++){
                TreeNode node=q.poll();
                 if(node.left!=null && !visited.contains(node.left)){
                    q.add(node.left);
                    visited.add(node.left);
                    spread=true;

                }
                if(node.right!=null && !visited.contains(node.right)){
                    q.add(node.right);
                    visited.add(node.right);
                     spread=true;
                    
                }
                TreeNode parent=parentMap.get(node);
                if(parent!=null && !visited.contains(parent)){
                    q.add(parent);
                    visited.add(parent);
                     spread=true;
                }
            }
            if(spread){
                time++;
              
            }
        }
      return time;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna