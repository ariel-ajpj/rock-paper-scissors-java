import java.util.ArrayList;
import java.util.List;

static class Game {
    private Player winner;
    private List<Player> losers = new ArrayList<>();
    private boolean isTie = false;

    public void play(final Player playerOne, final Player playerTwo) {
        this.isTie = false;
        this.winner = null;
        this.losers = new ArrayList<>();
        if (playerOne.signal.isWinner(playerTwo.signal)) {
            this.winner = playerOne;
            this.losers.add(playerTwo);
        } else if (playerTwo.signal.isWinner(playerOne.signal)) {
            this.winner = playerTwo;
            this.losers.add(playerOne);
        } else {
            this.isTie = true;
        }
    }

    public void play(List<Player> players) {
        this.isTie = false;
        this.winner = null;
        this.losers = new ArrayList<>();

        Player possibleWinner = null;

        for (Player p1 : players) {
            int wins = 0;

            for (Player p2 : players) {
                if (p1 != p2 && p1.signal.isWinner(p2.signal)) {
                    wins++;
                }
            }

            // Must beat ALL others (except himself)
            if (wins == players.size() - 1) {
                possibleWinner = p1;
                break;
            }
        }

        if (possibleWinner == null) {
            isTie = true;
            return;
        }

        this.winner = possibleWinner;

        // everyone except winner is a loser
        for (Player p : players) {
            if (p != winner) {
                losers.add(p);
            }
        }
    }

    public void printWinner() {
        System.out.println("-------------");
        if (winner == null && !isTie) {
            System.out.println("Start a game using play method before printing the winner");
            return;
        }
        if (isTie) {
            System.out.println("It is a tie!");
            return;
        }
        System.out.println("The winner of the game is " + winner.name() + "!");
        System.out.println("Winner played move: " + winner.signal() + "!");
        System.out.println("Losers played moves: " + losers + "!");
    }
}

record Player(String name, Signal signal) {
}

abstract static class Signal {
    abstract String name();
    abstract List<Class<? extends Signal>> winsAgainst();

    boolean isWinner(Signal other) {
        return winsAgainst().contains(other.getClass());
    }

    @Override
    public String toString() {
        return name();
    }
}

public static class Paper extends Signal {
    String name() {
        return "PAPER";
    }

    List<Class<? extends Signal>> winsAgainst() {
        return List.of(Rock.class);
    }
}

public static class Rock extends Signal {
    String name() {
        return "ROCK";
    }

    List<Class<? extends Signal>> winsAgainst() {
        return List.of(Scissors.class);
    }
}

public static class Scissors extends Signal {
    String name() {
        return "SCISSORS";
    }

    List<Class<? extends Signal>> winsAgainst() {
        return List.of(Paper.class);
    }
}

public static class Bomb extends Signal {
    String name() {
        return "BOMB";
    }

    List<Class<? extends Signal>> winsAgainst() {
        return List.of(Rock.class, Paper.class, Scissors.class, Bomb.class);
    }
}

void main() {
    Player playerOne = new Player("Player One", new Paper());
    Player playerTwo = new Player("Player Two", new Rock());
    Game game = new Game();
    game.play(playerOne, playerTwo);
    game.printWinner();

    playerOne = new Player("Player One", new Paper());
    playerTwo = new Player("Player Two", new Scissors());
    game = new Game();
    game.play(playerOne, playerTwo);
    game.printWinner();

    playerOne = new Player("Player One", new Scissors());
    playerTwo = new Player("Player Two", new Rock());
    game = new Game();
    game.play(playerOne, playerTwo);
    game.printWinner();

    playerOne = new Player("Player One", new Rock());
    playerTwo = new Player("Player Two", new Rock());
    game = new Game();
    game.play(playerOne, playerTwo);
    game.printWinner();

    playerOne = new Player("Player One", new Bomb());
    playerTwo = new Player("Player Two", new Rock());
    game = new Game();
    game.play(playerOne, playerTwo);
    game.printWinner();

    Player player1 = new Player("Player 1", new Bomb());
    Player player2 = new Player("Player 2", new Rock());
    Player player3 = new Player("Player 3", new Scissors());
    Player player4 = new Player("Player 4", new Paper());
    Player player5 = new Player("Player 5", new Rock());
    Player player6 = new Player("Player 6", new Rock());
    game = new Game();
    game.play(List.of(player1, player2, player3, player4, player5, player6));
    game.printWinner();

    player1 = new Player("Player 1", new Rock());
    player2 = new Player("Player 2", new Paper());
    player3 = new Player("Player 3", new Rock());
    player4 = new Player("Player 4", new Rock());
    game = new Game();
    game.play(List.of(player1, player2, player3, player4));
    game.printWinner();

    game = new Game();
    game.printWinner();
}
