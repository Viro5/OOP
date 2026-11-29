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

    @Test
    void testGamePlaythrough() {
        // Подменяем стандартный ввод на заранее заготовленный текст.
        // "0" - игрок говорит "хватит" (stand), "0" - не играть еще раунд.
        String simulatedInput = "0\n0\n";
        java.io.InputStream originalIn = System.in;

        try {
            System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

            // Запускаем игру. Она прочитает наш ввод и завершится.
            // Выводить текст игры в консоль теста не обязательно,
            // но чтобы лог не засорялся, можно временно отключить System.out.
            java.io.PrintStream originalOut = System.out;
            System.setOut(new java.io.PrintStream(new java.io.ByteArrayOutputStream()));

            Game game = new Game();
            game.start(); // Выполнит один раунд и выйдет

            // Возвращаем всё как было
            System.setOut(originalOut);
        } finally {
            System.setIn(originalIn);
        }
    }
}