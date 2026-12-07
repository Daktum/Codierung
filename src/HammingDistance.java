public class HammingDistance {

    public static void main(String[] args) {
        String[] code = {
                "0011010", "0101010", "1100110", "0111001", "0000010"
        };

        int out = hamming(code);
        System.out.println(out);
    }

    static int hamming(String[] code) {
        int min = code[0].length();
        for (int i = 0; i < code.length-1; i++) {
            for (int j = i+1; j < code.length-1; j++) {
                int[] one = code[i].chars().map(Character::getNumericValue).toArray();
                int[] two = code[j].chars().map(Character::getNumericValue).toArray();
                int dist = distance(one, two);
                if (dist < min ) {
                    min = dist;
                }
            }
        }
        return min;
    }

    static int distance(int[] one, int[] two) {
        int distance = 0;
        for (int i = 0; i < one.length; i++) {
            if (one[i] != two[i]) {
                distance++;
            }

        }
        return distance;
    }


}
