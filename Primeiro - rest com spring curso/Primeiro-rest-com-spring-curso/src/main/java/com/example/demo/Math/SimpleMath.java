package com.example.demo.Math;

import com.example.demo.Exceptions.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

public class SimpleMath {

    public Double sum(
             Double number1,
             Double number2
    )  {
        return number1 + number2;
    }

    public Double subtracao(
             Double number1,
             Double number2
    )  {
        return number1 - number2;
    }

    public Double multiplicacao(
            Double number1,
            Double number2
    )  {
        return number1 * number2;
    }

    public Double divisao(
            Double number1,
            Double number2
    )  {
        return number1 / number2;
    }


    public double media(
             Double number1,
             Double number2
    )  {
        return (number1 + number2) / 2;
    }


    public double raizQuadrada(
            Double number1
    ) {
        return Math.sqrt(number1);
    }

}
