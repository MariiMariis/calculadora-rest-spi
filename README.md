# Calculadora REST API
Servico web REST sem estado para operações matemáticas básicas, desenvolvido com **Spring Boot 3.4.5** e **Java 21**.
## Tecnologias
- Java 21
- Spring Boot 3.4.5
- Maven
- Apache Tomcat (embarcado)
## Endpoints
Todos os endpoints aceitam **GET** (query parameters) e **POST** (JSON body) com o mesmo comportamento.
|
 Operação 
|
 Endpoint 
|
 Exemplo GET 
|
|
:---
|
:---
|
:---
|
|
 Adição 
|
`/api/calculadora/adicao`
|
`?a=10&b=5`
|
|
 Subtração 
|
`/api/calculadora/subtracao`
|
`?a=20&b=7`
|
|
 Multiplicação 
|
`/api/calculadora/multiplicacao`
|
`?a=6&b=8`
|
|
 Divisão 
|
`/api/calculadora/divisao`
|
`?a=100&b=4`
|
|
 Exponenciação
|
`/api/calculadora/exponenciacao`
|
`?a=2&b=10`
|
### Exemplo de resposta
```json
{
  "operacao": "adicao",
  "operandoA": 10.0,
  "operandoB": 5.0,
  "resultado": 15.0
}
```
### Exemplo POST
```bash
curl -X POST http://localhost:8080/api/calculadora/adicao \
  -H "Content-Type: application/json" \
  -d '{"a": 10, "b": 5}'
```
## Como executar
```bash
# Clonar o repositorio
git clone https://github.com/seu-usuario/calculadora-rest-api.git
cd calculadora-rest-api
# Executar
./mvnw spring-boot:run
```
A aplicacao estara disponivel em `http://localhost:8080`.
## Estrutura do projeto
```
src/main/java/com/infnet/calculadora/
|-- CalculadoraRestApiApplication.java   # Classe principal
|-- controller/
|   +-- CalculadoraController.java       # 5 endpoints (GET + POST)
+-- model/
    |-- OperacaoRequest.java             # Request body (POST)
    +-- ResultadoOperacao.java           # Response body
```
