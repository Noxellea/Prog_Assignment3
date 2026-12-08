import java.util.Random;
import java.util.Scanner;

public class Mantis {
    public static void main(String[] args) {
        // printInstructions();
        // System.out.println(getFront("YRGD"));
        // System.out.println(getFront("ODJT"));
        // System.out.println(getBack("YRGD"));
        // System.out.println(getBack("ODJT"));
        // System.out.println(generateBack('V'));
        // System.out.println(generateBack('G'));

        // String[] deck = buildDeck();
        // shuffleDeck(deck);
        // String[] testDeck1 = { "VOPV", "POPR", "RRBV", "YGYB", "OYVO" };
        // String[] testDeck2 = { "0", "RGBR", "YBYG", "VOVY", "BYOB" };

        // for (int i = 0; i < 105; i++) {
        // System.out.println(deck[i]);
        // }

        // System.out.println(peekCard(testDeck2));
        // System.out.println(peekCard(testDeck1));
        // System.out.println(drawCard(testDeck2));
        // System.out.println(drawCard(testDeck1));

        // String[] tank = dealTank(testDeck2);
        // for (int i = 0; i < tank.length; i++) {
        // System.out.println(tank[i]);
        // }

        // printColour('V');
        // printColour('R');
        // printColour('B');
        // printColour('P');
        // printColour('Y');
        // printColour('G');
        // printColour('O');

        // printTank(testDeck1);
        // System.out.println("\n");
        // printTank(testDeck2);

        // sortTank(testDeck1);
        // sortTank(testDeck2);

        // for (int i = 0; i < testDeck1.length; i++) {
        // System.out.println(testDeck1[i]);
        // }

        // for (int i = 0; i < testDeck2.length; i++) {
        // System.out.println(testDeck2[i]);
        // }

        // System.out.println(countCards(testDeck1));
        // System.out.println(countCards(testDeck2));

        // System.out.println(countColours(testDeck1, 'P'));
        // System.out.println(countColours(testDeck2, 'B'));

        // addCard(testDeck1, "ABRF");
        // addCard(testDeck2, "ABRF");

        // moveColour(testDeck1, testDeck2, 'V');

        // for (int i = 0; i < testDeck2.length; i++) {
        // System.out.println(testDeck2[i]);
        // }

        // for (int i = 0; i < testDeck1.length; i++) {
        // System.out.println(testDeck1[i]);
        // }

        // String[] scorePile = { "PYVP", "0", "0", "0" };
        // String[] scorePile1 = { "0", "0", "0", "0" };

        // score(testDeck1, scorePile, "GYRG");
        // System.out.println(steal(scorePile, testDeck1, "PPOV"));
        // System.out.println(steal(scorePile, testDeck1, "BBOV"));

        // for (int i = 0; i < scorePile.length; i++) {
        // System.out.println(scorePile[i]);
        // }

        // printGame(testDeck1, testDeck2, scorePile, scorePile1);
        // System.out.println(playTurn(deck, testDeck1, testDeck1, scorePile));

        // announceWinner(scorePile, scorePile1);

        // runGame();
    }

    public static void printInstructions() {
        System.out.println("HOW TO PLAY\n" +
                "Each player starts with four cards in their Tank.\n" +
                "The first player to score at least 15 cards wins.\n" +
                "\n" +
                "ON YOUR TURN\n" +
                "You will see three colours on the back of the next card.\n" +
                "Its front colour is one of those three colours.\n" +
                "Choose Score or Steal before the front is revealed.\n" +
                "\n" +
                "SCORE\n" +
                "If the drawn colour matches cards in your Tank, move all\n" +
                "matching cards and the drawn card to your Score Pile.\n" +
                "Otherwise, add the drawn card to your Tank.\n" +
                "\n" +
                "STEAL\n" +
                "If the drawn colour matches cards in your opponent's Tank,\n" +
                "move all matching cards and the drawn card to your Tank.\n" +
                "You then get another turn.\n" +
                "Otherwise, add the drawn card to your opponent's Tank\n" +
                "\n" +
                "ENDING THE GAME\n" +
                "Your score is the number of cards in your Score Pile.\n" +
                "If the deck runs out, the player with the higher score wins.\n" +
                "If both scores are equal, the game ends in a tie.\n" +
                "\n" +
                "COLOUR CODES\n" +
                "R = Red, O = Orange, Y = Yellow, G = Green\n" +
                "B = Blue, V = Violet, P = Pink.");
    }

    public static char getFront(String card) {
        return card.charAt(0);
    }

    public static String getBack(String card) {
        return card.substring(1);
    }

    public static String generateBack(char front) {
        Random rand = new Random();

        final char[] COLOURS = { 'R', 'O', 'Y', 'G', 'B', 'V', 'P' };

        final int RANDOMINDEX = rand.nextInt(3);
        char colour1 = COLOURS[rand.nextInt(COLOURS.length)];
        char colour2 = COLOURS[rand.nextInt(COLOURS.length)];

        // prevents colour2 from being the same colour as the front
        while (colour2 == front) {
            colour2 = COLOURS[rand.nextInt(COLOURS.length)];
        }

        // prevents colour1 from being the same as any other previously picked colour
        while (colour1 == front || colour1 == colour2) {
            colour1 = COLOURS[rand.nextInt(COLOURS.length)];
        }

        // checks the index of front and places the other 2 colours in order
        if (RANDOMINDEX == 0) {
            return "" + front + colour1 + colour2;
        } else if (RANDOMINDEX == 1) {
            return "" + colour1 + front + colour2;
        } else {
            return "" + colour1 + colour2 + front;
        }
    }

    public static String[] buildDeck() {
        // details about the deck and cards
        final int FULLDECK = 105;
        final int CARDSPERCOLOUR = 15;

        final char[] COLOURS = { 'R', 'O', 'Y', 'G', 'B', 'V', 'P' };

        String[] deck = new String[FULLDECK];

        for (int i = 0; i < COLOURS.length; i++) { // 7 different colours
            for (int j = 0; j < CARDSPERCOLOUR; j++) { // 15 cards per colour
                String card = "" + COLOURS[i] + generateBack(COLOURS[i]);
                deck[i * CARDSPERCOLOUR + j] = card; // uses a base 15 system, once one colour is done, increases the
                                                     // value for first loop
            }
        }

        return deck;

    }

    public static void shuffleDeck(String[] deck) {

        Random rand = new Random();

        // shuffles by taking one index and a random index in the deck
        // and swapping places between them, itirates for every index
        for (int i = 0; i < deck.length; i++) {

            int randomIndex = rand.nextInt(deck.length);

            String temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }

    public static String peekCard(String[] deck) {

        // returns the three back colours of the card
        for (int i = 0; i < deck.length; i++) {
            if (getFront(deck[i]) != '0') { // skips the index if it is a 0
                return getBack(deck[i]);
            }
        }
        return "";

    }

    public static String drawCard(String[] deck) {

        // changes the array to remove card and replace it with "0"
        for (int i = 0; i < deck.length; i++) {
            if (getFront(deck[i]) != '0') { // skips the index if it is a 0
                String card = deck[i];
                deck[i] = "0";
                return card;
            }
        }
        return "0";
    }

    public static String[] dealTank(String[] deck) {
        String[] tank = new String[deck.length];

        // replaces every index in the array with a "0"
        for (int i = 0; i < tank.length; i++) {
            tank[i] = "0";
        }

        // replaces the first 4 array values with the first four available cards in deck
        for (int i = 0; i < 4; i++) {
            tank[i] = drawCard(deck);
        }

        return tank;
    }

    public static void printColour(char colour) {

        final String CSI = "\u001b["; // Control Sequence Introducer
        final String RESET = CSI + 0 + "m"; // end of control sequence

        // RGB values in order of the colours with the same indexes
        final char[] COLOURS = { 'R', 'O', 'Y', 'G', 'B', 'V', 'P' };
        final int[] COLOURSRED = { 255, 255, 255, 0, 0, 128, 255 };
        final int[] COLOURSGREEN = { 0, 165, 255, 255, 0, 0, 192 };
        final int[] COLOURSBLUE = { 0, 0, 0, 0, 255, 128, 203 };

        for (int i = 0; i < COLOURS.length; i++) {
            if (colour == COLOURS[i]) {

                String red = COLOURSRED[i] + ";";
                String green = COLOURSGREEN[i] + ";";
                String blue = COLOURSBLUE[i] + ""; // no semicolon needed on blue to separate colours

                String background = CSI + "48;2;" + red + green + blue + "m";
                System.out.print(background + "  " + colour + "  " + RESET);
            }
        }
    }

    public static void printTank(String[] tank) {
        boolean first = true;

        for (int i = 0; i < tank.length; i++) {
            if (getFront(tank[i]) != '0') { // skips index if its '0'
                if (!first) {
                    System.out.print(" "); // adds spaces between cards as long as its not the first one
                }

                printColour(getFront(tank[i]));
                first = false; // immediatly makes removes the possibility of the card being the first one
            }

        }
        System.out.println();

    }

    public static void sortTank(String[] tank) {

        // use of bubble sort to sort the tank in alphabetical order of colours
        for (int i = 0; i < tank.length - 1; i++) {
            for (int j = 0; j < tank.length - i - 1; j++) {

                char frontIndex = getFront(tank[j]);
                char secondIndex = getFront(tank[j + 1]);

                if ((frontIndex > secondIndex || frontIndex == '0') && secondIndex != '0') { // makes sure the 0s also
                                                                                             // go to the back
                    String temp = tank[j];
                    tank[j] = tank[j + 1];
                    tank[j + 1] = temp;
                }
            }
        }

    }

    public static int countCards(String[] cards) {

        int numCards = 0;

        for (int i = 0; i < cards.length; i++) {
            if (getFront(cards[i]) != '0') {
                numCards++;
            }
        }

        return numCards;

    }

    public static int countColour(String[] cards, char colour) {

        int numColour = 0;

        for (int i = 0; i < cards.length; i++) {
            if (getFront(cards[i]) == colour) {
                numColour++;
            }
        }

        return numColour;
    }

    public static void addCard(String[] cards, String card) {

        boolean added = false;

        for (int i = 0; i < cards.length; i++) {
            if (getFront(cards[i]) == '0' && !(added)) {
                cards[i] = card;
                added = true;
            }
        }

    }

    public static void moveColour(String[] source, String[] destination, char colour) {

        for (int i = 0; i < source.length; i++) {
            if (getFront(source[i]) == colour) {

                addCard(destination, source[i]);
                source[i] = "0";

            }
        }

    }

    public static void score(String[] tank, String[] scorePile, String card) {

        char colour = getFront(card);

        if (countColour(tank, colour) > 0) {
            addCard(scorePile, card);
            moveColour(tank, scorePile, colour);
        } else {
            addCard(tank, card);
        }

        sortTank(tank);

    }

    public static boolean steal(String[] ownTank, String[] opponentTank, String card) {

        if (countColour(opponentTank, getFront(card)) > 0) {
            moveColour(opponentTank, ownTank, getFront(card));
            addCard(ownTank, card);
            sortTank(ownTank);
            sortTank(opponentTank);
            return true; // means the player gets another turn
        }

        addCard(opponentTank, card);
        sortTank(opponentTank);
        return false; // turn switches to the other player

    }

    public static void printGame(String[] tank1, String[] tank2, String[] score1, String[] score2) {
        System.out.println("---------------- MANTIS ----------------");

        System.out.print("Player 1's Tank: ");
        printTank(tank1);
        System.out.print("Player 1's Score: ");
        System.out.print(countCards(score1) + "\n");

        System.out.print("\nPlayer 2's Tank: ");
        printTank(tank2);
        System.out.print("Player 2's Score: ");
        System.out.print(countCards(score2) + "\n");

        System.out.print("----------------------------------------\n");
    }

    public static boolean playTurn(String[] deck, String[] ownTank, String[] opponentTank, String[] scorePile) {
        Scanner reader = new Scanner(System.in);

        // part to display the back of the next card
        System.out.println("");
        System.out.print("Next card's back: ");
        String backCard = peekCard(deck);
        for (int i = 0; i < backCard.length(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            printColour(backCard.charAt(i));
        }

        // part to ask for input of score or steal
        System.out.print("\n\nWould you like to score or steal? ");
        String input = reader.nextLine();
        while (!(input.equals("score") || input.equals("steal"))) {
            System.out.println("Please enter a valid input");
            input = reader.nextLine();
        }

        // drawn card part
        String card = drawCard(deck);
        System.out.print("You drew: ");
        printColour(getFront(card));

        // makes sure the input does the method and regulate the turn
        if (input.equals("score")) {
            score(ownTank, scorePile, card);
            return false;
        } else {
            return steal(ownTank, opponentTank, card);
        }

    }

    public static void announceWinner(String[] score1, String[] score2) {

        int player1 = countCards(score1);
        int player2 = countCards(score2);

        // if both players haven't won, necessarily cards ran out
        if (player1 < 15 && player2 < 15) {
            System.out.println("The deck is empty!");
        }

        // player higher score wins
        if (player1 > player2) {
            System.out.println("Player 1 wins!");
        } else if (player1 < player2) {
            System.out.println("Player 2 wins!");
        } else {
            System.out.println("It's a tie!");
        }

    }

    public static void runGame() {
        Random rand = new Random();

        System.out.println("\nWelcome to Mantis!\n");
        printInstructions();

        String[] deck = buildDeck();
        shuffleDeck(deck);

        String[] tank1 = dealTank(deck);
        String[] tank2 = dealTank(deck);

        sortTank(tank1);
        sortTank(tank2);

        String[] scorePile1 = new String[deck.length];
        String[] scorePile2 = new String[deck.length];

        // assigns every value of score with 0
        for (int i = 0; i < deck.length; i++) {
            scorePile1[i] = "0";
            scorePile2[i] = "0";
        }

        int score1 = countCards(scorePile1);
        int score2 = countCards(scorePile2);

        // randomizes the starting players, true(1) is player 1, false(0) is player 2
        boolean startingPlayer = rand.nextBoolean();
        if (startingPlayer) {
            System.out.println("\nPlayer 1 starts!\n");
        } else {
            System.out.println("\nPlayer 2 starts!\n");
        }

        // makes sure the current player is the starting one and the turn having the
        // value to switch players
        boolean currentPlayer = startingPlayer;
        boolean turn = false;

        // keeps playeing the game while the players have less than 15 score and deck
        // isn't empty yet
        while ((score1 < 15 && score2 < 15) && countCards(deck) != 0) {
            System.out.println("\n\n");
            if (currentPlayer) {
                System.out.println("========================================\n" +
                        "            PLAYER 1'S TURN\n" +
                        "========================================\n");
            } else {
                System.out.println("========================================\n" +
                        "            PLAYER 2'S TURN\n" +
                        "========================================\n");
            }

            printGame(tank1, tank2, scorePile1, scorePile2);

            // checks if the current player is player 1 (true) or player 2 (false)
            if (currentPlayer) {
                turn = playTurn(deck, tank1, tank2, scorePile1);
                System.out.println("\n");
            } else {
                turn = playTurn(deck, tank2, tank1, scorePile2);
                System.out.println("\n");
            }

            // makes sure that if the turn is false, you swap players
            if (turn) {
                System.out.println("Successful steal! Extra turn!");
            } else {
                currentPlayer = !currentPlayer;
            }

            score1 = countCards(scorePile1);
            score2 = countCards(scorePile2);

        }

        printGame(tank1, tank2, scorePile1, scorePile2);
        announceWinner(scorePile1, scorePile2); // happens only once after the full game has ran and ended

    }

}
