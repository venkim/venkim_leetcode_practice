/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Codec {
    private static final String DELIM = ",";
    private static final String NULLX = "X";
    // Encodes a tree to a single string.
    public String serialize(Node root) {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        sb.append(""+root.val);
        sb.append(DELIM);

        while(!q.isEmpty()){
            int sz = q.size();
            while (sz-- > 0){
                Node curr = q.poll();
                int numchild = curr.children.size();
                sb.append("" + numchild);
                sb.append(DELIM);

                for(int i = 0; i < numchild; i++){
                    q.offer(curr.children.get(i));

                    sb.append(curr.children.get(i).val);
                    sb.append(DELIM);
                }
            }
        }
        return sb.toString();
    }
	
    // Decodes your encoded data to tree.
    public Node deserialize(String data) {
        if (data == null || data.length() == 0){
            return null;
        }
        String[] toks = data.split(DELIM);
        if (toks[0].equals(NULLX)){
            return null;
        }
        int idx = 0;
        String tokstr = toks[idx++];
        int tokval = Integer.parseInt(tokstr);
        Node root = new Node(tokval);
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        
        while (idx < toks.length){
            Node curr = q.poll();
            String numchildString = toks[idx++];
            int numchild = Integer.parseInt(numchildString);
            curr.children = new ArrayList<>();
            for(int i = 0; i < numchild; i++){
                String childvalStr = toks[idx++];
                int childval = Integer.parseInt(childvalStr);
                Node childNode = new Node(childval);
                curr.children.add( childNode );
                q.offer(childNode);
            }

        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));