
import java.math.BigInteger;

public class IBAN {

    public static void main(String[] args) {
        int digit = checkDigit("1314", "37040044", "0532013000");

        System.out.printf("Prüfziffer: %02d%n", digit);
    }

    static int checkDigit(String countryCode, String BLZ, String number) {
        String iban = createIBAN(countryCode, BLZ, number);
        int rest = calculateRest(iban);

        return 98 - rest;
    }

    static String createIBAN(String countryCode, String BLZ, String number) {
        return BLZ + number + countryCode + "00";
    }

    static int calculateRest(String iban) {
        BigInteger number = new BigInteger(iban);

        return number.mod(BigInteger.valueOf(97)).intValue();
    }

}