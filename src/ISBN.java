import java.util.Arrays;
import java.util.Scanner;

public class ISBN {

    public static void main(String args[]) {
        System.out.println(checkDigit("978316148410"));
    }


    static int checkDigit(String ISBN){
        int[] isbn = ISBN.chars()
                .map(Character::getNumericValue)
                .toArray();
        int digit = 0;

        for (int i = 0; i < 12; i++){
            if (i%2 == 0){
                digit += isbn[i]*1;
            }else{
                digit += isbn[i]*3;
            }
        }
        return (10 - (digit % 10)%10);
    }

}
