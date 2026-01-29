package com.la.apb.mobileservice.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Random;

public class Util {
    public static Gson gson = new GsonBuilder()
            .disableHtmlEscaping()
//            .serializeNulls()
            .setPrettyPrinting().create();

    public static String genReference() {
        char[] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder((100000000 + rnd.nextInt(900000000)) + "");
        for (int i = 0; i < 7; i++)
            sb.append(chars[rnd.nextInt(chars.length)]);
        return sb.toString();
    }

    public static String generateRandomTextAndNumber(int length) {
        String code = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int rnd = (int) Math.floor(Math.random() * code.length());
            res.append(code.charAt(rnd));
        }
        return "AESCROSS" + res;
    }

    public static String settlementDateTime(String strDate) {
        final String substring = strDate.substring(0, 8);

        LocalDate date = LocalDate.parse(substring, DateTimeFormatter.BASIC_ISO_DATE);

        LocalTime currentTime = LocalTime.now();

        LocalDateTime combinedDateTime = LocalDateTime.of(date, currentTime);
        return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(combinedDateTime);
    }

    public static String generateReference() {
        return generateRandomTextAndNumber(12);
    }

    public static String dateTimeFormat() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        return formatter.format(date);
    }

    public static String stripNonValidXMLCharacters(String in) {
        StringBuilder out = new StringBuilder(); // Used to hold the output.
        char current; // Used to reference the current character.

        if (in == null || ("".equals(in))) return ""; // vacancy test.
        for (int i = 0; i < in.length(); i++) {
            current = in.charAt(i); // NOTE: No IndexOutOfBoundsException caught here; it should not happen.
            if (current == 0x9 || current == 0xA || current == 0xD || current >= 0x20 && current <= 0xD7FF || current >= 0xE000 && current <= 0xFFFD)
                out.append(current);
        }
        return out.toString();
    }

    public static String forbiddenString = "= \" ~ [ ] { } \\ &lt; ! &amp; $ * ; ^ % _ &gt; ` # @ & % < >";

    public static String removeForbidden(String input) {
        String[] fbs = forbiddenString.split("\\s");
        for (String fb : fbs) {
            input = input.replace(fb, " ");
        }
        return input;
    }
}
