package com.infnet.calculadora.controller;

import com.infnet.calculadora.model.OperacaoRequest;
import com.infnet.calculadora.model.ResultadoOperacao;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {
    // ADIÇÃO
    @RequestMapping(value = "/adicao", method = RequestMethod.GET)
    public ResponseEntity<ResultadoOperacao> adicaoGet(
            @RequestParam double a,
            @RequestParam double b) {
        return calcularAdicao(a, b);
    }

    @RequestMapping(value = "/adicao", method = RequestMethod.POST)
    public ResponseEntity<ResultadoOperacao> adicaoPost(
            @RequestBody OperacaoRequest request) {
        return calcularAdicao(request.a(), request.b());
    }
    private ResponseEntity<ResultadoOperacao> calcularAdicao(double a, double b) {
        ResultadoOperacao resultado = new ResultadoOperacao("adicao", a, b, a + b);
        return ResponseEntity.ok(resultado);
    }

    // SUBTRAÇÃO

    @RequestMapping(value = "/subtracao", method = RequestMethod.GET)
    public ResponseEntity<ResultadoOperacao> subtracaoGet(
            @RequestParam double a,
            @RequestParam double b) {
        return calcularSubtracao(a, b);
    }

    @RequestMapping(value = "/subtracao", method = RequestMethod.POST)
    public ResponseEntity<ResultadoOperacao> subtracaoPost(
            @RequestBody OperacaoRequest request) {
        return calcularSubtracao(request.a(), request.b());
    }
    private ResponseEntity<ResultadoOperacao> calcularSubtracao(double a, double b) {
        ResultadoOperacao resultado = new ResultadoOperacao("subtracao", a, b, a - b);
        return ResponseEntity.ok(resultado);
    }
    // MULTIPLICAÇÃO

    @RequestMapping(value = "/multiplicacao", method = RequestMethod.GET)
    public ResponseEntity<ResultadoOperacao> multiplicacaoGet(
            @RequestParam double a,
            @RequestParam double b) {
        return calcularMultiplicacao(a, b);
    }

    @RequestMapping(value = "/multiplicacao", method = RequestMethod.POST)
    public ResponseEntity<ResultadoOperacao> multiplicacaoPost(
            @RequestBody OperacaoRequest request) {
        return calcularMultiplicacao(request.a(), request.b());
    }
    private ResponseEntity<ResultadoOperacao> calcularMultiplicacao(double a, double b) {
        ResultadoOperacao resultado = new ResultadoOperacao("multiplicacao", a, b, a * b);
        return ResponseEntity.ok(resultado);
    }
    // DIVISÃO

    @RequestMapping(value = "/divisao", method = RequestMethod.GET)
    public ResponseEntity<?> divisaoGet(
            @RequestParam double a,
            @RequestParam double b) {
        return calcularDivisao(a, b);
    }

    @RequestMapping(value = "/divisao", method = RequestMethod.POST)
    public ResponseEntity<?> divisaoPost(
            @RequestBody OperacaoRequest request) {
        return calcularDivisao(request.a(), request.b());
    }
    private ResponseEntity<?> calcularDivisao(double a, double b) {
        if (b == 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "erro", "Divisao por zero nao e permitida",
                            "operandoA", a,
                            "operandoB", b
                    ));
        }
        ResultadoOperacao resultado = new ResultadoOperacao("divisao", a, b, a / b);
        return ResponseEntity.ok(resultado);
    }
    // EXPONENCIAÇÃO

    @RequestMapping(value = "/exponenciacao", method = RequestMethod.GET)
    public ResponseEntity<ResultadoOperacao> exponenciacaoGet(
            @RequestParam double a,
            @RequestParam double b) {
        return calcularExponenciacao(a, b);
    }

    @RequestMapping(value = "/exponenciacao", method = RequestMethod.POST)
    public ResponseEntity<ResultadoOperacao> exponenciacaoPost(
            @RequestBody OperacaoRequest request) {
        return calcularExponenciacao(request.a(), request.b());
    }
    private ResponseEntity<ResultadoOperacao> calcularExponenciacao(double a, double b) {
        ResultadoOperacao resultado = new ResultadoOperacao("exponenciacao", a, b, Math.pow(a, b));
        return ResponseEntity.ok(resultado);
    }
}
