# Estudos de Lógica de Programação
 
Este repositório reúne os exercícios que venho resolvendo para praticar lógica de programação em Java. A ideia é simples: estudar um assunto por vez, resolver alguns problemas sobre ele e guardar tudo organizado para poder consultar depois e acompanhar a minha evolução.
 
Cada módulo trata de um tema e tem três exercícios, em ordem crescente de dificuldade (fácil, médio e difícil). O nome do arquivo já indica isso: `Ex01Facil...`, `Ex02Medio...`, `Ex03Dificil...`.
 
Todos os programas rodam no terminal. Eles pedem os dados com `Scanner`, fazem o processamento e mostram o resultado na tela.
 
## Estrutura do projeto
 
```
estudos/
└── src/
    ├── modulo01_variaveis/
    ├── modulo02_condicionais/
    ├── modulo03_lacos/
    └── modulo04_funcoes/
```
 
Cada pasta dentro de `src` é um pacote Java. O projeto foi criado no IntelliJ IDEA, e as pastas geradas por ele (como `out/` e `.idea/`) ficam fora do repositório por causa do `.gitignore`.
 
## O que tem em cada módulo
 
### Módulo 01: Variáveis e operações básicas
 
Aqui o foco é entrada e saída de dados, tipos primitivos, operadores aritméticos e formatação da saída.
 
| Exercício | O que faz |
|---|---|
| `Ex01FacilCompra` | Lê o nome de um produto, o preço unitário e a quantidade, e mostra o valor total da compra. |
| `Ex02MedioConsumo` | Recebe a distância percorrida, o combustível gasto e o preço do litro. Calcula o consumo médio em km/L e o custo da viagem. |
| `Ex03DificilCedulas` | Recebe um valor inteiro em reais e descobre quantas cédulas de 100, 50, 20, 10, 5 e 2 e quantas moedas de 1 são necessárias, usando divisão e resto (`/` e `%`). |
 
### Módulo 02: Condicionais
 
Neste módulo pratiquei `if`, `else if`, `else`, `switch`, operadores lógicos (`&&`) e decisões aninhadas.
 
| Exercício | O que faz |
|---|---|
| `Ex01FacilAprovacao` | Calcula a média de duas notas e, junto com a frequência, diz se o aluno está aprovado (média ≥ 7 e frequência ≥ 75%), em recuperação (média entre 5 e 7, com frequência ≥ 75%) ou reprovado. |
| `Ex02MedioFrete` | Calcula o frete a partir do valor da compra e do código da região (1 a 5). Compras de R$ 200 ou mais têm frete grátis. Abaixo disso, cada região tem um valor fixo, de R$ 15 a R$ 35. Códigos fora desse intervalo são recusados. |
| `Ex03DificilTriangulo` | Recebe três lados, confere se eles formam um triângulo válido (lados positivos e cada lado menor que a soma dos outros dois) e classifica como equilátero, isósceles ou escaleno. |
 
### Módulo 03: Laços de repetição
 
Aqui entram `for`, `while` e `do-while`, além de contadores, acumuladores e valor sentinela.
 
| Exercício | O que faz |
|---|---|
| `Ex01FacilSomaPares` | Recebe um número positivo e percorre de 1 até ele, somando e contando os números pares. |
| `Ex02MedioMediaSentinela` | Lê notas até o usuário digitar `-1`. Notas fora do intervalo de 0 a 10 são descartadas. No final mostra quantas notas foram válidas, a média e a maior nota. |
| `Ex03DificilMenuCaixa` | Simula um caixa eletrônico com saldo inicial de R$ 500,00. O menu (consultar saldo, depositar, sacar e sair) se repete até a opção 4. Valores inválidos e saques acima do saldo são recusados, e no fim o programa mostra o resumo das operações válidas e o saldo atualizado. |
 
### Módulo 04: Funções (em andamento)
 
Este é o módulo que estou estudando agora. A proposta é separar o código em métodos reutilizáveis em vez de deixar tudo dentro do `main`.
 
| Exercício | Situação |
|---|---|
| `Ex01FacilTemperatura` | Conversor de temperatura entre Celsius e Fahrenheit. O método `celsiusParaFahrenheit` já está pronto. Falta terminar `fahrenheitParaCelsius` e ligar as duas conversões ao menu no `main`. |
 
Por enquanto esse arquivo ainda não compila, porque o método de Fahrenheit para Celsius está incompleto. Vou atualizar o repositório quando terminar.
 
## Como executar
 
Você precisa ter um JDK instalado (qualquer versão recente serve). Os comandos abaixo partem da pasta raiz do projeto.
 
Para compilar os exercícios de um módulo:
 
```bash
javac -d out src/modulo01_variaveis/*.java
```
 
Para rodar um exercício específico:
 
```bash
java -cp out modulo01_variaveis.Ex01FacilCompra
```
 
É só trocar o módulo e o nome da classe para executar os outros. Como o módulo 04 ainda está incompleto, compile os módulos separadamente, como no exemplo acima.
 
Se preferir, também dá para abrir a pasta no IntelliJ IDEA e rodar cada classe pelo botão de execução ao lado do método `main`.
 
**Uma observação sobre números decimais:** o `Scanner` usa a configuração de idioma do sistema. Em computadores configurados em português do Brasil, os decimais precisam ser digitados com vírgula (`7,5`). Se aparecer um erro de `InputMismatchException`, geralmente é isso.
 
## O que estou praticando
 
- Leitura de dados com `Scanner` e formatação de saída com `printf`
- Tipos primitivos, conversões e operadores aritméticos
- Divisão inteira e resto da divisão
- Estruturas condicionais, inclusive aninhadas, e `switch`
- Operadores lógicos e validação de entradas
- Laços `for`, `while` e `do-while`
- Contadores, acumuladores e valor sentinela
- Criação de métodos com parâmetros e retorno
 
## Próximos passos
 
- Terminar o exercício de temperatura e fazer os outros dois do módulo 04
- Estudar vetores (arrays)
- Voltar nos exercícios antigos para melhorar a organização do código, por exemplo separando partes repetidas em métodos
 
## Sobre
 
Repositório de estudo pessoal, então o código reflete o ponto em que estou em cada momento. Sugestões e dicas são bem-vindas.
 
