package br.com.pedro.rest_with_spring_boot_and_java_pedro.controllers;

import br.com.pedro.rest_with_spring_boot_and_java_pedro.Service.NumberService;
import br.com.pedro.rest_with_spring_boot_and_java_pedro.exception.UnsupportedMathOperationException;
import br.com.pedro.rest_with_spring_boot_and_java_pedro.methods.CalculatorOperatorMethod;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.apache.tomcat.util.http.parser.HttpParser.isNumeric;

@RestController
@RequestMapping("/math")
public class MathController {

    CalculatorOperatorMethod math = new CalculatorOperatorMethod();


    // http://localhost:8080/calculo/sum/5/4

    @RequestMapping("/sum/{num1}/{num2}")
    public Double soma(@PathVariable("num1") String num1,
                       @PathVariable("num2")String num2) throws Exception {


        if(NumberService.isNumeric(num1) || NumberService.isNumeric(num2)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }

        return math.soma(Double.parseDouble(num1), Double.parseDouble(num2));

    }


    @RequestMapping("/divisao/{num1}/{num2}")
    public Double divisao(@PathVariable("num1") String num1, @PathVariable("num2") String num2) throws Exception{

        if(NumberService.isNumeric(num1) || NumberService.isNumeric(num2)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }
        return math.divisao(Double.parseDouble(num1), Double.parseDouble(num2));
    }

    @RequestMapping("/subtracao/{num1}/{num2}")
    public Double subtracao(@PathVariable("num1") String num1, @PathVariable("num2") String num2 ) throws Exception{
        if(NumberService.isNumeric(num1) || NumberService.isNumeric(num2)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }
        return math.subtracao(Double.parseDouble(num1), Double.parseDouble(num2));
    }
    @RequestMapping("/multiplicacao/{num1}/{num2}")
    public Double multiplicacao(@PathVariable("num1") String num1, @PathVariable("num2") String num2) throws Exception{
        if(NumberService.isNumeric(num1) || NumberService.isNumeric(num2)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }
        return math.multiplicacao(Double.parseDouble(num1), Double.parseDouble(num2));
    }


    @RequestMapping("/potenciacao/{num1}/{num2}")
    public Double potenciacao(@PathVariable("num1") String num1, @PathVariable("num2") String num2) throws Exception{
        if(NumberService.isNumeric(num1) || NumberService.isNumeric(num2)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }
        return  math.potencia(Double.parseDouble(num1), Double.parseDouble(num2));
    }

    @RequestMapping("media/{num1}/{num2}")
    public Double media(@PathVariable("num1") String num1, @PathVariable("num2") String num2) throws Exception{
        if(NumberService.isNumeric(num1) || NumberService.isNumeric(num2)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }
        return math.media(Double.parseDouble(num1), Double.parseDouble(num2));
    }

    @RequestMapping("raiz/{num1}")
    public Double raiz(@PathVariable("num1") String num1) throws Exception{
        if(NumberService.isNumeric(num1)) {
            throw new UnsupportedMathOperationException("Please enter a numeric value");
        }

        if(NumberService.numericDouble(num1) < 0) {
            throw new UnsupportedMathOperationException("Negative numbers doesn't had a root");
        }
        return math.raiz(Double.parseDouble(num1));
    }


}
