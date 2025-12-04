package by.ilyushenko.film.bot;

import by.ilyushenko.film.dto.MovieApiResponse;
import by.ilyushenko.film.service.MovieApiServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

@Component
@Slf4j
public class SimpleTelegramBot extends TelegramLongPollingBot {

    private final String botToken;
    private final String botUsername;
    private final TelegramBotService telegramBotService;
    private final MovieApiServiceImpl movieApiService;

    public SimpleTelegramBot(@Value("${telegram.bot.token}") String botToken,
                             @Value("${telegram.bot.username}") String botUsername, TelegramBotService telegramBotService, MovieApiServiceImpl movieApiService) {
        this.botToken = botToken;
        this.botUsername = botUsername;
        this.telegramBotService = telegramBotService;
        this.movieApiService = movieApiService;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Message message = update.getMessage();
            String text = message.getText();
            Long chatId = message.getChatId();
            String lowerText = text.toLowerCase().trim();
            if ("/start".equals(lowerText) || "/help".equals(lowerText)) {
               String response =  "Привет! Я еще не готов";
                senMessage(chatId, response);
            }
            else if (lowerText.startsWith("/films ")) {
                String title = text.substring(7).trim();
                SendMessage sendMessage = telegramBotService.processFilm(title, chatId);
                try {
                    execute(sendMessage);
                } catch(TelegramApiException e){
                    log.error("Error sending search results", e);
                }
            }
        }else if (update.hasCallbackQuery()) {
            String callbackData = update.getCallbackQuery().getData();
            Long chatIdCl = update.getCallbackQuery().getMessage().getChatId();
            if(callbackData.startsWith("search_")){
                String imbId =callbackData.substring(7);
                sendSearchMovieDetails(chatIdCl, imbId);
            }
        }
    }

    private void sendSearchMovieDetails(Long chatId, String imbId){
        MovieApiResponse movieApiResponse = movieApiService.searchByImdbId(imbId);
        String message = movieApiResponse.getTitle() + "\n" + movieApiResponse.getYear() + "\n" + movieApiResponse.getImdbID()
                + "\n" + movieApiResponse.getActors() + "\n" + movieApiResponse.getPoster();
        senMessage(chatId, message);
    }
    private void senMessage(Long chatId, String text){
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);
        try {
            execute(message);
        }catch (TelegramApiException e){
            System.out.println("Ошибка при отправке сообщения " + e.getMessage());
        }
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdatesReceived(List<Update> updates) {
        super.onUpdatesReceived(updates);
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public void onRegister() {
        super.onRegister();
    }
}
