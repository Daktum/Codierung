public class BinaererSuchbaum {

    public static void main(String[] args) {
        BinTree b0 = new BinTree(5);   // Wurzel
        BinTree b1 = new BinTree(3);
        BinTree b2 = new BinTree(8);
        BinTree b3 = new BinTree(4);
        BinTree b4 = new BinTree(7);

        b0.setLeft(b1);
        b0.setRight(b2);
        b1.setLeft(b3);
        b1.setRight(b4);

        System.out.println(minimum(b0));
    }

    static void delete(BinTree p, int item) {
        if (p.isEmpty()) return;
        if (item > (int) p.getItem()) {
            delete(p.getRight(), item);
        }
        if (item < (int) p.getItem()) {
            delete(p.getLeft(), item);
        } else {
            if (p.isLeaf()) {
                p.setEmpty();
            } else if (p.getRight().isEmpty()) {
                p.setItem(p.getLeft().getItem());
                p.setLeft(p.getLeft().getLeft());
                p.setRight(p.getLeft().getRight());
            } else if (p.getLeft().isEmpty()) {
                p.setItem(p.getRight().getItem());
                p.setLeft(p.getRight().getLeft());
                p.setRight(p.getRight().getRight());
            } else {
                int min = minimum(p.getRight());
                delete(p.getRight(), min);
                p.setItem(min);
            }
        }
    }

    public static boolean contains(BinTree p, Integer item) {
        if (p.isEmpty()) return false;
        if (p.getItem() == item) return true;
        if (item > (int) p.getItem()) {
            return contains(p.getRight(), item);
        }
        if (item < (int) p.getItem()) {
            return contains(p.getLeft(), item);
        }
        System.out.println(false);
        return false;
    }

    static int minimum(BinTree p) {
        if (p.isLeaf()) {
            return (int) p.getItem();
        }
        return minimum(p.getLeft());
    }

}
