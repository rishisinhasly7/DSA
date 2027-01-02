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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        boolean isLeft = true;
         List<List<Integer>> ans = new ArrayList<>();
        Deque<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){

            List<Integer> temp = new ArrayList<>();

            int size = queue.size();

            for(int i=0;i<size;i++){

                TreeNode t = queue.poll();

                if(t != null && t.left != null){
                    queue.offer(t.left);
                    }
                if(t != null && t.right != null){
                    queue.offer(t.right);
                    }
                
                if (isLeft){
                    if(t != null)temp.addLast(t.val);
                }else{
                    if(t != null) temp.addFirst(t.val);
                }
            }
            isLeft = !isLeft;
            if(!temp.isEmpty()) ans.add(temp);
        }
        return ans;
    }
}
