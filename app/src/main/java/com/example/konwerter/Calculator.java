package com.example.konwerter;
public class Calculator {
    public static int konwertujNaDziesietny(int base, String num){
        int wynik = 0;
        int power = 1;
        for (int i = num.length() - 1;i >= 0 ;i--){
            if((int) num.charAt(i) >= (int) 'A' && (int) num.charAt(i) <= (int) 'F'){
                wynik = wynik + ((int) num.charAt(i) - 55) * power;
            }else{
                int digit = Integer.parseInt(num.charAt(i) + "");
                wynik = wynik + digit * power;
            }
            power = power * base;
        }
        return wynik;
    }
    public static String konwertujZDziesietnego(int base, int num){
        if(base > 16 || base < 2){
            System.out.println("Ten calc obsluguje tylko systemy o podstawie 2-16");
            return "";
        }
        String convertedNumber = "";
        while (num > 0){
            int digit = num % base;
            if (digit >= 10){
                convertedNumber = (char) (digit + 55) + convertedNumber;
            }else {
                convertedNumber = digit + convertedNumber;
            }
            num = num / base;
        }

        return convertedNumber;
    }

}

