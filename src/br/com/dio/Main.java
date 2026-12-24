package br.com.dio;

import br.com.dio.model.Board;
import br.com.dio.model.Space;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static br.com.dio.util.BoardTemplate.BOARD_TEMPLATE;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;
import static java.util.stream.Collectors.toMap;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    private static Board board;

    private final static int BOARD_LIMIT = 9;

    public static void main(String[] args) {
        final var positions = Stream.of(args)
                .collect(toMap(
                        k -> k.split(";")[0],
                        v -> v.split(";")[1]

                ));
        var option = -1;
        while (true){
            System.out.println("escolha uma das opções abaixo:");
            System.out.println("1 - iniciar novo jogo");
            System.out.println("2 - colocar um novo número ");
            System.out.println("3 - remover um número");
            System.out.println("4 - visualizar jogo atual");
            System.out.println("5 - verificar status do jogo");
            System.out.println("6 - limpar jogo");
            System.out.println("7 - finalizar jogo");
            System.out.println("8 - sair");

            option = scanner.nextInt();

            switch (option){
                case 1 -> startGame(positions);
                case 2 -> inputNumber();
                case 3 -> removeNumber();
                case 4 -> showCurrentGame();
                case 5 -> showGameStatus();
                case 6 -> clearGame();
                case 7 -> finishGame();
                case 8 -> System.exit(0);
                    default -> System.out.println("opção invalida");
            }




        }

    }


    private static void startGame(Map<String, String> positions) {
    if (nonNull(board)){
        System.out.println("o jogo ja foi iniciado");
        return;
    }
    List<List<Space>> spaces = new ArrayList<>();
    for (int i = 0; i < BOARD_LIMIT; i++){
        spaces.add(new ArrayList<>());
        for (int j = 0; j < BOARD_LIMIT; j++){
            var positionConfig = positions.get("%s,%s".formatted(i,j));
            var expected = Integer.parseInt(positionConfig.split(",")[0]);
            var fixed = Boolean.parseBoolean(positionConfig.split(",")[1]);
            var currentSpace = new Space(expected, fixed);
            spaces.get(i).add(currentSpace);
        }
    }
    board = new Board(spaces);
        System.out.println("o jogo esta pronto para começar");
    }

    private static void inputNumber() {
        if (isNull(board)){
            System.out.println("o jogo não foi iniciado");
            return;
        }
        System.out.println("informe a coluna que o número será inserido");
        var col = runUntilGetValidNumber(0,8);
        System.out.println("informe a linha que o número será inserido");
        var row = runUntilGetValidNumber(0,8);
        System.out.printf("informe o número que irá entrar na posição [%s,%s]\n",col,row);
        var value = runUntilGetValidNumber(1,9);
        if (!board.changeValue(col,row,value)){
            System.out.printf("a posição [%s,%s] tem um valor fixo\n",col,row);
        }


    }

    private static void removeNumber() {
        if (isNull(board)){
            System.out.println("o jogo não foi iniciado");
            return;
        }
        System.out.println("informe a coluna que o número será removido");
        var col = runUntilGetValidNumber(0,8);
        System.out.println("informe a linha que o número será removido");
        var row = runUntilGetValidNumber(0,8);
        if (!board.clearValue(col,row)){
            System.out.printf("a posição [%s,%s] tem um valor fixo\n",col,row);
        }
    }


    private static void showCurrentGame() {
        if (isNull(board)){
            System.out.println("o jogo não foi iniciado");
            return;
        }

        var args = new Object[81];
        var argPos = 0;
        for(int i = 0; i < BOARD_LIMIT; i++){
            for (var col: board.getSpaces()){
                args[argPos ++] = " " + ((isNull(col.get(i).getActual())) ? " " : col.get(i).getActual());
            }

        }
        System.out.println("seu jogo se encontra da seguinte forma");
        System.out.printf((BOARD_TEMPLATE) + "\n", args);
    }

    private static void showGameStatus() {
        if (isNull(board)){
            System.out.println("o jogo não foi iniciado");
            return;
        }
        System.out.printf("o jogo atualmente se encontra no seguinte status: %s \n", board.getStatus().getLabel());
        if (board.hasErrors()){
            System.out.println("o jogo contem erros");
        }else{
            System.out.println("o jogo não contem erros");
        }
    }

    private static void clearGame() {
        if (isNull(board)){
            System.out.println("o jogo não foi iniciado");
            return;
        }
        System.out.println("tem certeza que quer fazer isso?");
        var confirm = scanner.next();
        while (!confirm.equalsIgnoreCase("sim") && !confirm.equalsIgnoreCase("não")){
            System.out.println("digite sim ou não");
            confirm = scanner.next();
            if (confirm.equalsIgnoreCase("sim")){
                board.reset();
            }
        }
    }

    private static void finishGame() {
        if (isNull(board)){
            System.out.println("o jogo não foi iniciado");
            return;
        }
        if (board.gameIsFinished()){
            System.out.println("parabéns você concluiu o jogo");
            showCurrentGame();
            board = null;
        }else if (board.hasErrors()){
            System.out.println("seu jogo contém erros");
        }else{
            System.out.println("você ainda não terminou o jogo");
        }

    }



private static int runUntilGetValidNumber(final int min, final int max){
        var current = scanner.nextInt();
        while (current < min ||current > max){
            System.out.printf("informe um valor entre %s e %s\n", min, max);
            current = scanner.nextInt();
        }
        return current;
}

}
