public class SplayTree {

    private Node root;

    public long operations = 0;

    // ================= ROTATIONS =================

    private void rotateLeft(Node x) {
        operations++;

        Node y = x.right;

        if (y != null) {
            x.right = y.left;

            if (y.left != null)
                y.left.parent = x;

            y.parent = x.parent;
        }

        if (x.parent == null) {
            root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }

        if (y != null)
            y.left = x;

        x.parent = y;
    }

    private void rotateRight(Node x) {
        operations++;

        Node y = x.left;

        if (y != null) {
            x.left = y.right;

            if (y.right != null)
                y.right.parent = x;

            y.parent = x.parent;
        }

        if (x.parent == null) {
            root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }

        if (y != null)
            y.right = x;

        x.parent = y;
    }

    // ================= SPLAY =================

    private void splay(Node x) {

        while (x.parent != null) {

            // Zig
            if (x.parent.parent == null) {

                if (x.parent.left == x)
                    rotateRight(x.parent);
                else
                    rotateLeft(x.parent);
            }

            // Zig-Zig
            else if (x.parent.left == x &&
                    x.parent.parent.left == x.parent) {

                rotateRight(x.parent.parent);
                rotateRight(x.parent);
            }

            else if (x.parent.right == x &&
                    x.parent.parent.right == x.parent) {

                rotateLeft(x.parent.parent);
                rotateLeft(x.parent);
            }

            // Zig-Zag
            else if (x.parent.left == x &&
                    x.parent.parent.right == x.parent) {

                rotateRight(x.parent);
                rotateLeft(x.parent);
            }

            else {

                rotateLeft(x.parent);
                rotateRight(x.parent);
            }
        }
    }

    // ================= INSERT =================

    public void insert(int key) {

        Node z = root;
        Node p = null;

        while (z != null) {
            operations++;

            p = z;

            if (key < z.key)
                z = z.left;
            else
                z = z.right;
        }

        z = new Node(key);
        z.parent = p;

        if (p == null)
            root = z;
        else if (key < p.key)
            p.left = z;
        else
            p.right = z;

        splay(z);
    }

    // ================= SEARCH =================

    public Node search(int key) {

        Node z = root;

        while (z != null) {
            operations++;

            if (key == z.key) {
                splay(z);
                return z;
            }

            if (key < z.key)
                z = z.left;
            else
                z = z.right;
        }

        return null;
    }

    // ================= DELETE =================

    public void delete(int key) {

        Node node = search(key);

        if (node == null)
            return;

        splay(node);

        if (node.left != null) {

            Node max = node.left;

            while (max.right != null) {
                operations++;
                max = max.right;
            }

            splay(max);

            max.right = node.right;

            if (node.right != null)
                node.right.parent = max;

            root = max;
            max.parent = null;
        }

        else if (node.right != null) {

            root = node.right;
            root.parent = null;
        }

        else {
            root = null;
        }
    }
}