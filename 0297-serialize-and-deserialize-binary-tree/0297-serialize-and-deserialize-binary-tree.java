/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    private static final String DELIM = ":";
    private static final String NULLX = "X";
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()){
            TreeNode curr = q.poll();
            if (curr == null){
                sb.append(NULLX);
                sb.append(DELIM);
            } else {
                sb.append(curr.val);
                sb.append(DELIM);

                q.offer(curr.left);
                q.offer(curr.right);
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.length() == 0){
            return null;
        }
        String[] toks = data.split(DELIM);
        int idx = 0;
        String rstr = toks[idx++];
        int rval = Integer.parseInt(rstr);
        TreeNode root = new TreeNode(rval);

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty() && idx < toks.length){
            TreeNode curr = q.poll();

            String lftstr = toks[idx++];
            if (lftstr.equals(NULLX)){
                curr.left = null;
            } else {
                int lftval = Integer.parseInt(lftstr);
                TreeNode lftnode = new TreeNode(lftval);
                curr.left = lftnode;
                q.offer(curr.left);
            }

            String rgtstr = toks[idx++];
            if (rgtstr.equals(NULLX)){
                curr.right = null;
            } else {
                int rgtval = Integer.parseInt(rgtstr);
                TreeNode rgtnode = new TreeNode(rgtval);
                curr.right = rgtnode;
                q.offer(curr.right);
            }
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));