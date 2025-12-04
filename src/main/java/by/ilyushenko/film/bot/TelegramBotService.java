package by.ilyushenko.film.bot;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

public interface TelegramBotService {

    //обрабатывет текст сообщения и возвращает ответ

    String processMessage(String text, Long chatId);
    SendMessage processFilm(String text, Long chatId);


}
