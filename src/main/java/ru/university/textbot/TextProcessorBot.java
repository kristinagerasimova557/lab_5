package ru.university.textbot;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.university.textbot.config.BotConfig;
import ru.university.textbot.processor.TextProcessor;

public class TextProcessorBot implements LongPollingSingleThreadUpdateConsumer {
    private final TelegramClient telegramClient;

    public TextProcessorBot() {
        this.telegramClient = new OkHttpTelegramClient(BotConfig.BOT_TOKEN);
        System.out.println("🤖 Бот инициализирован: @" + BotConfig.BOT_USERNAME);
    }

    @Override
    public void consume(Update update) {
        // Проверяем, что это текстовое сообщение
        if (update.hasMessage() && update.getMessage().hasText()) {
            String userMessage = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();
            String userName = update.getMessage().getFrom().getFirstName();

            System.out.println("📨 От " + userName + ": " + userMessage);

            String responseText;

            // Обработка команд
            if (TextProcessor.isSystemCommand(userMessage)) {
                responseText = TextProcessor.getSystemResponse(userMessage);
            } else {
                String processedText = TextProcessor.removeVowels(userMessage);

                if (processedText.isEmpty()) {
                    responseText = "😕 После удаления гласных текст стал пустым!\n" +
                            "Попробуй отправить текст с согласными буквами.";
                } else {
                    responseText = "🔇 Исходный текст: " + userMessage + "\n\n" +
                            "✅ Без гласных: " + processedText;
                }
            }

            sendMessage(chatId, responseText);
        }
    }

    private void sendMessage(long chatId, String text) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();

        try {
            telegramClient.execute(message);
            System.out.println("✅ Ответ отправлен");
        } catch (TelegramApiException e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
        }
    }
}