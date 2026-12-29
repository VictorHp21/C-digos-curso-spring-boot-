package com.example.demo.controllers;

import com.example.demo.Exceptions.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    //http://localhost:8080/math/sum/3/5

    @RequestMapping("/sum/{number1}/{number2}")
    public Double sum(
            @PathVariable("number1") String number1,
            @PathVariable("number2") String number2
    ) throws Exception {
        if(!isNumeric(number1) || !isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return convertToDouble(number1) + convertToDouble(number2);
    }

    @RequestMapping("/subtraction/{number1}/{number2}")
    public double subtracao(
            @PathVariable("number1") String number1,
            @PathVariable("number2")String number2
    ) throws Exception {
        if(!isNumeric(number1) || !isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return convertToDouble(number1) - convertToDouble(number2);
    }

    @RequestMapping("/division/{number1}/{number2}")
    public double divisao(
            @PathVariable("number1") String number1,
            @PathVariable("number2")String number2
    ) throws Exception {
        if(!isNumeric(number1) || !isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return convertToDouble(number1) / convertToDouble(number2);
    }

    @RequestMapping("/mean/{number1}/{number2}")
    public double media(
            @PathVariable("number1") String number1,
            @PathVariable("number2")String number2
    ) throws Exception {
        if(!isNumeric(number1) || !isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return (convertToDouble(number1) + convertToDouble(number2)) / 2;
    }

    @RequestMapping("/squareRoot/{number1}")
    public double media(
            @PathVariable("number1") String number1
    ) throws Exception {
        if(!isNumeric(number1)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return Math.sqrt(convertToDouble(number1));
    }





    private Double convertToDouble(String strnumber) {
        if(strnumber == null || strnumber.isEmpty()) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        String number = strnumber.replace(",", ".");

        return Double.parseDouble(number);

    }

    private boolean isNumeric(String strnumber){
        if(strnumber == null || strnumber.isEmpty()) return false;

        String number = strnumber.replace(",", "."); // trocar vírgulas por pontos

        return (number.matches("[-+]?[0-9]*\\.?[0-9]+"));
    }

    //http://localhost:8080/math/subtraction/3/5
    //http://localhost:8080/math/division/3/5


}
