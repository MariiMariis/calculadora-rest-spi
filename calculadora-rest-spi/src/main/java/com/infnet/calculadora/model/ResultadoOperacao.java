package com.infnet.calculadora.model;

public record ResultadoOperacao (
        String operacao,
        double operandoA,
        double operandoB,
        double resultado
){ }
