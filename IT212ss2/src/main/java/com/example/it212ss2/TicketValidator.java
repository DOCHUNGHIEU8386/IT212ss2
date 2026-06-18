package com.example.it212ss2;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TicketValidator {

    private static final Pattern PATTERN =
            Pattern.compile("^BUS-([A-Z]{2})-(\\d{6})$");

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyMMdd")
                    .withResolverStyle(ResolverStyle.STRICT);

    public static boolean isValid(String ticketCode) {

        if (ticketCode == null || ticketCode.isBlank()) {
            return false;
        }

        Matcher matcher = PATTERN.matcher(ticketCode);

        if (!matcher.matches()) {
            return false;
        }

        String datePart = matcher.group(2);

        try {

            LocalDate travelDate =
                    LocalDate.parse(datePart, FORMATTER);

            return !travelDate.isBefore(LocalDate.now());

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static void main(String[] args) {

        System.out.println(
                isValid("BUS-HN-260615")
        );
    }
}