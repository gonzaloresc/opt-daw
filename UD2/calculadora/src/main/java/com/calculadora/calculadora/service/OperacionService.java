package com.calculadora.calculadora.service;

import com.calculadora.calculadora.exception.DivisionCeroException;
import com.calculadora.calculadora.exception.NumeroFueraRangoException;
import com.calculadora.calculadora.exception.NumeroNegativoException;
import com.calculadora.calculadora.exception.OperacionInvalidaException;
import org.springframework.stereotype.Service;

@Service
public class OperacionService {

    public Float calcular (String operacion, Float n1, Float n2){

        Float resultado = 0.f;

        if(operacion.equals("division") && n2 == 0)
            throw new DivisionCeroException("No se puede dividir entre cero");

        if(n1 < 0 || n2 < 0)
            throw new NumeroNegativoException("Los numeros no pueden ser negativos");

        if(n1 > 100 || n2 > 100)
            throw new NumeroFueraRangoException("Numeros fuera de rango");

        switch (operacion){
            case "suma":
                resultado = n1 + n2;
                break;
            case "resta":
                resultado = n1 - n2;
                break;
            case "multiplicacion":
                resultado = n1 * n2;
                break;
            case "division":
                resultado = n1 / n2;
                break;
            default:
                throw new OperacionInvalidaException("Operación invalida");

        }

        return resultado;
    }

}
