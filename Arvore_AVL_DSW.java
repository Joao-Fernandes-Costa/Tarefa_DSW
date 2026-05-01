public class Arvore_AVL_DSW {
    static class Node {
        int key;
        Node left, right;
        Node(int key) { this.key = key; }
    }


    public static Node rotateRight(Node gr, Node par, Node ch) {
        if (par == null || ch == null) return par;
        
        par.left = ch.right;
        ch.right = par;
        
        if (gr != null) gr.right = ch;
        return ch;
    }


    public static Node rotateLeft(Node gr, Node par, Node ch) {
        if (par == null || ch == null) return par;
        
        par.right = ch.left;
        ch.left = par;
        
        if (gr != null) gr.right = ch;
        return ch;
    }


}
