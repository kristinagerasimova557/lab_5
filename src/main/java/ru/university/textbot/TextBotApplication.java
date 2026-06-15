package ru.university.textbot;

import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.university.textbot.config.BotConfig;

import java.util.Scanner;

public class TextBotApplication {
    public static void main(String[] args) {
        System.out.println("🚀 Запуск бота-удалителя гласных...");

        try {
            TextProcessorBot bot = new TextProcessorBot();
            TelegramBotsLongPollingApplication botsApplication =
                    new TelegramBotsLongPollingApplication();

            botsApplication.registerBot(BotConfig.BOT_TOKEN, bot);

            System.out.println("✅ Бот успешно запущен!");
            System.out.println("🤖 Имя: @" + BotConfig.BOT_USERNAME);
            System.out.println("💡 Команды: /start, /help");
            System.out.println("🛑 Введите 'stop' для остановки\n");

            // Ожидание команды остановки
            Scanner scanner = new Scanner(System.in);
            while (true) {
                if (scanner.nextLine().equalsIgnoreCase("stop")) {
                    System.out.println("👋 Остановка бота...");
                    System.exit(0);
                }
            }

        } catch (TelegramApiException e) {
            System.err.println("❌ Ошибка Telegram API: " + e.getMessage());
            System.err.println("Проверь токен в BotConfig.java!");
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}