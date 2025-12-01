package by.ilyushenko.film.bot;

import by.ilyushenko.film.service.MovieApiService;
import org.springframework.stereotype.Service;


@Service
public class SimpleTelegramBotService implements TelegramBotService {


    private final MovieApiService movieApiService;

    public SimpleTelegramBotService(MovieApiService movieApiService) {
        this.movieApiService = movieApiService;
    }

    @Override
    public String processMessage(String text) {
        String lowerText = text.toLowerCase().trim();
        if ("/start".equals(lowerText) || "/help".equals(lowerText)) {
            return "Привет! Я еще не готов";
        }

        if (lowerText.startsWith("/films ")) {
            String title = text.substring(7).trim();
            return movieApiService.searchByMovieTitle(title);
        }
        return "Вы написали " + text + "Я такой команды не знаю";
    }
}