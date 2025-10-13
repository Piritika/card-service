package ru.tearose.cardservice.service.generate;

import org.springframework.stereotype.Component;
import ru.tearose.cardservice.model.enums.CardType;

import java.security.SecureRandom;
import java.util.Map;
import java.util.Random;

@Component
public class CardNumberGenerate {

    private final SecureRandom random = new SecureRandom();

    private static final Map<CardType, String[]> CARD_BINS = Map.of(
            CardType.VISA, new String[]{"453201", "455601", "491633"},
            CardType.MIR, new String[]{"511591", "515462", "525454"},
            CardType.MASTERCARD, new String[]{"506599", "509095", "512234"}
    );

    public String generate(CardType cardType) {
        String[] bins = CARD_BINS.get(cardType);
        String bin = bins[random.nextInt(bins.length)];

        StringBuilder cardNumber = new StringBuilder(bin);
        for (int i = 0; i < 9; i++) {
            cardNumber.append(random.nextInt(10));
        }

        String controlDigit = calculateLuhnControlDigit(cardNumber.toString());
        cardNumber.append(controlDigit);

        return cardNumber.toString();
    }

    private String calculateLuhnControlDigit(String number) {
        int sum = 0;
        boolean alternate = false;

        for (int i = number.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(number.charAt(i));

            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = digit - 9;
                }
            }
            sum += digit;
            alternate = !alternate;
        }

        int controlDigit = (10 - (sum % 10)) % 10;
        return String.valueOf(controlDigit);
    }

    public boolean isValidCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() != 16) {
            return false;
        }
        int sum = 0;
        boolean alternate = false;

        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));

            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = digit - 9;
                }
            }
            sum += digit;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }
}
