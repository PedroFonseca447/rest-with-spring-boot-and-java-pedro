package br.com.pedro.rest_with_spring_boot_and_java_pedro.Service;

import br.com.pedro.rest_with_spring_boot_and_java_pedro.exception.UnsupportedMathOperationException;

public class NumberService {
    public static double numericDouble(String num) {
        if(num.isEmpty()){
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }

        String number =  num.replace(",", ".");// 5,00 -> 5.00
        return Double.parseDouble(number);
    }

    public static boolean isNumeric(String strNumber){

        if(strNumber == null || strNumber.isEmpty()){
            return true;
        }
        String number = strNumber.replace(".", "");
        return !number.matches("[0-9]+");
    }
}
