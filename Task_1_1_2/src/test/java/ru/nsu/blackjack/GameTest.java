package ru.nsu.blackjack;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Тесты для проверки покрытия Game, Player и Card.
 */
class GameTest {

    @Test
    void testCardMethods() {
        Card card = new Card(Suit.HEARTS, Rank.ACE);
        Assertions.assertEquals(Rank.ACE, card.getRank());
        Assertions.assertEquals(11, card.getValue());
        Assertions.assertEquals("ACE of HEARTS", card.toString());
    }

    @Test
    void testPlayerMethods() {
        Player player = new Player("Alice");
        Assertions.assertEquals("Alice", player.getName());
        Assertions.assertNotNull(player.getHand());
    }

    @Test
    void testGameCreation() {
        // Покрываем конструктор Game
        Game game = new Game();
        Assertions.assertNotNull(game);
    }
}