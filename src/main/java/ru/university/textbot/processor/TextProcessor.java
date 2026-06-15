package ru.university.textbot.processor;

import java.util.Set;

public class TextProcessor {

    // Множество гласных букв (русские + английские)
    private static final Set<Character> VOWELS = Set.of(
            // Русские гласные
            'а', 'е', 'ё', 'и', 'о', 'у', 'ы', 'э', 'ю', 'я',
            'А', 'Е', 'Ё', 'И', 'О', 'У', 'Ы', 'Э', 'Ю', 'Я',
            // Английские гласные (для полноты)
            'a', 'e', 'i', 'o', 'u',
            'A', 'E', 'I', 'O', 'U'
    );

    /**
     * Удаляет все гласные буквы из текста
     */
    public static String removeVowels(String inputText) {
        if (inputText == null || inputText.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        for (char c : inputText.toCharArray()) {
            if (!VOWELS.contains(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }

    /**
     * Проверяет, является ли команда системной
     */
    public static boolean isSystemCommand(String text) {
        return text.equals("/start") || text.equals("/help");
    }

    /**
     * Получает ответ на системные команды
     */
    public static String getSystemResponse(String command) {
        if (command.equals("/start")) {
            return "👋 Привет! Я бот-удалитель гласных.\n\n" +
                    "📝 Отправь мне любой текст, и я удалю из него все гласные буквы.\n" +
                    "🔤 Гласные: а, е, ё, и, о, у, ы, э, ю, я\n\n" +
                    "📌 Пример: \"Программирование\" → \"Пргрммвн\"\n" +
                    "❓ Справка: /help";
        } else if (command.equals("/help")) {
            return "🤖 Как работает бот:\n" +
                    "• Я удаляю все гласные буквы из текста\n" +
                    "• Сохраняю согласные, знаки препинания, цифры и пробелы\n\n" +
                    "📌 Примеры:\n" +
                    "\"Привет мир!\" → \"Првт мр!\"\n" +
                    "\"Hello World\" → \"Hll Wrld\"\n\n" +
                    "🔄 Просто отправь текст и получи результат!";
        }
        return "Используй /start или /help для справки";
    }
}