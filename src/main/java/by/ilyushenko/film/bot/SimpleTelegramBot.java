package by.ilyushenko.film.bot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

@Component
public class SimpleTelegramBot extends TelegramLongPollingBot {

    private final String botToken;
    private final String botUsername;
    private final TelegramBotService telegramBotService;

    public SimpleTelegramBot(@Value("${telegram.bot.token}") String botToken,
                             @Value("${telegram.bot.username}") String botUsername, TelegramBotService telegramBotService) {
        this.botToken = botToken;
        this.botUsername = botUsername;
        this.telegramBotService = telegramBotService;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Message message = update.getMessage();
            String text = message.getText();
            Long chatId = message.getChatId();

            String response = telegramBotService.processMessage(text);
            senMessage(chatId, response);
        }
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
