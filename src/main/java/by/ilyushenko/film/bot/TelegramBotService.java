package by.ilyushenko.film.bot;

public interface TelegramBotService {

    //обрабатывет текст сообщения и возвращает ответ

    String processMessage(String text);

}
