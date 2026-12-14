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



/// logic 
/*
- Level 1 → Left to Right
- Level 2 → Right to Left
- Level 3 → Left to Right
- Level 4 → Right to Left
*/

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null)
            return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean leftToRight = true;
        while(!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = q.size();
            for(int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                //level.add(node.val);

                if(leftToRight){
                    level.add(node.val); //add at end as usual 
                }
                else{
                    level.add(0, node.val); //adds in beginning
                }

                if(node.left != null)
                    q.add(node.left);
                if(node.right != null)
                    q.add(node.right);
            }
            
            // if(!leftToRight){
            //     Collections.reverse(level);
            //  }


            ans.add(level);
            
            leftToRight = !leftToRight;
        }
        return ans;
    }
}
