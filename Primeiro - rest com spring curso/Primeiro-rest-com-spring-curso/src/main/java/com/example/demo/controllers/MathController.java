package com.example.demo.controllers;

import com.example.demo.Converters.NumberConverter;
import com.example.demo.Exceptions.UnsupportedMathOperationException;
import com.example.demo.Math.SimpleMath;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    //http://localhost:8080/math/sum/3/5

    private SimpleMath math = new SimpleMath();

    @RequestMapping("/sum/{number1}/{number2}")
    public Double sum(
            @PathVariable("number1") String number1,
            @PathVariable("number2") String number2
    ) throws Exception {
        if(!NumberConverter.isNumeric(number1) || !NumberConverter.isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return math.sum(NumberConverter.convertToDouble(number1),  NumberConverter.convertToDouble(number2));
    }

    @RequestMapping("/subtraction/{number1}/{number2}")
    public double subtracao(
            @PathVariable("number1") String number1,
            @PathVariable("number2")String number2
    ) throws Exception {
        if(!NumberConverter.isNumeric(number1) || !NumberConverter.isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return math.subtracao(NumberConverter.convertToDouble(number1), NumberConverter.convertToDouble(number2));
    }

    @RequestMapping("/division/{number1}/{number2}")
    public double divisao(
            @PathVariable("number1") String number1,
            @PathVariable("number2")String number2
    ) throws Exception {
        if(!NumberConverter.isNumeric(number1) || !NumberConverter.isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return math.divisao(NumberConverter.convertToDouble(number1) , NumberConverter.convertToDouble(number2));
    }

    @RequestMapping("/mean/{number1}/{number2}")
    public double media(
            @PathVariable("number1") String number1,
            @PathVariable("number2")String number2
    ) throws Exception {
        if(!NumberConverter.isNumeric(number1) || !NumberConverter.isNumeric(number2)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return math.media(NumberConverter.convertToDouble(number1), NumberConverter.convertToDouble(number2));
    }

    @RequestMapping("/squareRoot/{number1}")
    public double raizQuadrada(
            @PathVariable("number1") String number1
    ) throws Exception {
        if(!NumberConverter.isNumeric(number1)) throw new UnsupportedMathOperationException("Please set a " +
                "numeric value");

        return math.raizQuadrada(NumberConverter.convertToDouble(number1));
    }


    //http://localhost:8080/math/subtraction/3/5
    //http://localhost:8080/math/division/3/5


}
