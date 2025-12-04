package by.ilyushenko.film.bot;

import by.ilyushenko.film.service.MovieApiService;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;


@Service
public class SimpleTelegramBotService implements TelegramBotService {


    private final MovieApiService movieApiService;

    public SimpleTelegramBotService(MovieApiService movieApiService) {
        this.movieApiService = movieApiService;
    }

    @Override
    public String processMessage(String text, Long chatId) {


        return "Вы написали " + text + "Я такой команды не знаю";
    }

    @Override
    public SendMessage processFilm(String title, Long chatId) {
        SendMessage message = movieApiService.searchByMovieTitle(title, chatId);
        return message;

    }
}