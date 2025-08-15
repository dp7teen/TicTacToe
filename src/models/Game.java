package models;

import exceptions.InvalidMoveException;
import exceptions.InvalidPlayerCountException;
import exceptions.InvalidPlayerSymbolException;
import factory.WinningStrategyFactory;
import registries.WinningStrategiesRegistry;
import strategies.winningStrategies.ColWinningStrategy;
import strategies.winningStrategies.DiagonalWinningStrategy;
import strategies.winningStrategies.RowWinningStrategy;
import strategies.winningStrategies.WinningStrategy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Game {
    private Board board;
    private List<Player> players;
    private int nextPlayer;
    private List<Move> moves;
    private GameState  gameState;
    private Player winner;
    private List<Rules> rules;
    private WinningStrategiesRegistry  registry;

    public static GameBuilder getBuilder() {
        return new GameBuilder();
    }

    public void showBoard() {
        board.displayBoard();
    }

    public void makeMove() throws InvalidMoveException {
        Player currentPlayer = players.get(nextPlayer);

        System.out.println("It is " + currentPlayer.getName() + "'s Move!");

        Move dummyMove = currentPlayer.makeMove(board);

        if (!validateMove(dummyMove)) {
            throw new InvalidMoveException("Please choose a valid move!");
        }

        Cell cell = board.getBoard().get(dummyMove.getCell().getRow())
                .get(dummyMove.getCell().getCol());
        cell.setPlayer(currentPlayer);
        cell.setState(CellState.FILLED);

        nextPlayer = (nextPlayer + 1) % players.size();

        Move finalMove = new Move(currentPlayer, cell);
        moves.add(finalMove);

        if (checkWinner(finalMove)) {
            gameState = GameState.ENDED;
            winner = currentPlayer;
        }
        else if (moves.size() == board.getDimension() * board.getDimension()){
            gameState = GameState.DRAW;
        }
    }

    private boolean checkWinner(Move move) {
        for (Rules rule : rules) {
            WinningStrategy strategy = WinningStrategyFactory.getWinningStrategy(rule, registry);
            if (strategy.checkWinner(move, board)) {
                return true;
            }
        }
        return false;
    }

    private boolean validateMove(Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        if (
                row < 0 || row >= board.getDimension() ||
                        col < 0 || col >= board.getDimension()
        ){
            return false;
        }

        if (
                board.getBoard().get(move.getCell().getRow())
                        .get(move.getCell().getCol()).getState()
                        .equals(CellState.FILLED)
        ) {
            return false;
        }
        return true;
    }

    private Game(GameBuilder gameBuilder) {
        this.board = new Board(gameBuilder.getDimension());
        this.players = gameBuilder.getPlayers();
        this.rules = gameBuilder.getRules();
        this.gameState = GameState.IN_PROGRESS;
        this.moves = new ArrayList<>();
        this.registry = new WinningStrategiesRegistry();
        buildWinningStrategiesFactories(registry);
    }

    private void buildWinningStrategiesFactories(WinningStrategiesRegistry registry) {
        registry.add(Rules.ROWS, new RowWinningStrategy());
        registry.add(Rules.COLUMNS, new ColWinningStrategy());
        registry.add(Rules.DIAGONALS, new DiagonalWinningStrategy());
    }

    public static class GameBuilder {
        private int dimension;
        private List<Player> players;
        private List<Rules> rules;

        public int getDimension() {
            return dimension;
        }

        public GameBuilder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public List<Player> getPlayers() {
            return players;
        }

        public GameBuilder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public List<Rules> getRules() {
            return rules;
        }

        public GameBuilder setRules(List<Rules> rules) {
            this.rules = rules;
            return this;
        }

        private void validatePlayersCount() throws InvalidPlayerCountException {
            if (players.size() != getDimension()-1) {
                throw new InvalidPlayerCountException("The player count" +
                        "must be board dimension - 1");
            }
        }

        private void validateSamePlayerSymbol() throws InvalidPlayerSymbolException {
            Set<Character> playerSymbols = new HashSet<>();
            for (Player player : players) {
                if (playerSymbols.contains(player.getSymbol().getSymbol())){
                    throw new InvalidPlayerSymbolException("Please choose another symbol," +
                            "as this symbol "+player.getSymbol().getSymbol()+" is already chosen.");
                }
                else{
                    playerSymbols.add(player.getSymbol().getSymbol());
                }
            }
        }

        public Game build() throws InvalidPlayerCountException, InvalidPlayerSymbolException {
            validatePlayersCount();
            validateSamePlayerSymbol();
            return new Game(this);
        }
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public int getNextPlayer() {
        return nextPlayer;
    }

    public void setNextPlayer(int nextPlayer) {
        this.nextPlayer = nextPlayer;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public List<Rules> getRules() {
        return rules;
    }

    public void setRules(List<Rules> rules) {
        this.rules = rules;
    }
}
