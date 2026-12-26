<div align="center">

# Estudos de Lógica de Programação em Java ☕

Repositório pessoal com os exercícios da minha revisão de lógica de programação em Java, feitos no IntelliJ IDEA sem uso de soluções prontas.

<br />

<img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
<img src="https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellij-idea&logoColor=white" alt="IntelliJ IDEA" />
<img src="https://img.shields.io/badge/Exercícios_Concluídos-24-2ea44f?style=for-the-badge" alt="24 exercícios concluídos" />

</div>

---

## 📌 Sobre o repositório

A proposta aqui é direta: revisar um fundamento por vez, resolver problemas em ordem crescente de dificuldade e manter tudo organizado para consultar depois e acompanhar o progresso.

Cada módulo tem pelo menos três exercícios em níveis crescentes (fácil, médio e difícil), identificados direto no nome da classe (`Ex01Facil...`, `Ex02Medio...`, `Ex03Dificil...`). Nos módulos mais pesados (Funções e Algoritmos), incluí rodadas extras para fixar melhor os padrões.

Todos os programas rodam no terminal: leem as entradas com `Scanner`, processam a lógica e imprimem o resultado na tela.

---

## 📂 Estrutura do projeto

```text
estudos/
└── src/
    ├── modulo01_variaveis/
    ├── modulo02_condicionais/
    ├── modulo03_lacos/
    ├── modulo04_funcoes/
    ├── modulo05_arrays_listas/
    └── modulo06_algoritmos/
```

Cada pasta dentro de `src/` representa um pacote Java. Pastas e arquivos locais do IntelliJ IDEA (`out/`, `.idea/`, `*.iml`) ficam de fora pelo `.gitignore`.

---

## 📚 Módulos e exercícios

### Módulo 01: Variáveis e operações básicas (Concluído)

Entrada e saída de dados, tipos primitivos, operadores aritméticos, divisão inteira, resto e formatação de saída.

| Exercício | O que faz |
| :--- | :--- |
| `Ex01FacilCompra` | Lê o nome de um produto, o preço unitário e a quantidade, e mostra o valor total da compra. |
| `Ex02MedioConsumo` | Recebe distância percorrida, combustível gasto e preço do litro. Calcula o consumo médio em km/L e o custo da viagem. |
| `Ex03DificilCedulas` | Recebe um valor inteiro em reais e calcula quantas cédulas de 100, 50, 20, 10, 5 e 2 e moedas de 1 são necessárias usando `/` e `%`. |

### Módulo 02: Condicionais (Concluído)

Prática com `if`, `else if`, `else`, `switch`, operadores lógicos (`&&`, `||`) e decisões aninhadas.

| Exercício | O que faz |
| :--- | :--- |
| `Ex01FacilAprovacao` | Calcula a média de duas notas e, junto com a frequência, define se o aluno está aprovado (média >= 7 e frequência >= 75%), em recuperação (média entre 5 e 7, com frequência >= 75%) ou reprovado. |
| `Ex02MedioFrete` | Calcula o frete a partir do valor da compra e do código da região (1 a 5). Compras a partir de R$ 200 têm frete grátis; abaixo disso, cada região tem um valor fixo de R$ 15 a R$ 35, recusando códigos inválidos. |
| `Ex03DificilTriangulo` | Recebe três lados, verifica se formam um triângulo válido (lados positivos e cada lado menor que a soma dos outros dois) e classifica em equilátero, isósceles ou escaleno. |

### Módulo 03: Laços de repetição (Concluído)

Uso de `for`, `while` e `do-while`, além de contadores, acumuladores e valor sentinela.

| Exercício | O que faz |
| :--- | :--- |
| `Ex01FacilSomaPares` | Recebe um número positivo e percorre de 1 até ele, somando e contando os números pares. |
| `Ex02MedioMediaSentinela` | Lê notas até o usuário digitar `-1`, descartando valores fora de 0 a 10. No final exibe a quantidade de notas válidas, a média e a maior nota. |
| `Ex03DificilMenuCaixa` | Simula um caixa eletrônico com saldo inicial de R$ 500,00 em um menu `do-while` (consultar saldo, depositar, sacar e sair), barrando valores inválidos e saques acima do saldo e exibindo o resumo final das operações. |

### Módulo 04: Funções (Concluído, 2 rodadas)

Separação da lógica em métodos estáticos (`public static`) com parâmetros, retornos limpos, retorno antecipado e funções chamando outras funções.

| Exercício | O que faz |
| :--- | :--- |
| `Ex01FacilTemperatura` | Converte temperaturas entre Celsius e Fahrenheit usando os métodos `celsiusParaFahrenheit` e `fahrenheitParaCelsius`. |
| `Ex02MedioEhPrimo` | Implementa `ehPrimo(int numero)` e lista todos os números primos dentro de um intervalo informado pelo usuário, junto com o total encontrado. |
| `Ex03DificilValidarSenha` | Valida uma senha separando cada regra em um método booleano (`temTamanhoMinimo`, `temMaiuscula`, `temNumero`, `naoTemEspaco`) combinados em `senhaValida`. |
| `Ex04FacilDesconto` | Calcula o preço com desconto em um método puro (`calcularPrecoFinal`), validando preço positivo e percentual entre 0 e 100 e exibindo o valor economizado. |
| `Ex05MedioContarVogais` | Combina `ehVogal(char letra)` e `contarVogais(String texto)` para contar quantas vogais existem em uma frase digitada no terminal. |
| `Ex06DificilNumeroPerfeito` | Usa `somarDivisoresProprios` e `ehPerfeito` para listar todos os números perfeitos de 1 até um limite `N`. |

### Módulo 05: Arrays e listas (Concluído)

Manipulação de arrays fixos (`double[]`) e listas dinâmicas (`ArrayList`), filtragem e atualização de elementos sem estourar índices.

| Exercício | O que faz |
| :--- | :--- |
| `Ex01FacilTemperaturasArray` | Lê 7 temperaturas em um array `double[]`, calcula a média semanal e mostra a média, a maior, a menor e quantos dias ficaram acima da média. |
| `Ex02MedioListaCompras` | Gerencia uma lista de compras com `ArrayList<String>` em um menu `do-while` (adicionar barrando duplicados sem diferenciar maiúsculas de minúsculas, remover pelo nome, listar numerado e sair). |
| `Ex03DificilFiltroNotas` | Lê `N` notas em um `ArrayList<Double>` e usa métodos estáticos para separar em listas de aprovados (>= 7,0) e reprovados (< 7,0), exibindo as duas listas e o percentual de aprovação. |

### Módulo 06: Algoritmos básicos (Rodadas 1 e 2 concluídas, Rodada 3 em andamento)

Implementação na mão de busca, ordenação, inversão e contagem sem depender de métodos prontos da biblioteca padrão (`Arrays.sort`, `Arrays.binarySearch`, `HashMap` ou `HashSet`).

| Exercício | Status | O que faz |
| :--- | :--- | :--- |
| `Ex01FacilBuscaLinear` | Concluído | Percorre o array manualmente procurando um valor alvo e retorna o índice encontrado ou `-1`. |
| `Ex02MedioPalindromo` | Concluído | Verifica se uma palavra ou frase é palíndromo com dois ponteiros (`ehPalindromo`), ignorando espaços e letras maiúsculas. |
| `Ex03DificilOrdenacao` | Concluído | Ordena um array de inteiros em ordem crescente com **Bubble Sort** na mão (`ordenarCrescente`) e retorna a quantidade de trocas realizadas. |
| `Ex04FacilInverterArray` | Concluído | Inverte o array no próprio lugar (*in-place*) com `inverterArray`, trocando posições opostas até a metade sem criar um segundo array. |
| `Ex05MedioFrequencia` | Concluído | Encontra o número que mais se repete em um array com laços aninhados (`elementoMaisFrequente`), sem usar `HashMap`. |
| `Ex06DificilBuscaBinaria` | Concluído | Implementa busca binária iterativa (`buscaBinaria`), dividindo o intervalo ao meio (`inicio`, `meio`, `fim`) até encontrar o alvo ou retornar `-1`. |
| `Ex07FacilSegundoMaior` | Em andamento | Percorre o array na mão, sem ordenar, para encontrar o segundo maior valor distinto. |
| `Ex08MedioRemoverDuplicatas` | Pendente | Remove números repetidos manualmente (sem `HashSet` e sem `.contains()`), mantendo a ordem original em uma `ArrayList<Integer>`. |
| `Ex09DificilSelectionSort` | Pendente | Ordena um array em ordem crescente implementando **Selection Sort** na mão. |

---

## ▶️ Como executar

Você só precisa de um JDK instalado. Os comandos abaixo devem ser rodados a partir da pasta raiz do projeto.

Para compilar um módulo específico:

```bash
javac -d out src/modulo01_variaveis/*.java
```

Para executar uma classe:

```bash
java -cp out modulo01_variaveis.Ex01FacilCompra
```

Para rodar os outros exercícios, basta trocar o nome do pacote e da classe. Se preferir, também dá para abrir a pasta no **IntelliJ IDEA** e executar cada classe pelo botão de play ao lado do `main`.

> **Observação sobre números decimais:** o `Scanner` segue o idioma do sistema operacional. Em máquinas configuradas em português do Brasil, números quebrados precisam ser digitados com vírgula (`7,5`). Se aparecer `InputMismatchException`, quase sempre é isso.

---

## 🧠 Conceitos praticados

- Leitura de dados com `Scanner` e formatação com `printf`
- Tipos primitivos, conversões, divisão inteira e resto (`/` e `%`)
- Estruturas condicionais (`if/else`, `switch`), operadores lógicos e validação de entradas
- Laços `for`, `while` e `do-while`, contadores, acumuladores e valor sentinela
- Métodos estáticos puros, retorno antecipado e composição de funções
- Arrays fixos (`[]`) e listas dinâmicas (`ArrayList`)
- Algoritmos clássicos na mão: busca linear, dois ponteiros, Bubble Sort, inversão *in-place*, contagem de frequência e busca binária

---

## 🗺️ Próximos passos

- Concluir a Rodada 3 do Módulo 06 (`Ex07`, `Ex08` e `Ex09`)
- Iniciar uma nova trilha focada em Programação Orientada a Objetos (POO) ou Collections (`Map`, `Set`, `Queue`) em Java
- Construir um mini-projeto de console juntando os fundamentos revisados

---

## 📝 Nota

Este é um repositório de estudo pessoal, então o código reflete o momento em que cada exercício foi resolvido. Sugestões e dicas são sempre bem-vindas.
