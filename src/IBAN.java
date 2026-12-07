
import java.math.BigInteger;

public class IBAN {

    public static void main(String[] args) {
        String countryCode = "1314";
        String BLZ = "37040044";
        String number = "0532013000";

        int digit = checkDigit(countryCode, BLZ, number);

        System.out.printf("Prüfziffer: %02d%n", digit);

        String iban = createIBAN(countryCode, BLZ, number);

        printIBAN(iban);
    }

    static int checkDigit(String countryCode, String BLZ, String number) {
        String iban = BLZ + number + countryCode + "00";

        int rest = calculateRestNoBigInteger(iban);

        return 98 - rest;
    }

    static String createIBAN(String countryCode, String BLZ, String number) {
        int digit = checkDigit(countryCode, BLZ, number);

        String iban = convertCountryCode(countryCode)
                + String.format("%02d", digit)
                + BLZ
                + number;

        return iban;
    }

    static String convertCountryCode(String countryCode) {
        String result = "";

        for (int i = 0; i < countryCode.length(); i += 2) {
            int value = Integer.parseInt(countryCode.substring(i, i + 2));

            result += (char) (value + 55);
        }

        return result;
    }

    static int calculateRest(String iban) {
        BigInteger number = new BigInteger(iban);

        return number.mod(BigInteger.valueOf(97)).intValue();
    }

    static int calculateRestNoBigInteger(String iban) {
        int rest = 0;

        for (int i = 0; i < iban.length(); i++) {
            rest = (rest * 10 + iban.charAt(i) - '0') % 97;
        }

        return rest;
    }

    static void printIBAN(String iban) {
        System.out.println("IBAN: " + iban);
    }
}
