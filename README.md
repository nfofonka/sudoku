
# Sudoku em Java

Jogo de Sudoku para o terminal, feito em Java puro durante o bootcamp da [DIO (Digital Innovation One)](https://www.dio.me/). O objetivo foi praticar **orientação a objetos**, **Streams** e **validação de entrada do usuário**.

## Funcionalidades

O jogo funciona por um menu no terminal:

| Opção | O que faz |
|---|---|
| 1 - Iniciar novo jogo | Monta o tabuleiro 9x9 a partir das posições passadas como argumento |
| 2 - Colocar um número | Insere um valor (1 a 9) em uma coluna e linha |
| 3 - Remover um número | Apaga um valor inserido pelo jogador |
| 4 - Visualizar jogo | Mostra o tabuleiro formatado no terminal |
| 5 - Verificar status | Mostra se o jogo está não iniciado, incompleto ou completo, e se há erros |
| 6 - Limpar jogo | Apaga todas as jogadas, mantendo os números fixos |
| 7 - Finalizar jogo | Confere se o tabuleiro está completo e sem erros |
| 8 - Sair | Encerra o programa |

Regras de negócio implementadas:

- Números fixos (as dicas iniciais) **não podem ser alterados nem removidos**.
- O jogo só é dado como concluído quando **todas as casas estão preenchidas e corretas**.
- Entradas fora do intervalo permitido são recusadas até o jogador digitar um valor válido.

## Tecnologias e conceitos

- Java 17+ (usa `switch` com `->`, `var` e `String.formatted`)
- Orientação a objetos: encapsulamento nas classes `Space` e `Board`
- `enum` com rótulo para o status do jogo (`GameStatusEnum`)
- Streams (`flatMap`, `anyMatch`, `noneMatch`) para validar o tabuleiro
- Template de texto para desenhar o tabuleiro no terminal

## Estrutura do projeto

```
src/br/com/dio/
├── Main.java               # Menu e interação com o jogador
├── model/
│   ├── Board.java          # Tabuleiro: status, erros, inserir, remover, reiniciar
│   ├── Space.java          # Uma casa: valor atual, valor esperado e se é fixa
│   └── GameStatusEnum.java # NON_STARTED, INCOMPLETE, COMPLETE
└── util/
    └── BoardTemplate.java  # Desenho do tabuleiro 9x9
```

## Como executar

Pré-requisito: JDK 17 ou superior.

```bash
git clone https://github.com/nfofonka/sudoku.git
cd sudoku
javac -d out $(find src -name "*.java")
java -cp out br.com.dio.Main <81 argumentos>
```

Cada argumento descreve uma casa no formato `coluna,linha;valorEsperado,fixo`. Exemplo: `0,0;5,true` significa que a casa da coluna 0 e linha 0 tem o valor 5 e é uma dica fixa.

Exemplo completo de tabuleiro (copie e cole depois de `br.com.dio.Main`):

```
0,0;5,true 0,1;6,true 0,2;1,false 0,3;8,true 0,4;4,true 0,5;7,true 0,6;9,false 0,7;2,false 0,8;3,false 1,0;3,true 1,1;7,false 1,2;9,true 1,3;5,false 1,4;2,false 1,5;1,false 1,6;6,true 1,7;8,false 1,8;4,false 2,0;4,false 2,1;2,false 2,2;8,true 2,3;9,false 2,4;6,false 2,5;3,false 2,6;1,false 2,7;7,false 2,8;5,false 3,0;6,false 3,1;1,true 3,2;3,false 3,3;7,false 3,4;8,true 3,5;9,false 3,6;5,false 3,7;4,true 3,8;2,false 4,0;7,true 4,1;9,true 4,2;4,false 4,3;6,true 4,4;5,false 4,5;2,true 4,6;3,false 4,7;1,true 4,8;8,true 5,0;8,false 5,1;5,true 5,2;2,false 5,3;1,false 5,4;3,true 5,5;4,false 5,6;7,false 5,7;9,true 5,8;6,false 6,0;9,false 6,1;3,false 6,2;5,false 6,3;4,false 6,4;7,false 6,5;8,false 6,6;2,true 6,7;6,false 6,8;1,false 7,0;1,false 7,1;4,false 7,2;6,true 7,3;2,false 7,4;9,false 7,5;5,false 7,6;8,true 7,7;3,false 7,8;7,true 8,0;2,false 8,1;8,false 8,2;7,false 8,3;3,true 8,4;1,true 8,5;6,true 8,6;4,false 8,7;5,true 8,8;9,true
```

Na IntelliJ: vá em **Run > Edit Configurations** e cole os argumentos em **Program arguments**.

## Próximas melhorias

- Gerar tabuleiros automaticamente, sem precisar passar argumentos
- Validar as regras do Sudoku (linha, coluna e bloco 3x3) em vez de comparar com a resposta
- Criar testes unitários com JUnit
- Interface gráfica com Java Swing

## Autor

Nicolas Fofonka dos Santos, estudante de Análise e Desenvolvimento de Sistemas na ULBRA
[LinkedIn](https://www.linkedin.com/in/nfofonka) | [GitHub](https://github.com/nfofonka)
