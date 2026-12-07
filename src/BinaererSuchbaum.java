import java.util.ArrayList;

public class BinaererSuchbaum {

    public static void main(String[] args) {
        /*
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

        delete(b0,4);
        Baum.structure(b0);

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(7);
        list.add(11);
        list.add(12);
        list.add(20);
        list.add(23);

        System.out.println(searchNumber(list, 0, list.size()-1, 20));
        System.out.println(searchNumberIteratively(list, 19));

         */
        BinTree b0 = new BinTree(new KfzInhalt("KE", 10, 23, 114, 210));   // Wurzel
        BinTree b1 = new BinTree(new KfzInhalt("FQ", 200, 507, 1024));
        BinTree b2 = new BinTree(new KfzInhalt("MK", 1, 30, 729, 1000));
        BinTree b3 = new BinTree(new KfzInhalt("AB", 21, 517, 2021));
        BinTree b4 = new BinTree(new KfzInhalt("HA", 5, 12, 480, 1203));
        BinTree b5 = new BinTree(new KfzInhalt("LU", 20, 111, 989));
        BinTree b6 = new BinTree(new KfzInhalt("PS", 5, 99, 100, 200));
        BinTree b7 = new BinTree(new KfzInhalt("H", 17, 399, 3338));
        BinTree b8 = new BinTree(new KfzInhalt("LB", 10, 438, 500));
        BinTree b9 = new BinTree(new KfzInhalt("M", 5, 83, 114, 1024));

        b0.setLeft(b1); b0.setRight(b2);
        b1.setLeft(b3); b1.setRight(b4);
        b2.setLeft(b5); b2.setRight(b6);
        b4.setLeft(b7);
        b5.setLeft(b8); b5.setRight(b9);

        System.out.println(check(b0, "LU", 111));
    }

    static boolean check(BinTree b, String zahl, int zahlInhalt){
        if (b.isEmpty()) {
            return false;
        }
        KfzInhalt kfzInhalt = (KfzInhalt) b.getItem();
        if(kfzInhalt.zeichenkombi.compareTo(zahl) > 0){
            return check(b.getLeft(), zahl, zahlInhalt);
        } else if (kfzInhalt.zeichenkombi.compareTo(zahl) < 0) {
            return check(b.getRight(), zahl, zahlInhalt);
        }
        return searchNumber(kfzInhalt.zahlen, 0, kfzInhalt.zahlen.size()-1, zahlInhalt);
    }

    static boolean searchNumberIteratively(ArrayList<Integer> list, int num) {
        int left = 0;
        int right = list.size()-1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) == num) {
                return true;
            }
            if (list.get(mid) < num) {
                left = mid + 1;
            }
            if (list.get(mid) > num) {
                right = mid - 1;
            }
        }
        return false;
    }


    static boolean searchNumber(ArrayList<Integer> list, int left, int right, int num) {
        if (left > right) {
            return false;
        }
        int mid = (left + right) / 2;
        if (list.get(mid).equals(num)) {
            return true;
        } else if (list.get(mid) > num) {
            return searchNumber(list, left, mid - 1, num);
        } else {
            return searchNumber(list, mid + 1, right, num);
        }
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
